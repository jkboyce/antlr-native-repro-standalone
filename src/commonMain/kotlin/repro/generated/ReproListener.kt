// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import org.antlr.v4.kotlinruntime.tree.ParseTreeListener

/**
 * This interface defines a complete listener for a parse tree produced by [ReproParser].
 */
public interface ReproListener : ParseTreeListener {
    /**
     * Enter a parse tree produced by [ReproParser.pattern].
     *
     * @param ctx The parse tree
     */
    public fun enterPattern(ctx: ReproParser.PatternContext)

    /**
     * Exit a parse tree produced by [ReproParser.pattern].
     *
     * @param ctx The parse tree
     */
    public fun exitPattern(ctx: ReproParser.PatternContext)

    /**
     * Enter a parse tree produced by [ReproParser.groupedpattern].
     *
     * @param ctx The parse tree
     */
    public fun enterGroupedpattern(ctx: ReproParser.GroupedpatternContext)

    /**
     * Exit a parse tree produced by [ReproParser.groupedpattern].
     *
     * @param ctx The parse tree
     */
    public fun exitGroupedpattern(ctx: ReproParser.GroupedpatternContext)

    /**
     * Enter a parse tree produced by [ReproParser.solosequence].
     *
     * @param ctx The parse tree
     */
    public fun enterSolosequence(ctx: ReproParser.SolosequenceContext)

    /**
     * Exit a parse tree produced by [ReproParser.solosequence].
     *
     * @param ctx The parse tree
     */
    public fun exitSolosequence(ctx: ReproParser.SolosequenceContext)

    /**
     * Enter a parse tree produced by [ReproParser.throwvalue].
     *
     * @param ctx The parse tree
     */
    public fun enterThrowvalue(ctx: ReproParser.ThrowvalueContext)

    /**
     * Exit a parse tree produced by [ReproParser.throwvalue].
     *
     * @param ctx The parse tree
     */
    public fun exitThrowvalue(ctx: ReproParser.ThrowvalueContext)

}
