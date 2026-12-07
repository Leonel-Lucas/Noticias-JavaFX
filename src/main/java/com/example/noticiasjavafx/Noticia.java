package com.example.noticiasjavafx;

public class Noticia {

    public int IdNoticia;
    public String Titulo;
    public String NombreAutor;
    public String FechaNoticia;
    public String TipoTema;
    public String Descripcion;
    public String Imagen;

    public Noticia(int id,String t,String N,String F, String TT, String D,String i) {
        this.IdNoticia=id;
        this.Titulo=t;
        this.NombreAutor=N;
        this.FechaNoticia=F;
        this.TipoTema= TT;
        this.Descripcion=D;
        this.Imagen=i;
    }

    @Override
    public String toString() {
        return Titulo;
    }
}
