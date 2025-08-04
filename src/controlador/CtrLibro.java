package controlador;

import javax.swing.JOptionPane;
import modelo.Libro;
import modelo.consultasLibros;
import vista.frmLibros;

public class CtrLibro {
    
    private Libro libro;
    private frmLibros vista;
    private consultasLibros consulta;

    public CtrLibro(Libro libro, frmLibros vista, consultasLibros consulta) {
        this.libro = libro;
        this.vista = vista;
        this.consulta = consulta;
        
        this.vista.getBtnGuardar().addActionListener(e->guardar());
        this.vista.getBtnBuscar().addActionListener(e->buscar());
        this.vista.getBtnModificar().addActionListener(e->modificar());
        this.vista.getBtnEliminar().addActionListener(e->eliminar());
        this.vista.getBtnLimpiar().addActionListener(e->limpiar());
    }
    
    public void iniciar(){
        vista.setTitle("Biblioteca Otaku");
        vista.setLocationRelativeTo(null);
    }
    
    public void guardar(){
        this.libro.setIsbn(this.vista.getTxtISBN().getText());
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setEditorial(this.vista.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        
        if(this.consulta.registrar(libro)){
            JOptionPane.showMessageDialog(null, "Libro Guardado.");
        }else{
            JOptionPane.showMessageDialog(null, "Libro Inguardado... CTM");
        }
        this.limpiarFormulario();
    }
    
    public void buscar(){
        this.libro.setIsbn(this.vista.getTxtISBN().getText());
        
        if(this.consulta.buscar(libro)){
            this.vista.setTxtTitulo(this.libro.getTitulo());
            this.vista.setTxtAutor(this.libro.getAutor());
            this.vista.setTxtEditorial(this.libro.getEditorial());
            this.vista.setTxtStock(Integer.toString(this.libro.getStock()));
         }else {
            JOptionPane.showMessageDialog(null, "Libro no encontrado");
            this.limpiarFormulario();
        }
    }
    
    public void modificar(){
        this.libro.setIsbn(this.vista.getTxtISBN().getText());
        this.libro.setTitulo(this.vista.getTxtTitulo().getText());
        this.libro.setAutor(this.vista.getTxtAutor().getText());
        this.libro.setEditorial(this.vista.getTxtEditorial().getText());
        this.libro.setStock(Integer.parseInt(this.vista.getTxtStock().getText()));
        
        if(this.consulta.modificar(libro)){
            JOptionPane.showMessageDialog(null, "Libro modificado");
        }else{
            JOptionPane.showMessageDialog(null, "Libro no modificado... CTM");
        }
        this.limpiarFormulario();
    }
    
    public void eliminar(){
        this.libro.setIsbn(this.vista.getTxtISBN().getText());
        
        if(this.consulta.eliminar(libro)){
            JOptionPane.showMessageDialog(null, "Libro eliminado");
        }else{
            JOptionPane.showMessageDialog(null, "Libro no eliminado... CTM");
        }
        this.limpiarFormulario();
    }
    
    public void limpiar(){
        this.limpiarFormulario();
    }
    
    private void limpiarFormulario(){
        this.vista.getTxtISBN().setText(null);
        this.vista.getTxtTitulo().setText(null);
        this.vista.getTxtAutor().setText(null);
        this.vista.getTxtEditorial().setText(null);
        this.vista.getTxtStock().setText(null);
    }
    
}
