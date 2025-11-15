package biblioteca.simple.contratos;

import biblioteca.simple.modelo.Usuario;

// La interfaz Prestable define el comportamiento que deben tener
// los objetos que pueden ser prestados (como libros, películas, etc.)
public interface Prestable {

    // Metodo para prestar el objeto a un usuario.
    // Cada clase que implemente esta interfaz decidirá cómo gestionarlo internamente.
    void prestar(Usuario u);

    // Metodo para devolver el objeto prestado.
    //void debe dejar el objeto como "no prestado".
    void devolver();

    // Metodo que indica si el objeto está actualmente prestado o no.
    boolean estaPrestado();
}
