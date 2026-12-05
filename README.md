# Sistema de Gestión de Biblioteca — Caso de Uso con Dependency Injection

## 1. Problema y Caso de Uso
En un sistema de biblioteca, el caso de uso **Registrar Préstamo de Libro** valida los datos del ejemplar y del lector, genera un código único de préstamo, calcula la fecha estimada de devolución (7 días) y almacena el registro.

Si el servicio de aplicación (`ServicioPrestamoLibros`) instancia directamente su clase de almacenamiento mediante `new RepositorioPrestamosArchivo()`, queda fuertemente acoplado a esa tecnología. Cambiar el medio de persistencia (por ejemplo, de memoria RAM para pruebas a un archivo local o una base de datos) obligaría a editar y recompilar la lógica de negocio.

## 2. Patrón Aplicado: Dependency Injection (Inyección de Dependencias)
Se implementó **Inyección de Dependencias por Constructor**:
* **Abstracción (`RepositorioPrestamos`):** Interfaz que define el contrato de persistencia (`guardar`, `obtenerTodos`, `obtenerTipoAlmacenamiento`).
* **Consumidor (`ServicioPrestamoLibros`):** Recibe una instancia de `RepositorioPrestamos` en su constructor. No utiliza `new` para crear implementaciones concretas ni consulta localizadores estáticos.
* **Implementaciones intercambiables:**
  1. `RepositorioPrestamosMemoria`: Almacena los préstamos en una lista `ArrayList` en memoria RAM.
  2. `RepositorioPrestamosArchivo`: Persiste los préstamos en un archivo de texto plano (`prestamos_biblioteca.txt`).
* **Composition Root (`Main`):** Ensambla los objetos fuera del consumidor e inyecta cada implementación concreta según el escenario.

### ¿Cómo reduce el acoplamiento y facilita sustituir dependencias?
1. **Dependencia hacia abstracciones:** `ServicioPrestamoLibros` solo conoce la interfaz `RepositorioPrestamos`, ignorando si los datos van a RAM, disco o base de datos.
2. **Sustitución sin modificar el consumidor:** Para cambiar de memoria RAM a archivo local basta con pasar una implementación distinta al constructor desde `Main`, manteniendo intacto el código de negocio.
3. **Facilidad de pruebas:** Permite inyectar implementaciones ligeras en memoria o dobles de prueba (*mocks*) para verificar reglas de préstamo sin depender de archivos ni servidores externos.

## 3. Estructura de Carpetas
```text
proyecto-di-biblioteca/
├── README.md
├── .gitignore
├── src/
│   └── mx/com/cuh/biblioteca/
│       ├── Main.java
│       ├── dominio/
│       │   └── Prestamo.java
│       ├── puertos/
│       │   └── RepositorioPrestamos.java
│       ├── aplicacion/
│       │   └── ServicioPrestamoLibros.java
│       └── infraestructura/
│           ├── RepositorioPrestamosMemoria.java
│           └── RepositorioPrestamosArchivo.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.pdf
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## 4. Requisitos
* **Java Development Kit (JDK):** Versión 17 o superior.
* Terminal o consola de comandos (Windows PowerShell, CMD, Linux o macOS).

## 5. Instrucciones para Compilar y Ejecutar
Desde la carpeta raíz del repositorio (`proyecto-di-biblioteca/`):

1. **Compilar el proyecto:**
   ```bash
   javac -encoding UTF-8 -d out src/mx/com/cuh/biblioteca/dominio/*.java src/mx/com/cuh/biblioteca/puertos/*.java src/mx/com/cuh/biblioteca/aplicacion/*.java src/mx/com/cuh/biblioteca/infraestructura/*.java src/mx/com/cuh/biblioteca/Main.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java -cp out mx.com.cuh.biblioteca.Main
   ```
