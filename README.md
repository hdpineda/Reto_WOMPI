# Reto de Automatización: Pasarela de Pagos Wompi

Este proyecto contiene la automatización de pruebas de integración para la API de transacciones de **Wompi**, enfocándose en el método de pago **Nequi**. Se ha implementado utilizando un enfoque de **BDD** y el patrón de diseño **Screenplay**.

## Tecnologías Utilizadas

* **Lenguaje:** Java 11 (LTS)
* **Framework de Automatización:** Serenity BDD
* **Gestor de Dependencias:** Maven
* **Librería de Pruebas:** JUnit 4
* **Patrón de Diseño:** Screenplay
* **Estrategia de Pruebas:** BDD con Cucumber

## Arquitectura del Proyecto

El proyecto sigue la estructura del patrón **Screenplay**, que mejora la legibilidad y el mantenimiento al separar las responsabilidades de los actores, las tareas y las validaciones.



* **Models:** Objetos de datos (POJOs) utilizando **Lombok** para representar las peticiones y respuestas.
* **Tasks:** Acciones de alto nivel realizadas por el actor.
* **Questions:** Verificaciones de los estados y campos de la respuesta.
* **Utils:** Generación de firmas de integridad SHA-256 y manejo de constantes.

## Desafíos Técnicos Superados

1.  **Seguridad y Autenticación:** Implementación del flujo de doble paso: obtención de `acceptance_token` legal y uso de autenticación Bearer.
2.  **Firma de Integridad:** Desarrollo de un componente para generar el hash **SHA-256** requerido por Wompi, concatenando `referencia + monto + moneda + secreto`.
3.  **Resiliencia:** Configuración de timeouts y manejo de errores de infraestructura (422, 504) observados durante la ejecución en entornos de Sandbox.

## Escenarios de Prueba

Se automatizaron 5 escenarios clave para garantizar la robustez de la integración:

| Tag | Escenario | Resultado Esperado |
| :--- | :--- | :--- |
| `@PagoExitosoNequi` | Creación exitosa de transacción | Código 201 y estado PENDING |
| `@PagoFallidoMontoMinimo` | Validación de monto inferior a $1.500 | Código 422 - Error de monto |
| `@PagoFallidoEmailInvalido` | Formato de correo incorrecto | Código 422 - Error de formato |
| `@PagoFallidoTelefonoInvalido`| Longitud de teléfono mayor a 10 dígitos | Código 422 - Error de longitud |
| `@PagoFallidoMonedaInvalida` | Uso de moneda USD (No soportada) | Código 422 - Error de moneda |

## Ejecución de las Pruebas

Para ejecutar las pruebas y generar el reporte agregado de Serenity, utiliza el siguiente comando:

```bash
mvn clean verify

target\site\serenity\index.html