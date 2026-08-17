// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import org.antlr.v4.kotlinruntime.*
import org.antlr.v4.kotlinruntime.atn.*
import org.antlr.v4.kotlinruntime.dfa.*
import org.antlr.v4.kotlinruntime.misc.*

@Suppress(
    "ClassName",
    "FunctionName",
    "LocalVariableName",
    "ConstPropertyName",
)
public open class ReproLexer(input: CharStream) : Lexer(input) {
    private companion object {
        init {
            RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.runtimeVersion)
        }

        private const val SERIALIZED_ATN: String =
            "\u0004\u0000\u0005\u0015\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0000\u0000\u0005\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\u0009\u0005\u0001\u0000\u0001\u0001\u0000\u0030\u0039\u0014\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\u0009\u0001\u0000\u0000\u0000\u0001\u000b\u0001\u0000\u0000\u0000\u0003\u000d\u0001\u0000\u0000\u0000\u0005\u000f\u0001\u0000\u0000\u0000\u0007\u0011\u0001\u0000\u0000\u0000\u0009\u0013\u0001\u0000\u0000\u0000\u000b\u000c\u0005\u0028\u0000\u0000\u000c\u0002\u0001\u0000\u0000\u0000\u000d\u000e\u0005\u0029\u0000\u0000\u000e\u0004\u0001\u0000\u0000\u0000\u000f\u0010\u0005\u007b\u0000\u0000\u0010\u0006\u0001\u0000\u0000\u0000\u0011\u0012\u0005\u007d\u0000\u0000\u0012\u0008\u0001\u0000\u0000\u0000\u0013\u0014\u0007\u0000\u0000\u0000\u0014\u000a\u0001\u0000\u0000\u0000\u0001\u0000\u0000"

        private val ATN = ATNDeserializer().deserialize(SERIALIZED_ATN.toCharArray())

        private val DECISION_TO_DFA = Array(ATN.numberOfDecisions) {
            DFA(ATN.getDecisionState(it)!!, it)
        }

        private val SHARED_CONTEXT_CACHE = PredictionContextCache()

        private val LITERAL_NAMES: Array<String?> = arrayOf(
            null, "'('", "')'", "'{'", "'}'"
        )

        private val SYMBOLIC_NAMES: Array<String?> = arrayOf(
            null, null, null, null, null, "DIGIT"
        )

        private val VOCABULARY = VocabularyImpl(LITERAL_NAMES, SYMBOLIC_NAMES)
    }

    public object Tokens {
        public const val T__0: Int = 1
        public const val T__1: Int = 2
        public const val T__2: Int = 3
        public const val T__3: Int = 4
        public const val DIGIT: Int = 5
    }

    public object Channels {
        public const val DEFAULT_TOKEN_CHANNEL: Int = 0
        public const val HIDDEN: Int = 1
    }

    public object Modes {
        public const val DEFAULT_MODE: Int = 0
    }

    override var interpreter: LexerATNSimulator =
        @Suppress("LeakingThis")
        LexerATNSimulator(this, ATN, DECISION_TO_DFA, SHARED_CONTEXT_CACHE)

    override val grammarFileName: String =
        "Repro.g4"

    override val atn: ATN =
        ATN

    override val vocabulary: Vocabulary =
        VOCABULARY

    override val serializedATN: String =
        SERIALIZED_ATN

    override val ruleNames: Array<String> = arrayOf(
        "T__0", "T__1", "T__2", "T__3", "DIGIT"
    )

    override val channelNames: Array<String> = arrayOf(
        "DEFAULT_TOKEN_CHANNEL", "HIDDEN",
    )

    override val modeNames: Array<String> = arrayOf(
        "DEFAULT_MODE"
    )


}
