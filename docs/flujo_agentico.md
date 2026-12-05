# Documentación del Flujo de Trabajo Asistido (Agéntico)

## 1. Objetivo
Diseñar, implementar, documentar y validar el caso de uso **Registrar Préstamo de Libro** en un sistema de biblioteca aplicando el patrón **Dependency Injection** en Java, con bajo acoplamiento, nombres y mensajes en español, diagramas UML en formato SVG y documentación técnica.

## 2. Entradas
* **Especificación funcional:** Caso de uso de registro y consulta de préstamos de libros (código de préstamo, ISBN, título del libro, nombre del lector, fecha de préstamo y fecha de devolución).
* **Criterios de aceptación:**
  * Inyección de dependencias por constructor mediante interfaz (`RepositorioPrestamos`).
  * Consumidor (`ServicioPrestamoLibros`) libre de instanciación o localización de clases concretas.
  * Composición externa en `Main` demostrando el mismo caso de uso con dos implementaciones intercambiables.
* **Entregables requeridos:** Código Java ejecutable, `README.md`, `docs/flujo_agentico.md`, diagramas UML en `.svg` dentro de `docs/uml/` e infografía del patrón.

## 3. Pasos del Flujo de Trabajo
1. **Modelado de arquitectura:** Separación en capas de dominio (`Prestamo`), puerto (`RepositorioPrestamos`), aplicación (`ServicioPrestamoLibros`), infraestructura (`RepositorioPrestamosMemoria`, `RepositorioPrestamosArchivo`) y ensamblador (`Main`).
2. **Implementación en Java:** Escritura de las clases e interfaces en español, asegurando que el consumidor dependa exclusivamente de la interfaz.
3. **Elaboración de diagramas UML en SVG:** Creación de `diagrama_clases.svg` y `diagrama_secuencia.svg` reflejando los roles del patrón y la ejecución de los dos escenarios.
4. **Redacción de documentación:** Creación de `README.md`, `docs/flujo_agentico.md` y estructuración de la infografía.
5. **Compilación y pruebas de ejecución:** Verificación con `javac` y `java` comprobando la persistencia en memoria y en el archivo `prestamos_biblioteca.txt`.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA / Agente de Codificación (LLM):** Apoyo en la estructuración de paquetes, codificación de clases Java, generación de gráficos vectoriales SVG y redacción técnica.
* **Compilador y Entorno Java (JDK):** `javac` y `java` para compilar y ejecutar los dos escenarios de inyección.
* **Git:** Control de versiones y organización del repositorio.
* **Navegador Web:** Inspección visual de los archivos `.svg` en `docs/uml/`.

## 5. Archivos Generados
* `src/mx/com/cuh/biblioteca/dominio/Prestamo.java`
* `src/mx/com/cuh/biblioteca/puertos/RepositorioPrestamos.java`
* `src/mx/com/cuh/biblioteca/aplicacion/ServicioPrestamoLibros.java`
* `src/mx/com/cuh/biblioteca/infraestructura/RepositorioPrestamosMemoria.java`
* `src/mx/com/cuh/biblioteca/infraestructura/RepositorioPrestamosArchivo.java`
* `src/mx/com/cuh/biblioteca/Main.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana del Flujo Asistido
* **Revisión de desacoplamiento:** Se verificó que `ServicioPrestamoLibros.java` no importe ni instancie ninguna clase del paquete `infraestructura`.
* **Validación de reglas de negocio:** Se revisó que el constructor rechace repositorios nulos y que los campos obligatorios (ISBN, título y lector) estén validados.
* **Verificación de ejecución:** Se ejecutó `Main` confirmando el registro en RAM y la escritura/lectura posterior en `prestamos_biblioteca.txt`.
* **Inspección visual de UML:** Se abrieron ambos archivos `.svg` para confirmar legibilidad, alineación de flechas y ausencia de textos cortados.
