package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Videojuego extends Producto implements Prestable {


    private String desarrollador;
    private Generos genero;
    private int edadMinima;
    private Plataforma plataforma;
    private double tamanioGB;

    private boolean prestado;
    private Usuario prestadoA;

    //Constructores

    public Videojuego(int id, String titulo, String anho, Formato formato, String desarrollador, Generos genero, int edadMinima, Plataforma plataforma, double tamanioGB) {
        super(id, titulo, anho, formato);
        this.desarrollador = desarrollador;
        this.genero = genero;
        this.edadMinima = edadMinima;
        this.plataforma = plataforma;
        this.tamanioGB = tamanioGB;
    }

    public Videojuego(String titulo, String anho, Formato formato, String desarrollador, Generos genero, int edadMinima, Plataforma plataforma, double tamanioGB) {
        super(titulo, anho, formato);
        this.desarrollador = desarrollador;
        this.genero = genero;
        this.edadMinima = edadMinima;
        this.plataforma = plataforma;
        this.tamanioGB = tamanioGB;
    }
    //-------------------------------------------


    // Getters
    public Generos getGenero() {
        return genero;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public Plataforma getPlataforma() {
        return plataforma;
    }

    public String getDesarrollador() {
        return desarrollador;
    }

    public double getTamanioGB() {
        return tamanioGB;
    }
    //---------------------------------------

    @Override public void prestar(Usuario u ){
        if (prestado) throw new IllegalStateException("El artículo ya está prestado.");
        this.prestado = true;
        this.prestadoA = u;
    }


    @Override public void devolver(){
        this.prestado = false;
        this.prestadoA = null;
    }


    @Override public boolean estaPrestado(){return this.prestado;}


    @Override
    public String toString() {
        return "Videojuego{" +
                "id=" + id +
                ", titulo='" + titulo + "'" +
                ", anho=" + anho +
                ", formato=" + formato +
                ", plataforma=" + plataforma +
                ", edadMinima=" + edadMinima +
                ", desarrollador=" + desarrollador +
                ", tamanioGB=" + tamanioGB +
                ", prestado=" + prestado +
                "}";
    }
}