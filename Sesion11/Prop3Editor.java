import java.util.ArrayDeque;
import java.util.Deque;

public class Prop3Editor {

    // Receptor
    static class Documento {
        private final StringBuilder texto = new StringBuilder();

        void escribir(String s) { texto.append(s); }
        void borrar(int n) { texto.setLength(texto.length() - n); }
        void mostrar(String accion) {
            System.out.println(accion + " -> \"" + texto + "\"");
        }
    }

    interface Comando {
        void ejecutar();
        void deshacer();
    }

    static class Escribir implements Comando {
        private final Documento doc;
        private final String fragmento;

        Escribir(Documento doc, String fragmento) {
            this.doc = doc;
            this.fragmento = fragmento;
        }
        public void ejecutar() { doc.escribir(fragmento); }
        public void deshacer() { doc.borrar(fragmento.length()); }
    }

    // Invocador con historial
    static class Editor {
        private final Deque<Comando> hechos = new ArrayDeque<>();
        private final Deque<Comando> deshechos = new ArrayDeque<>();

        void ejecutar(Comando c) {
            c.ejecutar();
            hechos.push(c);
            deshechos.clear();
        }

        void deshacer() {
            if (hechos.isEmpty()) {
                System.out.println("Nada que deshacer");
                return;
            }
            Comando c = hechos.pop();
            c.deshacer();
            deshechos.push(c);
        }

        void rehacer() {
            if (deshechos.isEmpty()) {
                System.out.println("Nada que rehacer");
                return;
            }
            Comando c = deshechos.pop();
            c.ejecutar();
            hechos.push(c);
        }
    }

    public static void main(String[] args) {
        Documento doc = new Documento();
        Editor editor = new Editor();

        editor.ejecutar(new Escribir(doc, "Hola"));
        doc.mostrar("Escribir");
        editor.ejecutar(new Escribir(doc, " mundo"));
        doc.mostrar("Escribir");
        editor.deshacer();
        doc.mostrar("Deshacer");
        editor.rehacer();
        doc.mostrar("Rehacer ");
        editor.deshacer();
        editor.deshacer();
        doc.mostrar("Deshacer x2");
        editor.deshacer();
    }
}
