import javax.swing.*;
import java.awt.*;

// Binding de datos manual: la vista y el modelo Persona se sincronizan con un boton
public class App {
    static class Persona {
        private String nombre;
        private int edad;
        private String sexo;
        Persona(String nombre, int edad, String sexo) { this.nombre = nombre; this.edad = edad; this.sexo = sexo; }
        String getNombre() { return nombre; }
        void setNombre(String nombre) { this.nombre = nombre; }
        int getEdad() { return edad; }
        void setEdad(int edad) { this.edad = edad; }
        String getSexo() { return sexo; }
        void setSexo(String sexo) { this.sexo = sexo; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Persona persona = new Persona("Juan Perez", 20, "Masculino");
            JFrame ventana = new JFrame("Binding de datos manual");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            // modelo -> vista (get)
            JTextField campoNombre = new JTextField(persona.getNombre(), 15);
            JTextField campoEdad = new JTextField(String.valueOf(persona.getEdad()), 15);
            JTextField campoSexo = new JTextField(persona.getSexo(), 15);
            JButton boton = new JButton("Actualizar Modelo");

            // vista -> modelo (set)
            boton.addActionListener(e -> {
                try {
                    int edad = Integer.parseInt(campoEdad.getText().trim());
                    persona.setNombre(campoNombre.getText().trim());
                    persona.setEdad(edad);
                    persona.setSexo(campoSexo.getText().trim());
                    System.out.println("Modelo actualizado:");
                    System.out.println("Nombre: " + persona.getNombre());
                    System.out.println("Edad: " + persona.getEdad());
                    System.out.println("Sexo: " + persona.getSexo());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventana, "Ingrese un numero valido para la edad.");
                }
            });

            JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
            panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
            panel.add(new JLabel("Nombre:")); panel.add(campoNombre);
            panel.add(new JLabel("Edad:"));   panel.add(campoEdad);
            panel.add(new JLabel("Sexo:"));   panel.add(campoSexo);
            panel.add(new JLabel());          panel.add(boton);
            ventana.add(panel);
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
