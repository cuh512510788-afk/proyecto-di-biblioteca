package mx.com.cuh.biblioteca;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import mx.com.cuh.biblioteca.aplicacion.ServicioPrestamoLibros;
import mx.com.cuh.biblioteca.infraestructura.RepositorioPrestamosArchivo;
import mx.com.cuh.biblioteca.infraestructura.RepositorioPrestamosMemoria;
import mx.com.cuh.biblioteca.puertos.RepositorioPrestamos;

/**
 * Punto de composición (Composition Root).
 * Instancia las implementaciones concretas y las inyecta desde fuera hacia el consumidor.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("===================================================================");
        System.out.println(" DEMOSTRACIÓN DE DEPENDENCY INJECTION: PRÉSTAMOS DE BIBLIOTECA");
        System.out.println("===================================================================\n");

        // 1. Primera ejecución: inyectando almacenamiento en Memoria RAM
        System.out.println("[Escenario 1] Inyectando RepositorioPrestamosMemoria...");
        RepositorioPrestamos repositorioMemoria = new RepositorioPrestamosMemoria();
        ServicioPrestamoLibros servicioConMemoria = new ServicioPrestamoLibros(repositorioMemoria);

        servicioConMemoria.registrarPrestamo("978-0307474728", "Cien años de soledad", "María López");
        servicioConMemoria.registrarPrestamo("978-0132350884", "Código Limpio (Clean Code)", "Diego Hernández");
        servicioConMemoria.listarPrestamosRegistrados();

        System.out.println("\n-------------------------------------------------------------------\n");

        // 2. Segunda ejecución: sustituyendo la dependencia por almacenamiento en Archivo
        // El código de ServicioPrestamoLibros no sufre ninguna modificación.
        String archivoSalida = "prestamos_biblioteca.txt";
        Files.deleteIfExists(Paths.get(archivoSalida)); // Limpieza previa para demostración reproducible

        System.out.println("[Escenario 2] Sustituyendo implementación por RepositorioPrestamosArchivo...");
        RepositorioPrestamos repositorioArchivo = new RepositorioPrestamosArchivo(archivoSalida);
        ServicioPrestamoLibros servicioConArchivo = new ServicioPrestamoLibros(repositorioArchivo);

        servicioConArchivo.registrarPrestamo("978-0156012195", "El principito", "Carlos Mendoza");
        servicioConArchivo.registrarPrestamo("978-0134494166", "Arquitectura Limpia", "Sofía Ramírez");
        servicioConArchivo.listarPrestamosRegistrados();
    }
}
