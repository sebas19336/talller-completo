public class objMtrz {
    String Nombre;
    Double Precio;
    int Cantidad;
    String Autor;
    int fila;
    boolean Dispo;
    public String getAutor() {
        return Autor;
    }
    public void setAutor(String autor) {
        Autor = autor;
    }
    public objMtrz() {
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public Double getPrecio() {
        return Precio;
    }
    public void setPrecio(Double precio) {
        Precio = precio;
    }
    public int getCantidad() {
        return Cantidad;
    }
    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }
    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public void setDispo(boolean dispo) {
        this.Dispo = dispo;
    }

    public boolean isDispo() {
        return Dispo;
    }
    
}
