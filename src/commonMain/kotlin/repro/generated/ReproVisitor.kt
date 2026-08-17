// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import org.antlr.v4.kotlinruntime.tree.ParseTreeVisitor

/**
 * This interface defines a complete generic visitor for a parse tree produced by [ReproParser].
 *
 * @param T The return type of the visit operation.
 *   Use [Unit] for operations with no return type
 */
public interface ReproVisitor<T> : ParseTreeVisitor<T> {
    /**
     * Visit a parse tree produced by [ReproParser.pattern].
     *
     * @param ctx The parse tree
     * @return The visitor result
     */
    public fun visitPattern(ctx: ReproParser.PatternContext): T

    /**
     * Visit a parse tree produced by [ReproParser.groupedpattern].
     *
     * @param ctx The parse tree
     * @return The visitor result
     */
    public fun visitGroupedpattern(ctx: ReproParser.GroupedpatternContext): T

    /**
     * Visit a parse tree produced by [ReproParser.solosequence].
     *
     * @param ctx The parse tree
     * @return The visitor result
     */
    public fun visitSolosequence(ctx: ReproParser.SolosequenceContext): T

    /**
     * Visit a parse tree produced by [ReproParser.throwvalue].
     *
     * @param ctx The parse tree
     * @return The visitor result
     */
    public fun visitThrowvalue(ctx: ReproParser.ThrowvalueContext): T

}
