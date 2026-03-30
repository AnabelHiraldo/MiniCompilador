import java.util.*;

public class TablaSimbolos {

    Map<String, Integer> tabla = new HashMap<>();

    void declarar(String id, int valor) {
        tabla.put(id, valor);
    }

    int obtener(String id) {
        return tabla.getOrDefault(id, 0);
    }

    public String mostrar() {
        return tabla.toString();
    }
}