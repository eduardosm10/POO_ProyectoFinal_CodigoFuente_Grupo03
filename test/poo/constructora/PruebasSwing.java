package poo.constructora;

import java.awt.Component;
import java.awt.Container;
import javax.swing.*;
import poo.constructora.gui.*;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.Administrador;

/** Pruebas de navegación y ventanas independientes, sin dependencias externas. */
public class PruebasSwing {
    private static int aprobadas;
    private static void comprobar(String nombre, boolean condicion) {
        if (!condicion) throw new AssertionError(nombre);
        System.out.println("PASS | " + nombre);
        aprobadas++;
    }
    private static JButton boton(Container padre, String texto) {
        for (Component c : padre.getComponents()) {
            if (c instanceof JButton && ((JButton)c).getText().equals(texto)) return (JButton)c;
            if (c instanceof Container) {
                JButton b = boton((Container)c, texto);
                if (b != null) return b;
            }
        }
        return null;
    }
    private static JTable tabla(Container padre) {
        for (Component c : padre.getComponents()) {
            if (c instanceof JTable) return (JTable)c;
            if (c instanceof Container) {
                JTable t = tabla((Container)c);
                if (t != null) return t;
            }
        }
        return null;
    }
    private static void ejecutar() {
        SistemaInmobiliario s = new SistemaInmobiliario();
        VentanaAcceso acceso = new VentanaAcceso(s);
        acceso.setVisible(true);
        comprobar("Inicio de sesión JFrame", acceso.isShowing());
        acceso.dispose();
        String[] usuarios = {"admin", "asesor", "ing"};
        String[][] opciones = {
            {"1. Personal (RF01)", "2. Proyectos y unidades (RF02)", "3. Adicionales y paquetes (RF04)", "4. Mapa por torre y piso (RF10)", "5. Reportes gerenciales (RF08)"},
            {"1. Clientes (RF03)", "2. Mapa por torre y piso (RF10)", "3. Nueva venta / separación (RF05)", "4. Ventas, pagos y facturación (RF06-RF07)"},
            {"1. Avance de obra y entrega (RF06)", "2. Mapa por torre y piso (RF10)"}
        };
        String[][] clases = {
            {"VentanaPersonal","VentanaProyectos","VentanaAdicionales","VentanaMapa","VentanaReportes"},
            {"VentanaClientes","VentanaMapa","VentanaSeparacion","VentanaPagos"},
            {"VentanaObra","VentanaMapa"}
        };
        for (int i = 0; i < usuarios.length; i++) {
            s.autenticar(usuarios[i], "123");
            VentanaPrincipal menu = new VentanaPrincipal(s);
            menu.setVisible(true);
            comprobar("Menú visible: " + usuarios[i], menu.isShowing());
            for (int j = 0; j < opciones[i].length; j++) {
                VentanaModulo anterior = menu.getVentanaActiva();
                JButton b = boton(menu, opciones[i][j]);
                if (b == null) throw new AssertionError(opciones[i][j]);
                b.doClick();
                VentanaModulo actual = menu.getVentanaActiva();
                comprobar("JFrame independiente: " + usuarios[i] + " / " + clases[i][j],
                        actual != null && actual.isShowing() && actual.getClass().getSimpleName().equals(clases[i][j]) && (anterior == null || !anterior.isDisplayable()));
                if (actual instanceof VentanaReportes) {
                    for (String nombre : new String[]{"1. Inventario por proyecto y torre", "2. Productividad del personal", "3. Cartera morosa"}) {
                        JButton reporte = boton(actual, nombre);
                        if (reporte == null) throw new AssertionError(nombre);
                        reporte.doClick();
                        comprobar("RF08 " + nombre, tabla(actual) != null && tabla(actual).getRowCount() > 0);
                    }
                }
            }
            if (i != 0) {
                comprobar("RF09 sin menú de personal: " + usuarios[i], boton(menu, opciones[0][0]) == null);
                boolean rechazo = false;
                try { new VentanaPersonal(s); } catch (IllegalArgumentException e) { rechazo = true; }
                comprobar("RF09 acceso directo denegado: " + usuarios[i], rechazo);
            }
            VentanaModulo ultima = menu.getVentanaActiva();
            boton(ultima, "Volver al menú principal").doClick();
            comprobar("Regreso al menú: " + usuarios[i], !ultima.isDisplayable() && menu.isShowing());
            menu.dispose();
        }
        s.autenticar("admin", "123");
        VentanaPrincipal menu = new VentanaPrincipal(s); menu.setVisible(true);
        boton(menu, opciones[0][0]).doClick();
        int antes = tabla(menu.getVentanaActiva()).getRowCount();
        if (!s.registrarEmpleado(new Administrador("87654321", "Prueba", "Ventanas", "nuevo", "123")).equals("OK")) throw new AssertionError("Datos compartidos");
        boton(menu, opciones[0][0]).doClick();
        comprobar("Los módulos comparten los arreglos del sistema", tabla(menu.getVentanaActiva()).getRowCount() == antes + 1);
        VentanaModulo modulo = menu.getVentanaActiva();
        boton(menu, "Cerrar sesión").doClick();
        comprobar("Cerrar sesión elimina la ventana del módulo", !modulo.isDisplayable() && s.getActualUsuario() == null);
        for (java.awt.Window ventana : java.awt.Window.getWindows()) ventana.dispose();
    }
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> ejecutar());
        System.out.println("TOTAL: " + aprobadas + " comprobaciones gráficas aprobadas.");
        System.exit(0);
    }
}
