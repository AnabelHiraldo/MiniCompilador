public class MiVisitor extends LenguajeBaseVisitor<Integer> {

    TablaSimbolos tabla = new TablaSimbolos();
    StringBuilder codigoJS = new StringBuilder(); // 🔥 nombre correcto

    @Override
    public Integer visitDeclaracion(LenguajeParser.DeclaracionContext ctx) {
        String id = ctx.ID().getText();
        int valor = visit(ctx.expr());

        tabla.declarar(id, valor);

        codigoJS.append("let ").append(id).append(" = ").append(valor).append(";\n");

        return valor;
    }

    @Override
    public Integer visitExpr(LenguajeParser.ExprContext ctx) {

        // Caso: expr + term
        if (ctx.getChildCount() == 3) {
            int left = visit(ctx.expr());
            int right = visit(ctx.term());
            return left + right;
        }

        // Caso: solo term
        return visit(ctx.term());
    }

    @Override
    public Integer visitTerm(LenguajeParser.TermContext ctx) {

        if (ctx.NUM() != null) {
            return Integer.parseInt(ctx.NUM().getText());
        }

        if (ctx.ID() != null) {
            return tabla.obtener(ctx.ID().getText());
        }

        return 0;
    }
}