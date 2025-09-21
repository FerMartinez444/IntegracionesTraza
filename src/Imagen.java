import java.util.Objects;

public class Imagen {
    private Long id;
    private String denominacion;

    public Imagen(Long id, String denominacion) {
        this.id = id;
        this.denominacion = denominacion;
    }

    private Long getId() {
        return id;
    }
    private void setId(Long id) {
        this.id = id;
    }
    private String getDenominacion() {
        return denominacion;
    }
    private void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Imagen)) return false;
        Imagen that = (Imagen) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Imagen [id=" + id + ", denominacion=" + denominacion + "]";
    }
}
