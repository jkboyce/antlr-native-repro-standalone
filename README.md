# antlr-native-repro-standalone

**ANTLR-independent** variant of
[antlr-native-repro](https://github.com/jkboyce/antlr-native-repro): same
Kotlin/Native Release-mode crash, but with **zero dependency on antlr-kotlin**
-- no `com.strumenta:antlr-kotlin-runtime` library, no
`com.strumenta.antlr-kotlin` codegen Gradle plugin, no `.g4` grammar file.

## Why this exists

The [original repro](https://github.com/jkboyce/antlr-native-repro) pins
down a crash in `antlr-kotlin-runtime`'s `ParserATNSimulator.computeReachSet`
under Kotlin/Native Release builds. The antlr-kotlin maintainer's assessment
was that it's "99% a Kotlin/Native issue" rather than a library bug -- i.e.
a Kotlin/Native whole-program-optimization miscompilation, not something
antlr-kotlin itself can fix. Filing that upstream with JetBrains (Kotlin
project "KT") calls for a repro that doesn't require installing ANTLR
tooling or understanding parser theory to run.

This project gets there the safest way: **vendor the real code, don't
reimplement it.** Rather than guessing at a synthetic pattern that might
trigger a *different* bug, this copies:

- The actual `antlr-kotlin-runtime` v1.0.13 source (`commonMain` + the
  `jvmMain`/`nativeMain`/`appleMain` platform shims it needs), verbatim,
  as plain `.kt` files under `src/`.
- The already-generated lexer/parser for the [minimal 5-rule
  grammar](https://github.com/jkboyce/antlr-native-repro/blob/main/antlr/Repro.g4)
  from the original repro (generated once via the antlr-kotlin Gradle
  plugin, then vendored here so the plugin itself is no longer needed).

The only remaining external dependency is `kotlinx-atomicfu` (used by the
runtime's DFA-cache locking) -- unrelated to ANTLR, and not itself under
suspicion.

## Confirmed: identical crash, identical behavior

Same inputs, same result as the original repro, verified after a full clean
rebuild:

| Input       | JVM      | macOS arm64 Debug | macOS arm64 Release |
|-------------|----------|--------------------|----------------------|
| `"{5}{1}"`  | succeeds | succeeds           | **crashes**          |
| `"5{1}"`    | succeeds | succeeds           | **crashes**          |
| `"51"`      | succeeds | succeeds           | succeeds              |
| `"555"`     | succeeds | succeeds           | succeeds              |
| `"5"`       | succeeds | succeeds           | succeeds              |

Full crash stack trace (`Repro.kt` prints `e.stackTraceToString()`):

```
kotlin.RuntimeException: Unexpected receiver type: kotlin.collections.ArrayList
    at 0   antlr-native-repro-standalone.kexe  ThrowInvalidReceiverTypeException + 303
    at 1   antlr-native-repro-standalone.kexe  kfun:org.antlr.v4.kotlinruntime.atn.ParserATNSimulator#computeReachSet(...) + 4691
    at 2   antlr-native-repro-standalone.kexe  kfun:org.antlr.v4.kotlinruntime.atn.ParserATNSimulator#execATNWithFullContext(...) + 643
    at 3   antlr-native-repro-standalone.kexe  kfun:org.antlr.v4.kotlinruntime.atn.ParserATNSimulator#execATN(...) + 4207
    at 4   antlr-native-repro-standalone.kexe  kfun:org.antlr.v4.kotlinruntime.atn.ParserATNSimulator#adaptivePredict(...) + 2615
    at 5   antlr-native-repro-standalone.kexe  kfun:repro.generated.ReproParser#pattern(){}repro.generated.ReproParser.PatternContext + 3203
    at 6   antlr-native-repro-standalone.kexe  kfun:repro#main(){} + 4943
```

`src/commonMain/kotlin/repro/ReproParser.kt` still has the same
`FORCE_SLL_WORKAROUND` toggle as the original repro. Flipping it to `true`
still makes the Release crash go away, confirming this is exercising the
exact same code path (`ParserATNSimulator.computeReachSet`, reached via
full-context/"full LL" prediction), not a different bug that happens to
throw a similar-looking exception.

## Kotlin version bisection: 2.2.20 vs. 2.3.21

JetBrains suspects this is the same underlying issue as
[KT-88544](https://youtrack.jetbrains.com/issue/KT-88544/K-N-ComputeTypesPass-drops-variable-values-coming-from-break-and-continue),
which notes the bug wasn't present in Kotlin 2.2.20. Tested directly: with
`build.gradle.kts`'s `kotlin("multiplatform")` version changed from
`2.3.21` to `2.2.20` and nothing else touched (same vendored runtime
source, same inputs, same targets), the Release build **no longer
crashes** -- confirmed over 5 repeated runs of the built binary, not just
one. Reverted back to 2.3.21 as the repo's default (its stated purpose is
to reproduce the crash), but this is a real, repeatable data point: the
regression window is between Kotlin 2.2.20 and 2.3.21, consistent with
KT-88544.

| Kotlin version | macOS arm64 Release |
|-----------------|----------------------|
| 2.2.20          | succeeds (5/5 runs)  |
| 2.3.21          | **crashes**          |

## Running it

```
./gradlew runJvm                          # expected: succeeds
./gradlew runDebugExecutableMacosArm64    # expected: succeeds
./gradlew runReleaseExecutableMacosArm64  # expected: crashes on brace inputs
```

## Structure

```
src/commonMain/kotlin/
  org/antlr/v4/kotlinruntime/...          -- vendored antlr-kotlin-runtime (commonMain)
  com/strumenta/antlrkotlin/runtime/...   -- vendored antlr-kotlin-runtime support code
  repro/generated/...                     -- vendored generated lexer/parser for Repro.g4
  repro/ReproParser.kt, Repro.kt          -- our own driver code (same as original repro)
src/jvmMain/kotlin/...                    -- vendored JVM-specific runtime shims + main()
src/nativeMain/kotlin/...                 -- vendored Native-specific runtime shims + main()
src/appleMain/kotlin/...                  -- vendored Apple-specific runtime shim
```

Every file under `org/antlr/v4/kotlinruntime/` and
`com/strumenta/antlrkotlin/runtime/` is copied unmodified from
[Strumenta/antlr-kotlin](https://github.com/Strumenta/antlr-kotlin) at the
`1.0.13`-equivalent commit, under its original Apache 2.0 / BSD 3-Clause
dual license (see `LICENSE-Apache` / `LICENSE-BSD`). Copyright remains with
Strumenta and contributors; this repo exists only to isolate a suspected
Kotlin/Native compiler bug, not to fork or redistribute antlr-kotlin as a
library.

## Trimming

Started at the full vendored runtime (~25.3k lines, 173 files). Three
rounds of whole-file deletion -- each verified to still compile and still
reproduce the identical crash on a full clean rebuild before moving on --
removed subsystems never reached by this repro's code path:

1. Profiling (`ProfilingATNSimulator` and its info/event classes),
   tree-pattern matching and XPath querying, ATN *serialization* (only the
   *deserializer* is needed, since the ATN is baked in as a string
   constant), DFA debug-string serializers, and interpreted-grammar support
   (`ParserInterpreter`/`LexerInterpreter`, used only when a grammar is
   loaded at runtime rather than code-generated).
2. The lexer-action framework (`LexerSkipAction`, `LexerChannelAction`,
   etc.) -- unreachable since the grammar has no `-> skip`/`-> channel`/
   custom lexer commands.
3. Dead tree-walker and collection-utility classes with zero remaining
   references (`ParseTreeWalker`, `IterativeParseTreeWalker`, `MultiMap`,
   `OrderedHashSet`, `ast/Node`).

Result: **19.7k lines, 119 files** -- a ~22% reduction, with the crash,
the per-input/per-target pattern, and the `FORCE_SLL_WORKAROUND` fix all
still verified identical throughout.

**Why it stops there for now:** the remaining bulk is concentrated in a
handful of large, tightly-coupled files --
[`ParserATNSimulator.kt`](src/commonMain/kotlin/org/antlr/v4/kotlinruntime/atn/ParserATNSimulator.kt)
(2,345 lines -- this *is* the file containing `computeReachSet`/`closure()`,
the actual crash mechanism), `PredictionContext.kt` (828),
`LexerATNSimulator.kt` (784), `Parser.kt` (782), `DefaultErrorStrategy.kt`
(756), `IntervalSet.kt` (723), `PredictionMode.kt` (608). Further cuts here
mean editing the crash mechanism itself (e.g. removing `Transition`
subclasses like `SetTransition`/`WildcardTransition`/`PredicateTransition`
means editing `is`-checks inside `ParserATNSimulator.kt`'s `closure_()` and
`getEpsilonTarget()`), which is a different risk category than deleting an
unreferenced file -- real risk of inadvertently masking or altering the
bug rather than just shrinking unrelated code around it. Whole-file
deletion of anything still referenced from those core files has been
exhausted; what's left needs careful method-level surgery with
re-verification after each cut.
