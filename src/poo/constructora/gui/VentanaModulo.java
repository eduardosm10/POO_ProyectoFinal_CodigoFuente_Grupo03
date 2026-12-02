package poo.constructora.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import poo.constructora.gestion.SistemaInmobiliario;
import poo.constructora.modelo.*;

/** Comportamiento común de las ventanas de gestión Swing. */
public class VentanaModulo extends JFrame {
    protected SistemaInmobiliario sistema;

    public VentanaModulo() { }

    protected VentanaModulo(SistemaInmobiliario sistema, String titulo, String rol) {
        this.sistema = sistema;
        Empleado usuario = sistema.getActualUsuario();
        if (usuario == null || (!rol.equals("Todos") && !rol.equals(usuario.getRol()))) {
            throw new IllegalArgumentException("Acceso denegado para este módulo.");
        }
        setTitle(titulo);
        setSize(1120, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    protected void prepararVentana(JPanel contenido) {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton actualizar = new JButton("Actualizar");
        JButton volver = new JButton("Volver al menú principal");
        actualizar.addActionListener(e -> safe(() -> actualizarAll()));
        volver.addActionListener(e -> dispose());
        barra.add(actualizar);
        barra.add(volver);
        add(barra, BorderLayout.NORTH);
        add(contenido, BorderLayout.CENTER);
        actualizarAll();
    }

    protected void actualizarAll() { }

    protected void safe(AccionPantalla r){try{r.run();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}}

    protected void result(String r){if(!"OK".equals(r))throw new IllegalArgumentException(r);actualizarAll();JOptionPane.showMessageDialog(this,"Registro guardado");}

    protected int selected(JTable t){int i=t.getSelectedRow();if(i<0)throw new IllegalArgumentException("Seleccione un registro");return t.convertRowIndexToModel(i);}

    protected void delete(AccionPantalla r) {
        if(JOptionPane.showConfirmDialog(this,"¿Eliminar el registro seleccionado?","Confirmación",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)safe(()-> {
            r.run();actualizarAll();
        });
    }

    protected DefaultTableModel model(String[] columns,int rows){return new DefaultTableModel(columns,rows){@Override public boolean isCellEditable(int r,int c){return false;}};}

    protected void mostrarTextoWindow(String title, String content) {
        JTextArea area = new JTextArea(content, 22, 50);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), title, JOptionPane.INFORMATION_MESSAGE);
    }

    protected void actualizarProyectoCombo(JComboBox<Proyecto> cbo) {
        if (cbo == null) return;
        Object prev = cbo.getSelectedItem();
        cbo.removeAllItems();
        for (int i = 0; i < sistema.getCantidadProyectos(); i++) if(!(sistema.getActualUsuario() instanceof IngenieroResidente)||sistema.esAsignadoProyecto(sistema.getProyectos()[i]))cbo.addItem(sistema.getProyectos()[i]);
        if (prev != null) for(int i=0;i<cbo.getItemCount();i++)if(cbo.getItemAt(i)==prev)cbo.setSelectedIndex(i);
    }
}
