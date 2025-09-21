import java.util.Objects;

public class UnidadMedida {
    public Long id;
    public String denominacion;

    public UnidadMedida(Long id, String denominacion) {
        this.id = id;
        this.denominacion = denominacion;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getDenominacion() {
        return denominacion;
    }
    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof UnidadMedida)) return false;
        UnidadMedida that = (UnidadMedida) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

    @Override
    public String toString(){
        return "UnidadMedida [id=" + id + ", denominacion=" + denominacion + "]";
    }   
}
