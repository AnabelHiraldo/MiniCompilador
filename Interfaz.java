import javax.swing.*;
import java.awt.*;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Interfaz extends JFrame {

    JTextArea codigo = new JTextArea();
    JTextArea tokensArea = new JTextArea();
    JTextArea astArea = new JTextArea();
    JTextArea jsArea = new JTextArea();
    JTextArea errores = new JTextArea();

    public Interfaz() {
        setTitle(" Mini Compilador IDE");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🎨 Tema oscuro
        Color bg = new Color(30, 30, 30);
        Color fg = new Color(220, 220, 220);
        Font font = new Font("Consolas", Font.PLAIN, 14);

        configurar(codigo, bg, fg, font);
        configurar(tokensArea, bg, fg, font);
        configurar(astArea, bg, fg, font);
        configurar(jsArea, bg, fg, font);
        configurar(errores, bg, Color.RED, font);

        // Botón
        JButton compilar = new JButton("▶ Compilar");
        compilar.setBackground(new Color(0, 120, 215));
        compilar.setForeground(Color.WHITE);
        compilar.setFocusPainted(false);
        compilar.addActionListener(e -> compilar());

        // PANEL SUPERIOR (código)
        JPanel panelCodigo = new JPanel(new BorderLayout());
        panelCodigo.add(new JLabel("Código Fuente"), BorderLayout.NORTH);
        panelCodigo.add(new JScrollPane(codigo), BorderLayout.CENTER);

        // PANEL INFERIOR (tokens, AST, JS)
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Tokens", new JScrollPane(tokensArea));
        tabs.add("Arbol (AST)", new JScrollPane(astArea));
        tabs.add("JavaScript", new JScrollPane(jsArea));
        tabs.add("Errores", new JScrollPane(errores));

        // SPLIT PRINCIPAL
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                panelCodigo, tabs);

        split.setDividerLocation(300);

        setLayout(new BorderLayout());
        add(compilar, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);
    }

    void configurar(JTextArea area, Color bg, Color fg, Font font) {
        area.setBackground(bg);
        area.setForeground(fg);
        area.setFont(font);
        area.setCaretColor(Color.WHITE);
    }

    void compilar() {
        try {
            errores.setText("");

            String input = codigo.getText();

            CharStream cs = CharStreams.fromString(input);
            LenguajeLexer lexer = new LenguajeLexer(cs);

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();

            // 🔹 TOKENS
            StringBuilder tok = new StringBuilder();
            for (Token t : tokens.getTokens()) {
                tok.append(t.getText()).append(" -> ")
                        .append(LenguajeLexer.VOCABULARY.getSymbolicName(t.getType()))
                        .append("\n");
            }
            tokensArea.setText(tok.toString());

            // 🔹 PARSER
            LenguajeParser parser = new LenguajeParser(tokens);
            ParseTree tree = parser.prog();

            // 🔹 AST
            astArea.setText(tree.toStringTree(parser));

            // 🔹 VISITOR
            MiVisitor visitor = new MiVisitor();
            visitor.visit(tree);

            jsArea.setText(visitor.codigoJS.toString());

        } catch (Exception e) {
            errores.setText(" Error:\n" + e.getMessage());
        }
    }
}