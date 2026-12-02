package poo.constructora;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import poo.constructora.gui.*;

/** Comprueba la vista previa Swing de los formularios sin una sesión activa. */
public class PruebasFormularios {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JFrame[] ventanas = {new VentanaAcceso(), new VentanaPrincipal(),
                new VentanaPersonal(), new VentanaProyectos(), new VentanaAdicionales(),
                new VentanaClientes(), new VentanaSeparacion(), new VentanaPagos(),
                new VentanaObra(), new VentanaReportes(), new VentanaMapa()};
            for (JFrame ventana : ventanas) {
                ventana.setVisible(true);
                if (!ventana.isShowing() || ventana.getContentPane().getComponentCount() == 0) {
                    throw new AssertionError(ventana.getClass().getSimpleName());
                }
                System.out.println("PASS | " + ventana.getClass().getSimpleName());
                ventana.dispose();
            }
            System.out.println("TOTAL: " + ventanas.length + " vistas Swing sin sesión aprobadas.");
        });
        System.exit(0);
    }
}
