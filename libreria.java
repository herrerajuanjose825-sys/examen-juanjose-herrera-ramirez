import javax.print.DocFlavor.STRING;

public class libreria {
    private String titulo;
    private String autor;
    private int año;
    private int precio;
    private int cantidad;
    private int precioalto;

    public libreria() {
    }

    public libreria(String titulo, String autor, int año, int precio, int cantidad, int precioalto) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.precio = precio;
        this.cantidad = cantidad;
        this.precioalto=precioalto;
    }

    
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getAño() {
        return año;
    }
    public void setAño(int año) {
        this.año = año;
    }
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getPrecioalto() {
        return precioalto;
    }

    public void setPrecioalto(int precioalto) {
        this.precioalto = precioalto;
    }

    
    
}
