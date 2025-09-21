import java.time.LocalTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Categoria> categorias = new HashSet<>();
        Set<UnidadMedida> unidades = new HashSet<>();
        Set<Articulo> articulos = new HashSet<>();
        Set<Empresa> empresas = new HashSet<>();

        Categoria pizzas = new Categoria(1L, "Pizzas");
        Categoria sandwich = new Categoria(2L, "Sandwich");
        Categoria lomos = new Categoria(3L, "Lomos");
        Categoria insumoCat = new Categoria(4L, "Insumos");
        categorias.add(pizzas); categorias.add(sandwich); categorias.add(lomos); categorias.add(insumoCat);

        UnidadMedida kg = new UnidadMedida(1L, "Kilogramos");
        UnidadMedida litro = new UnidadMedida(2L, "Litros");
        UnidadMedida gramos = new UnidadMedida(3L, "Gramos");
        unidades.add(kg); unidades.add(litro); unidades.add(gramos);

        ArticuloInsumo sal = new ArticuloInsumo(1L, "Sal", 0.0, 10.0, 100, 500, true);
        sal.setCategoria(insumoCat); sal.setUnidadMedida(kg);

        ArticuloInsumo aceite = new ArticuloInsumo(2L, "Aceite", 0.0, 120.0, 50, 200, true);
        aceite.setCategoria(insumoCat); aceite.setUnidadMedida(litro);

        ArticuloInsumo carne = new ArticuloInsumo(3L, "Carne", 0.0, 500.0, 30, 200, true);
        carne.setCategoria(insumoCat); carne.setUnidadMedida(kg);

        ArticuloInsumo harina = new ArticuloInsumo(4L, "Harina", 0.0, 20.0, 200, 1000, true);
        harina.setCategoria(insumoCat); harina.setUnidadMedida(kg);

        articulos.add(sal); articulos.add(aceite); articulos.add(carne); articulos.add(harina);

        Imagen img1 = new Imagen(1L, "imagen1_Hawaina1");
        Imagen img2 = new Imagen(2L, "imagen2_Hawaina2");
        Imagen img3 = new Imagen(3L, "imagen3_Hawaina3");
        Imagen img4 = new Imagen(4L, "imagen4_Lomo1");
        Imagen img5 = new Imagen(5L, "imagen5_Lomo2");
        Imagen img6 = new Imagen(6L, "imagen6_Lomo3");

        ArticuloManufacturadoDetalle detP1 = new ArticuloManufacturadoDetalle(1L, 1, sal);
        ArticuloManufacturadoDetalle detP2 = new ArticuloManufacturadoDetalle(2L, 2, harina);
        ArticuloManufacturadoDetalle detP3 = new ArticuloManufacturadoDetalle(3L, 1, aceite);

        ArticuloManufacturadoDetalle detL1 = new ArticuloManufacturadoDetalle(4L, 1, sal);
        ArticuloManufacturadoDetalle detL2 = new ArticuloManufacturadoDetalle(5L, 1, aceite);
        ArticuloManufacturadoDetalle detL3 = new ArticuloManufacturadoDetalle(6L, 1, carne);

        ArticuloManufacturado pizzaHawaina = new ArticuloManufacturado(100L, "Pizza Hawaina", 1200.0,
                "Pizza con jamón y piña", 15, "Hornear 10 minutos");
        pizzaHawaina.setCategoria(pizzas);
        pizzaHawaina.setUnidadMedida(gramos);
        pizzaHawaina.addImagen(img1); pizzaHawaina.addImagen(img2); pizzaHawaina.addImagen(img3);
        pizzaHawaina.addDetalle(detP1); pizzaHawaina.addDetalle(detP2); pizzaHawaina.addDetalle(detP3);

        ArticuloManufacturado lomoCompleto = new ArticuloManufacturado(101L, "Lomo Completo", 1600.0,
                "Lomo con lechuga, tomate y mayonesa", 10, "Armar y servir");
        lomoCompleto.setCategoria(lomos);
        lomoCompleto.setUnidadMedida(gramos);
        lomoCompleto.addImagen(img4); lomoCompleto.addImagen(img5); lomoCompleto.addImagen(img6);
        lomoCompleto.addDetalle(detL1); lomoCompleto.addDetalle(detL2); lomoCompleto.addDetalle(detL3);

        articulos.add(pizzaHawaina);
        articulos.add(lomoCompleto);

        Pais argentina = new Pais(1L, "Argentina");

        Provincia bsAs = new Provincia(1L, "Buenos Aires");
        Provincia cordoba = new Provincia(2L, "Córdoba");
        argentina.agregarProvincia(bsAs);
        argentina.agregarProvincia(cordoba);

        Localidad caba = new Localidad(1L, "Caba");
        Localidad laPlata = new Localidad(2L, "La Plata");
        bsAs.agregarLocalidad(caba);
        bsAs.agregarLocalidad(laPlata);

        Localidad cordobaCap = new Localidad(3L, "Córdoba Capital");
        Localidad villaCarlos = new Localidad(4L, "Villa Carlos Paz");
        cordoba.agregarLocalidad(cordobaCap);
        cordoba.agregarLocalidad(villaCarlos);

        Domicilio dCaba = new Domicilio(1L, "Av. Corrientes", 1000, 1000);
        caba.agregarDomicilio(dCaba);

        Domicilio dLaPlata = new Domicilio(2L, "Calle 50", 200, 1900);
        laPlata.agregarDomicilio(dLaPlata);

        Domicilio dCordoba = new Domicilio(3L, "Bv. Illia", 123, 5000);
        cordobaCap.agregarDomicilio(dCordoba);

        Domicilio dVillaCarlos = new Domicilio(4L, "Av. San Martín", 45, 5152);
        villaCarlos.agregarDomicilio(dVillaCarlos);

        Sucursal suc1 = new Sucursal(1L, "Sucursal CABA", LocalTime.of(8,0), LocalTime.of(23,0), true);
        suc1.setDomicilio(dCaba);
        suc1.addArticulo(pizzaHawaina);

        Sucursal suc2 = new Sucursal(2L, "Sucursal La Plata", LocalTime.of(9,0), LocalTime.of(22,0), false);
        suc2.setDomicilio(dLaPlata);
        suc2.addArticulo(lomoCompleto);

        Sucursal suc3 = new Sucursal(3L, "Sucursal Córdoba Cap", LocalTime.of(8,0), LocalTime.of(21,0), true);
        suc3.setDomicilio(dCordoba);

        Sucursal suc4 = new Sucursal(4L, "Sucursal Villa Carlos Paz", LocalTime.of(10,0), LocalTime.of(20,0), false);
        suc4.setDomicilio(dVillaCarlos);

        Empresa emp1 = new Empresa(1L, "Capri", "Capri.rce", 20333444555L, "logo1.png");
        emp1.addSucursal(suc1); emp1.addSucursal(suc2);

        Empresa emp2 = new Empresa(2L, "Barloa", "BarloaLH.", 27333444666L, "logo2.png");
        emp2.addSucursal(suc3); emp2.addSucursal(suc4);

        empresas.add(emp1); empresas.add(emp2);

        System.out.println("=== Todas las categorias ===");
        categorias.forEach(System.out::println);

        System.out.println("\n=== Todos los Artículos que son Insumos ===");
        articulos.stream().filter(a -> a instanceof ArticuloInsumo).forEach(System.out::println);

        System.out.println("\n=== Todos los Artículos Manufacturados ===");
        articulos.stream().filter(a -> a instanceof ArticuloManufacturado).forEach(System.out::println);

        Long buscarId = 100L;
        Optional<ArticuloManufacturado> buscado = articulos.stream()
                .filter(a -> a instanceof ArticuloManufacturado && a.getId().equals(buscarId))
                .map(a -> (ArticuloManufacturado) a)
                .findFirst();

        System.out.println("\n=== Buscar ArticuloManufacturado por id=" + buscarId + " ===");
        if (buscado.isPresent()) {
            System.out.println("Encontrado: " + buscado.get());
        } else {
            System.out.println("No encontrado");
        }

        System.out.println("\n=== Actualizar precio del ArticuloManufacturado id=100 ===");
        buscado.ifPresent(am -> {
            System.out.println("Antes: " + am.getPrecioVenta());
            am.setPrecioVenta(1300.0);
            System.out.println("Después: " + am.getPrecioVenta());
        });

        System.out.println("\n=== Eliminar ArticuloManufacturado id=101 ===");
        boolean removed = articulos.removeIf(a -> a instanceof ArticuloManufacturado && a.getId().equals(101L));
        System.out.println("Eliminado? " + removed);

        System.out.println("\n=== Artículos manufacturados actuales ===");
        articulos.stream().filter(a -> a instanceof ArticuloManufacturado).forEach(System.out::println);

        System.out.println("\n=== Todas las empresas ===");
        empresas.forEach(System.out::println);

        Long buscarEmpresaId = 1L;
        Optional<Empresa> empresaBuscada = empresas.stream().filter(e -> e.getId().equals(buscarEmpresaId)).findFirst();
        System.out.println("\n=== Buscar empresa por id=" + buscarEmpresaId + " ===");
        empresaBuscada.ifPresentOrElse(System.out::println, () -> System.out.println("No encontrada"));

        String buscarNombre = "Lomos & Co";
        System.out.println("\n=== Buscar empresa por nombre='" + buscarNombre + "' ===");
        empresas.stream().filter(e -> e.getNombre().equalsIgnoreCase(buscarNombre)).forEach(System.out::println);

        System.out.println("\n=== Actualizar cuit de empresa id=1 ===");
        empresaBuscada.ifPresent(e -> {
            System.out.println("Antes: " + e.getCuit());
            e.setCuit(20999888777L);
            System.out.println("Después: " + e.getCuit());
        });

        System.out.println("\n=== Eliminar empresa id=2 ===");
        boolean empRemoved = empresas.removeIf(e -> e.getId().equals(2L));
        System.out.println("Eliminada? " + empRemoved);

        System.out.println("\n=== Empresas actuales ===");
        empresas.forEach(System.out::println);
    }
}