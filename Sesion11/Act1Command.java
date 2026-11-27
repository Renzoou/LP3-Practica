public class Act1Command {

    // Receptor
    static class Televisor {
        private boolean encendido = false;
        private int volumen = 10;
        private int canal = 1;

        void encender() {
            encendido = true;
            System.out.println("Televisor encendido");
        }

        void apagar() {
            encendido = false;
            System.out.println("Televisor apagado");
        }

        void subirVolumen() {
            if (!disponible()) return;
            if (volumen < 100) volumen++;
            System.out.println("Volumen: " + volumen);
        }

        void bajarVolumen() {
            if (!disponible()) return;
            if (volumen > 0) volumen--;
            System.out.println("Volumen: " + volumen);
        }

        void cambiarCanal(int nuevo) {
            if (!disponible()) return;
            if (nuevo < 1 || nuevo > 100) {
                System.out.println("Canal no valido: " + nuevo);
                return;
            }
            canal = nuevo;
            System.out.println("Canal: " + canal);
        }

        private boolean disponible() {
            if (!encendido) System.out.println("Accion ignorada: el televisor esta apagado");
            return encendido;
        }
    }

    interface Comando {
        void ejecutar();
    }

    static class Encender implements Comando {
        private final Televisor tv;
        Encender(Televisor tv) { this.tv = tv; }
        public void ejecutar() { tv.encender(); }
    }

    static class Apagar implements Comando {
        private final Televisor tv;
        Apagar(Televisor tv) { this.tv = tv; }
        public void ejecutar() { tv.apagar(); }
    }

    static class SubirVolumen implements Comando {
        private final Televisor tv;
        SubirVolumen(Televisor tv) { this.tv = tv; }
        public void ejecutar() { tv.subirVolumen(); }
    }

    static class BajarVolumen implements Comando {
        private final Televisor tv;
        BajarVolumen(Televisor tv) { this.tv = tv; }
        public void ejecutar() { tv.bajarVolumen(); }
    }

    static class CambiarCanal implements Comando {
        private final Televisor tv;
        private final int canal;
        CambiarCanal(Televisor tv, int canal) { this.tv = tv; this.canal = canal; }
        public void ejecutar() { tv.cambiarCanal(canal); }
    }

    // Invocador
    static class ControlRemoto {
        private Comando comando;

        void setComando(Comando comando) { this.comando = comando; }

        void presionarBoton() {
            if (comando != null) comando.ejecutar();
        }
    }

    static void pulsar(ControlRemoto control, Comando comando) {
        control.setComando(comando);
        control.presionarBoton();
    }

    public static void main(String[] args) {
        Televisor tv = new Televisor();
        ControlRemoto control = new ControlRemoto();

        pulsar(control, new SubirVolumen(tv)); // apagado
        pulsar(control, new Encender(tv));
        pulsar(control, new SubirVolumen(tv));
        pulsar(control, new SubirVolumen(tv));
        pulsar(control, new BajarVolumen(tv));
        pulsar(control, new CambiarCanal(tv, 13));
        pulsar(control, new CambiarCanal(tv, 150));
        pulsar(control, new Apagar(tv));
    }
}
