// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import com.strumenta.antlrkotlin.runtime.JsName
import org.antlr.v4.kotlinruntime.*
import org.antlr.v4.kotlinruntime.atn.*
import org.antlr.v4.kotlinruntime.atn.ATN.Companion.INVALID_ALT_NUMBER
import org.antlr.v4.kotlinruntime.dfa.*
import org.antlr.v4.kotlinruntime.misc.*
import org.antlr.v4.kotlinruntime.tree.*
import kotlin.jvm.JvmField

@Suppress(
    // This is required as we are using a custom JsName alias that is not recognized by the IDE.
    // No name clashes will happen tho.
    "JS_NAME_CLASH",
    "UNUSED_VARIABLE",
    "ClassName",
    "FunctionName",
    "LocalVariableName",
    "ConstPropertyName",
    "ConvertSecondaryConstructorToPrimary",
    "CanBeVal",
)
public open class ReproParser(input: TokenStream) : Parser(input) {
    private companion object {
        init {
            RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.runtimeVersion)
        }

        private const val SERIALIZED_ATN: String =
            "\u0004\u0001\u0005\u0022\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0001\u0000\u0001\u0000\u0004\u0000\u000b\u0008\u0000\u000b\u0000\u000c\u0000\u000c\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0004\u0002\u0014\u0008\u0002\u000b\u0002\u000c\u0002\u0015\u0001\u0003\u0001\u0003\u0004\u0003\u001a\u0008\u0003\u000b\u0003\u000c\u0003\u001b\u0001\u0003\u0001\u0003\u0003\u0003\u0020\u0008\u0003\u0001\u0003\u0000\u0000\u0004\u0000\u0002\u0004\u0006\u0000\u0000\u0022\u0000\u000a\u0001\u0000\u0000\u0000\u0002\u000e\u0001\u0000\u0000\u0000\u0004\u0013\u0001\u0000\u0000\u0000\u0006\u001f\u0001\u0000\u0000\u0000\u0008\u000b\u0003\u0002\u0001\u0000\u0009\u000b\u0003\u0004\u0002\u0000\u000a\u0008\u0001\u0000\u0000\u0000\u000a\u0009\u0001\u0000\u0000\u0000\u000b\u000c\u0001\u0000\u0000\u0000\u000c\u000a\u0001\u0000\u0000\u0000\u000c\u000d\u0001\u0000\u0000\u0000\u000d\u0001\u0001\u0000\u0000\u0000\u000e\u000f\u0005\u0001\u0000\u0000\u000f\u0010\u0003\u0000\u0000\u0000\u0010\u0011\u0005\u0002\u0000\u0000\u0011\u0003\u0001\u0000\u0000\u0000\u0012\u0014\u0003\u0006\u0003\u0000\u0013\u0012\u0001\u0000\u0000\u0000\u0014\u0015\u0001\u0000\u0000\u0000\u0015\u0013\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0005\u0001\u0000\u0000\u0000\u0017\u0019\u0005\u0003\u0000\u0000\u0018\u001a\u0005\u0005\u0000\u0000\u0019\u0018\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0019\u0001\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000\u0000\u001c\u001d\u0001\u0000\u0000\u0000\u001d\u0020\u0005\u0004\u0000\u0000\u001e\u0020\u0005\u0005\u0000\u0000\u001f\u0017\u0001\u0000\u0000\u0000\u001f\u001e\u0001\u0000\u0000\u0000\u0020\u0007\u0001\u0000\u0000\u0000\u0005\u000a\u000c\u0015\u001b\u001f"

        private val ATN = ATNDeserializer().deserialize(SERIALIZED_ATN.toCharArray())

        private val DECISION_TO_DFA = Array(ATN.numberOfDecisions) {
            DFA(ATN.getDecisionState(it)!!, it)
        }

        private val SHARED_CONTEXT_CACHE = PredictionContextCache()
        private val RULE_NAMES: Array<String> = arrayOf(
            "pattern", "groupedpattern", "solosequence", "throwvalue"
        )

        private val LITERAL_NAMES: Array<String?> = arrayOf(
            null, "'('", "')'", "'{'", "'}'"
        )

        private val SYMBOLIC_NAMES: Array<String?> = arrayOf(
            null, null, null, null, null, "DIGIT"
        )

        private val VOCABULARY = VocabularyImpl(LITERAL_NAMES, SYMBOLIC_NAMES)

