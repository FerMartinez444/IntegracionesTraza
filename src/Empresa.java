import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Long cuit;
    private String logo;
    private Set<Sucursal> sucursales = new HashSet<>();

    public Empresa(Long id, String nombre, String razonSocial, Long cuit, String logo) {
        this.id = id;
        this.nombre = nombre;
        this.razonSocial = razonSocial;
        this.cuit = cuit;
        this.logo = logo;
    }

    public String getLogo() {
        return logo;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getCuit() {
        return cuit;
    }

    public void setCuit(Long cuit) {
        this.cuit = cuit;
    }

    public Set<Sucursal> getSucursales() {
        return sucursales;
    }

    public void addSucursal(Sucursal s) {
        sucursales.add(s);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Empresa)) return false;
        Empresa that = (Empresa) o;
        return Objects.equals(id, this.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cuit=" + cuit +
                ", sucursales=" + sucursales.size() +
                '}';
    }
}
