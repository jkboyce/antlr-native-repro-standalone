// Generated from /Users/jack/Documents/code/antlr-native-repro/antlr/Repro.g4 by ANTLR 4.13.1
package repro.generated

import org.antlr.v4.kotlinruntime.tree.AbstractParseTreeVisitor

/**
 * This class provides an empty implementation of [ReproVisitor],
 * which can be extended to create a visitor which only needs to handle a subset
 * of the available methods.
 *
 * @param T The return type of the visit operation.
 *   Use [Unit] for operations with no return type
 */
public abstract class ReproBaseVisitor<T> : AbstractParseTreeVisitor<T>(), ReproVisitor<T> {
    /**
     * The default implementation returns the result of calling [visitChildren] on [ctx].
     */
    override fun visitPattern(ctx: ReproParser.PatternContext): T {
        return this.visitChildren(ctx)
    }
    /**
     * The default implementation returns the result of calling [visitChildren] on [ctx].
     */
    override fun visitGroupedpattern(ctx: ReproParser.GroupedpatternContext): T {
        return this.visitChildren(ctx)
    }
    /**
     * The default implementation returns the result of calling [visitChildren] on [ctx].
     */
    override fun visitSolosequence(ctx: ReproParser.SolosequenceContext): T {
        return this.visitChildren(ctx)
    }
    /**
     * The default implementation returns the result of calling [visitChildren] on [ctx].
     */
    override fun visitThrowvalue(ctx: ReproParser.ThrowvalueContext): T {
        return this.visitChildren(ctx)
    }
}
