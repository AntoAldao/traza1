package org.example;

import org.example.entities.*;
import org.example.repository.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Inicializar repositorios
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        System.out.println(" -----------INICIO ----------");
        System.out.println(" - Crear un pais (Argentina)");
        Pais argentina = Pais.builder().nombre("Argentina").
                build();

        System.out.println(" - Crear una provincia relacionarla con el país (Buenos Aires).");
        Provincia buenosAires = Provincia.builder()
                .id(1L)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        System.out.println(" - Crear 1 localidad de Buenos Aires, estableciendo su relación ( Caba) ");
        Localidad caba = Localidad.builder()
                .id(1L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        System.out.println(" - Crear un domicilio para Caba");
        Domicilio domicilio1 = Domicilio.builder()
                .id(1L)
                .calle("Calle Caba 1")
                .numero(200)
                .cp(1500)
                .piso(1)
                .nroDpto(1)
                .localidad(caba)
                .build();

        System.out.println(" - Crear otra localidad de Buenos Aires, estableciendo su relación ( La Plata )");
        Localidad laPlata = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        System.out.println(" - Crear un domicilio para La Plata");
        Domicilio domicilio2 = Domicilio.builder()
                .id(2L)
                .calle("Calle La Plata 2")
                .numero(250)
                .cp(1800)
                .piso(1)
                .nroDpto(2)
                .localidad(laPlata)
                .build();


        System.out.println(" - Crear otra provincia relacionarla con el país (Córdoba).");
        Provincia cordoba = Provincia.builder()
                .id(2L)
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        System.out.println(" --\t Crear 1 localidad de Córdoba, estableciendo su relación ( Córdoba Capital ).");
        Localidad cordobaCapital = Localidad.builder()
                .id(3L)
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        System.out.println(" -Crear un domicilio para Córdoba Capital");
        Domicilio domicilio3 = Domicilio.builder()
                .id(3L)
                .calle("Calle Córdoba 3")
                .numero(410)
                .cp(2400)
                .piso(1)
                .nroDpto(1)
                .localidad(cordobaCapital)
                .build();


        System.out.println(" - Crear otra  localidad de Córdoba, estableciendo su relación ( Villa Carlos Paz )");
        Localidad villaCarlosPaz = Localidad.builder()
                .id(4L)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();


        System.out.println(" - Crear un domicilio para Villa Carlos Paz");
        Domicilio domicilio4 = Domicilio.builder()
                .id(4L)
                .calle("Calle 4")
                .numero(1400)
                .cp(3400)
                .piso(1)
                .nroDpto(1)
                .localidad(villaCarlosPaz)
                .build();

        System.out.println(" - Crear la Sucursal1 y relacionarla con el domicilio de Caba");
        Sucursal sucursal1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal 1")
                .horarioApertura(LocalTime.of(8, 30))
                .horarioCierre(LocalTime.of(19, 45))
                .esCasaMatriz(true)
                .domicilio(domicilio1)
                .build();

        System.out.println(" - Crear la Sucursal2 y relacionarla con el domicilio de La Plata");
        Sucursal sucursal2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal 2")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(19, 0))
                .esCasaMatriz(false)
                .domicilio(domicilio2)
                .build();


        System.out.println(" - Crear la Sucursal3 y relacionarla con el domicilio de Córdoba Capital.");
        Sucursal sucursal3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal 3")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(20, 0))
                .esCasaMatriz(true)
                .domicilio(domicilio3)
                .build();

        System.out.println(" -Crear  la Sucursal2 y relacionarla con el domicilio de Villa Carlos Paz");
        Sucursal sucursal4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal 4")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(false)
                .domicilio(domicilio4)
                .build();

        System.out.println(" - Crear la Empresa1 y relacionarlas con la sucursal 1 y 2");
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .razonSocial("RazonSocial emp1")
                .cuil(12345678901L)
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();
        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);

        System.out.println(" - Crear la Empresa2 y relacionarla con la sucursal 3 y 4.");
        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa 2")
                .razonSocial("RazonSocial emp2")
                .cuil(22225678901L)
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();



        // Guardardo las empresas en el repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        System.out.println("Todas las empresas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        // Buscar la empresa con id 1
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        // Buscar la empresa por un campo específico (nombre)
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // actualizar empresa 1
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Cambio nombre Empresa 1")
                .razonSocial("Cambio RazonSocial emp1 ")
                .cuil(12345678901L)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa 1 después de la actualización: " + e));

        //eliminar la empresa 1
        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        // mostrar todas las empresas después de la eliminación y verificar que la empresa 1 ya no está
        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println(" Sucursales de la empresa 2");

        // Mostrar las sucursales de una empresa deerminada
        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID " + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }


    }

}