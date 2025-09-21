import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class Articulo {
    protected Long id;
    protected String denominacion;
    protected Double precioVenta;
    protected Categoria categoria;
    protected UnidadMedida unidadMedida;
    protected Set<Imagen> imagenes = new HashSet<>();

    public Articulo(long id, String denominacion, Double precioVenta, Categoria categoria, UnidadMedida unidadMedida) {
        this.id = id;
        this.denominacion = denominacion;
        this.precioVenta = precioVenta;
    }

    public Articulo(Long id, String denominacion, Double precioVenta) {
        this.id = id;
        this.denominacion = denominacion;
        this.precioVenta = precioVenta;
    }

    public Long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getDenominacion() {
        return denominacion;
    }
    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public Double getPrecioVenta() {
        return precioVenta;
    }
    public void setPrecioVenta(Double precioVenta) {
        this.precioVenta = precioVenta;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    public UnidadMedida getUnidadMedida() {
        return unidadMedida;
    }
    public void setUnidadMedida(UnidadMedida unidadMedida) {
        this.unidadMedida = unidadMedida;
    }
    public Set<Imagen> getImagenes() {
        return imagenes;
    }
    public void setImagenes(Imagen img) {
        this.imagenes.add(img);
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Articulo)) return false;
        Articulo articulo = (Articulo) o;
        return Objects.equals(id, articulo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Articulo [id=" + id + ", denominacion=" + denominacion + ", PrecioVenta=" + precioVenta + ", categoria=" + (categoria != null ? categoria.getDenominacion() : null) + "]";
    }

    public void addImagen(Imagen img) {
        this.imagenes.add(img);
    }
}

