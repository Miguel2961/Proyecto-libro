package com.biblioteca.gestion.service;
import com.biblioteca.gestion.model.Libro;
import java.util.ArrayList;

public class LibroService {
    
    private ArrayList<Libro> libros = new ArrayList<>();

    public void addLibro(Libro libro) {
        libros.add(libro);
    }   

    public ArrayList<Libro> listLibros() {
        return libros;
        
    }

    public void deleteLibro(String isbn){
        
        for(int i=0; i <= libros.size(); i++ ){
            if(libros.get(i).getIsbn().equals(isbn)){
                libros.remove(i);
            }

        }
        
    }

    public void consulLibroAutor(String autor){
        for(Libro lib : libros){
            if(lib.getAutor() == autor ){
               lib.lists();
               return;
            }

        }

    }

    public void consulLibroTitulo(String titulo){
        for(Libro lib : libros){
            if(lib.getTitulo() == titulo ){
               lib.lists();
               return;
            }

        }

    }

}