        private val TOKEN_NAMES: Array<String> = Array(SYMBOLIC_NAMES.size) {
            VOCABULARY.getLiteralName(it)
                ?: VOCABULARY.getSymbolicName(it)
                ?: "<INVALID>"
        }
    }

    public object Tokens {
        public const val EOF: Int = -1
        public const val T__0: Int = 1
        public const val T__1: Int = 2
        public const val T__2: Int = 3
        public const val T__3: Int = 4
        public const val DIGIT: Int = 5
    }

    public object Rules {
        public const val Pattern: Int = 0
        public const val Groupedpattern: Int = 1
        public const val Solosequence: Int = 2
        public const val Throwvalue: Int = 3
    }

    override var interpreter: ParserATNSimulator =
        @Suppress("LeakingThis")
        ParserATNSimulator(this, ATN, DECISION_TO_DFA, SHARED_CONTEXT_CACHE)

    override val grammarFileName: String =
        "Repro.g4"

    @Deprecated("Use vocabulary instead", replaceWith = ReplaceWith("vocabulary"))
    override val tokenNames: Array<String> =
        TOKEN_NAMES

    override val ruleNames: Array<String> =
        RULE_NAMES

    override val atn: ATN =
        ATN

    override val vocabulary: Vocabulary =
        VOCABULARY

    override val serializedATN: String =
        SERIALIZED_ATN

    /* Named actions */

    /* Funcs */
    public open class PatternContext : ParserRuleContext {
        override val ruleIndex: Int = Rules.Pattern

        public fun groupedpattern(): List<GroupedpatternContext> = getRuleContexts(GroupedpatternContext::class)
        public fun groupedpattern(i: Int): GroupedpatternContext? = getRuleContext(GroupedpatternContext::class, i)
        public fun solosequence(): List<SolosequenceContext> = getRuleContexts(SolosequenceContext::class)
        public fun solosequence(i: Int): SolosequenceContext? = getRuleContext(SolosequenceContext::class, i)

        public constructor(parent: ParserRuleContext?, invokingState: Int) : super(parent, invokingState) {
        }

        override fun enterRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.enterPattern(this)
            }
        }

        override fun exitRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.exitPattern(this)
            }
        }

        override fun <T> accept(visitor: ParseTreeVisitor<out T>): T {
            return if (visitor is ReproVisitor) {
                visitor.visitPattern(this)
            } else {
                visitor.visitChildren(this)
            }
        }
    }


    public fun pattern(): PatternContext {
        var _localctx = PatternContext(context, state)
        var _token: Token?
        var _ctx: RuleContext?

        enterRule(_localctx, 0, Rules.Pattern)
        var _la: Int

        try {
            enterOuterAlt(_localctx, 1)
            this.state = 10 
            errorHandler.sync(this)
            _la = _input.LA(1)

            do {
                this.state = 10
                errorHandler.sync(this)

                when (_input.LA(1)) {
                    Tokens.T__0 -> /*LL1AltBlock*/ {
                        this.state = 8
                        groupedpattern()

                    }Tokens.T__2, Tokens.DIGIT -> /*LL1AltBlock*/ {
                        this.state = 9
                        solosequence()

                    }
                    else -> throw NoViableAltException(this)
                }
                this.state = 12 
                errorHandler.sync(this)
                _la = _input.LA(1)
            } while ((((_la) and 0x3f.inv()) == 0 && ((1L shl _la) and 42L) != 0L))
        }
        catch (re: RecognitionException) {
            _localctx.exception = re
            errorHandler.reportError(this, re)
            errorHandler.recover(this, re)
        }
        finally {
            exitRule()
        }

        return _localctx
    }

    public open class GroupedpatternContext : ParserRuleContext {
        override val ruleIndex: Int = Rules.Groupedpattern

        public fun pattern(): PatternContext = getRuleContext(PatternContext::class, 0)!!

        public constructor(parent: ParserRuleContext?, invokingState: Int) : super(parent, invokingState) {
        }

        override fun enterRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.enterGroupedpattern(this)
            }
        }

        override fun exitRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.exitGroupedpattern(this)
            }
        }

        override fun <T> accept(visitor: ParseTreeVisitor<out T>): T {
            return if (visitor is ReproVisitor) {
                visitor.visitGroupedpattern(this)
            } else {
                visitor.visitChildren(this)
            }
        }
    }


    public fun groupedpattern(): GroupedpatternContext {
        var _localctx = GroupedpatternContext(context, state)
        var _token: Token?
        var _ctx: RuleContext?

        enterRule(_localctx, 2, Rules.Groupedpattern)

        try {
            enterOuterAlt(_localctx, 1)
            this.state = 14
            match(Tokens.T__0)

            this.state = 15
            pattern()

            this.state = 16
            match(Tokens.T__1)

        }
        catch (re: RecognitionException) {
            _localctx.exception = re
            errorHandler.reportError(this, re)
            errorHandler.recover(this, re)
        }
        finally {
            exitRule()
        }

        return _localctx
    }

    public open class SolosequenceContext : ParserRuleContext {
        override val ruleIndex: Int = Rules.Solosequence

        public fun throwvalue(): List<ThrowvalueContext> = getRuleContexts(ThrowvalueContext::class)
        public fun throwvalue(i: Int): ThrowvalueContext? = getRuleContext(ThrowvalueContext::class, i)

        public constructor(parent: ParserRuleContext?, invokingState: Int) : super(parent, invokingState) {
        }

        override fun enterRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.enterSolosequence(this)
            }
        }

        override fun exitRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.exitSolosequence(this)
            }
        }

        override fun <T> accept(visitor: ParseTreeVisitor<out T>): T {
            return if (visitor is ReproVisitor) {
                visitor.visitSolosequence(this)
            } else {
                visitor.visitChildren(this)
            }
        }
    }


    public fun solosequence(): SolosequenceContext {
        var _localctx = SolosequenceContext(context, state)
        var _token: Token?
        var _ctx: RuleContext?

        enterRule(_localctx, 4, Rules.Solosequence)

        try {
            var _alt: Int
            enterOuterAlt(_localctx, 1)
            this.state = 19 
            errorHandler.sync(this)
            _alt = 1

            do {
                when (_alt) {
                    1 -> {
                        this.state = 18
                        throwvalue()

                    }
                    else -> throw NoViableAltException(this)
                }

                this.state = 21 
                errorHandler.sync(this)
                _alt = interpreter.adaptivePredict(_input, 2, context)
            } while (_alt != 2 && _alt != INVALID_ALT_NUMBER)
        }
        catch (re: RecognitionException) {
            _localctx.exception = re
            errorHandler.reportError(this, re)
            errorHandler.recover(this, re)
        }
        finally {
            exitRule()
        }

        return _localctx
    }

    public open class ThrowvalueContext : ParserRuleContext {
        override val ruleIndex: Int = Rules.Throwvalue

        public fun DIGIT(): List<TerminalNode> = getTokens(Tokens.DIGIT)
        public fun DIGIT(i: Int): TerminalNode? = getToken(Tokens.DIGIT, i)

        public constructor(parent: ParserRuleContext?, invokingState: Int) : super(parent, invokingState) {
        }

        override fun enterRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.enterThrowvalue(this)
            }
        }

        override fun exitRule(listener: ParseTreeListener) {
            if (listener is ReproListener) {
                listener.exitThrowvalue(this)
            }
        }

        override fun <T> accept(visitor: ParseTreeVisitor<out T>): T {
            return if (visitor is ReproVisitor) {
                visitor.visitThrowvalue(this)
            } else {
                visitor.visitChildren(this)
            }
        }
    }


    public fun throwvalue(): ThrowvalueContext {
        var _localctx = ThrowvalueContext(context, state)
        var _token: Token?
        var _ctx: RuleContext?

        enterRule(_localctx, 6, Rules.Throwvalue)
        var _la: Int

        try {
            this.state = 31
            errorHandler.sync(this)

            when (_input.LA(1)) {
                Tokens.T__2 -> /*LL1AltBlock*/ {
                    enterOuterAlt(_localctx, 1)
                    this.state = 23
                    match(Tokens.T__2)

                    this.state = 25 
                    errorHandler.sync(this)
                    _la = _input.LA(1)

                    do {
                        this.state = 24
                        match(Tokens.DIGIT)

                        this.state = 27 
                        errorHandler.sync(this)
                        _la = _input.LA(1)
                    } while (_la == Tokens.DIGIT)
                    this.state = 29
                    match(Tokens.T__3)

                }Tokens.DIGIT -> /*LL1AltBlock*/ {
                    enterOuterAlt(_localctx, 2)
                    this.state = 30
                    match(Tokens.DIGIT)

                }
                else -> throw NoViableAltException(this)
            }
        }
        catch (re: RecognitionException) {
            _localctx.exception = re
            errorHandler.reportError(this, re)
            errorHandler.recover(this, re)
        }
        finally {
            exitRule()
        }

        return _localctx
    }
}
