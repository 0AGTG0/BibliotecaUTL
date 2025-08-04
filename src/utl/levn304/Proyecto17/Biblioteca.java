package utl.levn304.Proyecto17;

import controlador.CtrLibro;
import modelo.Libro;
import modelo.consultasLibros;
import vista.frmLibros;

public class Biblioteca {

    public static void main(String[] args) {
        
        frmLibros vista = new frmLibros();
        Libro libro = new Libro();
        consultasLibros consulta = new consultasLibros();
        
        CtrLibro controlador = new CtrLibro(libro,vista,consulta);
        
        controlador.iniciar();
        vista.setVisible(true);
    }
    
}
