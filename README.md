# antlr-kotlin-native-repro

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

Crash text (identical to the original):

```
RuntimeException: Unexpected receiver type: kotlin.collections.ArrayList
```

`src/commonMain/kotlin/repro/ReproParser.kt` still has the same
`FORCE_SLL_WORKAROUND` toggle as the original repro. Flipping it to `true`
still makes the Release crash go away, confirming this is exercising the
exact same code path (`ParserATNSimulator.computeReachSet`, reached via
full-context/"full LL" prediction), not a different bug that happens to
throw a similar-looking exception.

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

## What hasn't been done yet

This vendors the *entire* runtime as-is (~25k lines, though only a fraction
is actually reachable from `main()` once Kotlin/Native's dead-code
elimination runs at link time). It has not yet been trimmed down to a
minimal standalone snippet -- that would mean deleting unused runtime
subsystems (lexer DFA machinery, tree/visitor/listener generation, XPath
support, etc.) file by file while re-testing after each cut, the same way
[the grammar itself was
minimized](https://github.com/jkboyce/antlr-native-repro/blob/main/antlr/Repro.g4)
in the original repro. Worth doing if a smaller, more readable repro would
help JetBrains triage faster; not done here yet.
