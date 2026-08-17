// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import org.antlr.v4.kotlinruntime.ParserRuleContext
import org.antlr.v4.kotlinruntime.tree.ErrorNode
import org.antlr.v4.kotlinruntime.tree.TerminalNode

/**
 * This class provides an empty implementation of [ReproListener],
 * which can be extended to create a listener which only needs to handle a subset
 * of the available methods.
 */
public open class ReproBaseListener : ReproListener {
    /**
     * The default implementation does nothing.
     */
    override fun enterPattern(ctx: ReproParser.PatternContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun exitPattern(ctx: ReproParser.PatternContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun enterGroupedpattern(ctx: ReproParser.GroupedpatternContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun exitGroupedpattern(ctx: ReproParser.GroupedpatternContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun enterSolosequence(ctx: ReproParser.SolosequenceContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun exitSolosequence(ctx: ReproParser.SolosequenceContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun enterThrowvalue(ctx: ReproParser.ThrowvalueContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun exitThrowvalue(ctx: ReproParser.ThrowvalueContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun enterEveryRule(ctx: ParserRuleContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun exitEveryRule(ctx: ParserRuleContext) {}

    /**
     * The default implementation does nothing.
     */
    override fun visitTerminal(node: TerminalNode) {}

    /**
     * The default implementation does nothing.
     */
    override fun visitErrorNode(node: ErrorNode) {}
}
