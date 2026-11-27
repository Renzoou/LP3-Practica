import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Binding manual de una lista de objetos Estudiante con un JTable
public class SimilarBinding {
    static class Estudiante {
        private String nombre, carrera;
        private int nota;
        Estudiante(String nombre, String carrera, int nota) { setNombre(nombre); setCarrera(carrera); setNota(nota); }
        String getNombre() { return nombre; }
        void setNombre(String nombre) { this.nombre = nombre; }
        String getCarrera() { return carrera; }
        void setCarrera(String carrera) { this.carrera = carrera; }
        int getNota() { return nota; }
        void setNota(int nota) { this.nota = nota; }
    }

    static class ModeloEstudiantes extends AbstractTableModel {
        private final String[] columnas = {"Nombre", "Carrera", "Nota"};
        private final List<Estudiante> lista = new ArrayList<>();
        public int getRowCount() { return lista.size(); }
        public int getColumnCount() { return columnas.length; }
        public String getColumnName(int c) { return columnas[c]; }
        public Object getValueAt(int f, int c) {
            Estudiante e = lista.get(f);
            return c == 0 ? e.getNombre() : c == 1 ? e.getCarrera() : e.getNota();
        }
        Estudiante get(int f) { return lista.get(f); }
        void agregar(Estudiante e) { lista.add(e); fireTableRowsInserted(lista.size() - 1, lista.size() - 1); }
        void actualizado(int f) { fireTableRowsUpdated(f, f); }
        void eliminar(int f) { lista.remove(f); fireTableRowsDeleted(f, f); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Registro de estudiantes");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ModeloEstudiantes modelo = new ModeloEstudiantes();
            modelo.agregar(new Estudiante("Ana Torres", "Sistemas", 17));
            modelo.agregar(new Estudiante("Luis Vega", "Industrial", 14));
            JTable tabla = new JTable(modelo);
            tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            JTextField nombre = new JTextField(), carrera = new JTextField(), nota = new JTextField();
            JButton agregar = new JButton("Agregar"), actualizar = new JButton("Actualizar"), eliminar = new JButton("Eliminar");

            // modelo -> vista: al elegir una fila se llenan los campos
            tabla.getSelectionModel().addListSelectionListener(ev -> {
                int f = tabla.getSelectedRow();
                if (f < 0) return;
                nombre.setText(modelo.get(f).getNombre());
                carrera.setText(modelo.get(f).getCarrera());
                nota.setText(String.valueOf(modelo.get(f).getNota()));
            });

            // vista -> modelo, con validacion
            Runnable avisar = () -> JOptionPane.showMessageDialog(ventana, "Complete los campos. La nota va de 0 a 20.");
            agregar.addActionListener(ev -> {
                Estudiante e = leer(nombre, carrera, nota);
                if (e == null) avisar.run(); else modelo.agregar(e);
            });
            actualizar.addActionListener(ev -> {
                int f = tabla.getSelectedRow();
                Estudiante e = leer(nombre, carrera, nota);
                if (f < 0) { JOptionPane.showMessageDialog(ventana, "Seleccione una fila."); return; }
                if (e == null) { avisar.run(); return; }
                Estudiante actual = modelo.get(f);
                actual.setNombre(e.getNombre());
                actual.setCarrera(e.getCarrera());
                actual.setNota(e.getNota());
                modelo.actualizado(f);
            });
            eliminar.addActionListener(ev -> {
                int f = tabla.getSelectedRow();
                if (f >= 0) modelo.eliminar(f);
            });

            JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 6));
            formulario.add(new JLabel("Nombre:"));       formulario.add(nombre);
            formulario.add(new JLabel("Carrera:"));      formulario.add(carrera);
            formulario.add(new JLabel("Nota (0-20):"));  formulario.add(nota);
            JPanel botones = new JPanel();
            botones.add(agregar); botones.add(actualizar); botones.add(eliminar);
            JPanel arriba = new JPanel(new BorderLayout());
            arriba.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
            arriba.add(formulario, BorderLayout.CENTER);
            arriba.add(botones, BorderLayout.SOUTH);

            ventana.add(arriba, BorderLayout.NORTH);
            ventana.add(new JScrollPane(tabla), BorderLayout.CENTER);
            ventana.setSize(460, 380);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }

    static Estudiante leer(JTextField nombre, JTextField carrera, JTextField nota) {
        try {
            int n = Integer.parseInt(nota.getText().trim());
            if (nombre.getText().isBlank() || carrera.getText().isBlank() || n < 0 || n > 20) return null;
            return new Estudiante(nombre.getText().trim(), carrera.getText().trim(), n);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
