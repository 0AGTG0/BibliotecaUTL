package modelo;

import java.sql.Connection;
import java.sql.*;
import java.sql.PreparedStatement;

public class consultasLibros extends conexion{
    
    public boolean registrar(Libro libro){
        Connection con = getConexion();
        
        String sql = "INSERT INTO libros(isbn,titulo,autor,editorial,stock) VALUES(?,?,?,?,?)";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.getStock());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                //simepre cerrar la conexion 
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }        
    }
    
    public boolean buscar(Libro libro){
         Connection con = getConexion();
        ResultSet rs = null;
        
        String sql = "SELECT * FROM libros WHERE isbn = ? ";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            rs = ps.executeQuery();
            
            if(rs.next()){
                libro.setIsbn(rs.getString("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setStock(Integer.parseInt(rs.getString("stock")));
            return true;
            }
            return false;
         }catch(SQLException e){
            System.err.println(e);
            return false;
         }finally{
            try{
                //simepre cerrar la conexion 
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }        
    }
    
    public boolean modificar(Libro libro){
        Connection con = getConexion();
        
        String sql = "UPDATE libros SET titulo = ?, autor = ?, editorial = ?, stock = ? WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setInt(4, libro.getStock());
            ps.setString(5, libro.getIsbn());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                //simepre cerrar la conexion 
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }        
    }
    
    public boolean eliminar(Libro libro){
        Connection con = getConexion();
        
        String sql = "DELETE FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                //simepre cerrar la conexion 
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }        
    }
    
}
