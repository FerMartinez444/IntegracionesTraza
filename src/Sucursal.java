import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;
    private Domicilio domicilio;
    private Set<Articulo> articulos = new HashSet<>();

    public Sucursal(Long id, String nombre, LocalTime horarioApertura, LocalTime horarioCierre, boolean esCasaMatriz) {
        this.id = id;
        this.nombre = nombre;
        this.horarioApertura = horarioApertura;
        this.horarioCierre = horarioCierre;
        this.esCasaMatriz = esCasaMatriz;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalTime getHorarioApertura() {
        return horarioApertura;
    }

    public LocalTime getHorarioCierre() {
        return horarioCierre;
    }

    public boolean isCasaMatriz() {
        return esCasaMatriz;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }

    public Set<Articulo> getArticulos() {
        return articulos;
    }

    public void addArticulo(Articulo a) {
        articulos.add(a);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sucursal)) return false;
        Sucursal that = (Sucursal) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Sucursal{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", domicilio=" + (domicilio!=null?domicilio.getCalle():null) +
                '}';
    }

}
