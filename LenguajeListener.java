// Generated from Lenguaje.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link LenguajeParser}.
 */
public interface LenguajeListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(LenguajeParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(LenguajeParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(LenguajeParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(LenguajeParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(LenguajeParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(LenguajeParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link LenguajeParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(LenguajeParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link LenguajeParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(LenguajeParser.TermContext ctx);
}