# API REST - Sistema de Reserva de Boletos de Cine

## Descripción del Proyecto
Este proyecto es una API RESTful desarrollada con **Spring Boot** para gestionar el flujo central de un cine: la reserva y compra de boletos. El sistema permite a los usuarios seleccionar butacas específicas para una función, para que no existan reservas duplicadas (overbooking), y poder procesar el pago de dichas reservas de manera flexible. 

El proyecto fue diseñado enfocándose en los requerimientos que se nos pidió, resolviendo problemas de concurrencia a nivel de base de datos y aplicando patrones de diseño para facilitar la escalabilidad del código.

## Tecnologías Utilizadas

* **Java 17+**
* **Spring Boot 3** (Web, Data JPA, Validation)
* **MySQL** (Base de datos relacional)
* **JUnit 5 / Spring Boot Test** (Pruebas de Integración)
* **Maven** (Gestión de dependencias)

## Cómo levantar el proyecto de manera manual

Para facilitar el entendimiento y la revisión del proyecto, se incluye un script con la estructura y datos iniciales de la base de datos.

### Paso 1: Configurar la Base de Datos
1. Asegúrate de tener **MySQL** ejecutándose en tu máquina (puerto por defecto `3306`).
2. Crea una base de datos vacía llamada `cine` (o el nombre que hayas configurado).
3. Importa el archivo `cine_backup.sql` incluido en la raíz de este proyecto. Este script generará automáticamente las tablas (`Usuario`, `Funcion`, `Butaca`, `Reserva`, etc.) y poblará los datos maestros necesarios para probar la API.

### Paso 2: Configurar Credenciales
Abre el archivo `src/main/resources/application.properties` y verifica que las credenciales coincidan con tu instalación local de MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cine
spring.datasource.username=tu_usuario_aqui
spring.datasource.password=tu_contraseña_aqui
```

### Paso 3: Ejecutar el Proyecto en Eclipse

**Precaucion:** Asegúrate de que tu base de datos MySQL esté iniciada y corriendo localmente.

1. **Importar:** En Eclipse, ve a `File > Import... > Existing Maven Projects` y selecciona la carpeta raíz de este proyecto. Deja que Maven descargue las dependencias.
2. **Ejecutar:** Busca la clase principal `SistemaDeReservaDeBoletosApplication.java` (dentro de `src/main/java`), haz clic derecho sobre ella y selecciona `Run As > Java Application`.
3. **Confirmación:** Revisa la consola de Eclipse. El sistema estará listo para recibir peticiones cuando veas el mensaje indicando que Tomcat inició en el puerto `8080`.

## Inserts utilizados en la Base de Datos (`cine.sql`)

Aqui contiene los inserts que utilice para la base de datos `cine`. Para probar los escenarios de concurrencia y reserva de butacas.

## 1. Insertar Datos de Prueba (INSERTS)

Ejecuta el siguiente bloque SQL en tu gestor de base de datos (Workbench) o guárdalo como un archivo `.sql` e impórtalo en dado caso que los quieras insertar de manera manual en una base de datos que tengas ya que en el `.sql` ya esta todo creado :

```sql
USE `cine`;

-- 1. Insertar Usuarios (Para simular la concurrencia A vs B)
INSERT INTO Usuario (Nombre, Correo, Telefono) VALUES 
('Juan Pérez', 'juan@ejemplo.com', '555-0101'),
('María García', 'maria@ejemplo.com', '555-0202');

-- 2. Insertar Películas
INSERT INTO Pelicula (Titulo, DuracionMinutos, Sinopsis) VALUES 
('Inception', 148, 'Un ladrón roba secretos corporativos a través del uso de la tecnología de compartir sueños.'),
('The Matrix', 136, 'Un hacker descubre la verdadera naturaleza de su realidad y su papel en la guerra contra sus controladores.');

-- 3. Insertar Salas
INSERT INTO Sala (Nombre, CapacidadTotal) VALUES 
('Sala 1 (Estándar)', 50),
('Sala VIP', 20);

-- 4. Insertar Butacas 
-- (Solo insertaremos unas cuantas para la Sala 1 y 2 para hacer la prueba rápida)
INSERT INTO Butaca (idSala, Fila, Numero) VALUES 
(1, 'F', 4), -- idButaca: 1
(1, 'F', 5), -- idButaca: 2 (Asiento objetivo para prueba de concurrencia)
(1, 'F', 6), -- idButaca: 3
(1, 'G', 1), -- idButaca: 4
(2, 'A', 1), -- idButaca: 5 (Sala VIP)
(2, 'A', 2); -- idButaca: 6 (Sala VIP)

-- 5. Insertar Funciones
-- Asociamos las Películas a las Salas con sus horarios
INSERT INTO Funcion (idPelicula, idSala, HoraInicio, HoraFin) VALUES 
(1, 1, '2026-03-15 18:00:00', '2026-03-15 20:28:00'), -- idFuncion: 1
(1, 2, '2026-03-15 21:00:00', '2026-03-15 23:28:00'), -- idFuncion: 2
(2, 1, '2026-03-16 19:30:00', '2026-03-16 21:46:00'); -- idFuncion: 3

-- Verificar los usuarios disponibles para hacer reservas
SELECT * FROM Usuario;

-- Verificar las butacas disponibles y a qué sala pertenecen
SELECT * FROM Butaca;

-- Ver el estado actual de las reservas (PENDIENTE o CONFIRMADA)
SELECT * FROM Reserva;

-- Ver el cruce de butacas ocupadas por función (Donde se aplica el índice único)
SELECT * FROM Reserva_Butaca;

-- Ver los cobros procesados
SELECT * FROM Pago;
```
---


## Decisiones de Arquitectura y Diseño Técnico

### 1. Manejo de Concurrencia (Prevención de Doble Reserva)
Para evitar que los dos usuarios puedan reservar la misma butaca en la misma función al mismo tiempo (Condición de Carrera), se delegó la responsabilidad a la capa de datos. Se implementó un **Índice Único Compuesto** (`idx_unica_butaca_funcion`) en la tabla `Reserva_Butaca`. 
* **Ventaja:** Si dos peticiones simultáneas intentan guardar el mismo asiento, la base de datos lanza un `DataIntegrityViolationException`, bloqueando la transacción de forma segura y sin necesidad de bloqueos a nivel de aplicación (Pessimistic Locking).

### 2. Patrón de Diseño: Strategy (Métodos de Pago)
La lógica de procesamiento de pagos se diseñó utilizando el **Patrón Strategy**. 
* **Ventaja:** El sistema cumple con el Principio Abierto/Cerrado (Open/Closed Principle de SOLID). Se pueden agregar nuevos métodos de pago (PayPal, Criptomonedas) en el futuro simplemente creando una nueva clase que implemente la interfaz `PagoStrategy`, sin modificar el código core del `ReservaService`.

### 3. Integridad Transaccional (ACID)
Se utilizó la anotación `@Transactional` en los servicios core para garantizar que operaciones complejas se ejecuten como una unidad atómica, realizando *Rollbacks* automáticos ante cualquier fallo para mantener la base de datos limpia.

## Desafíos Técnicos y Soluciones (Troubleshooting)

Durante el desarrollo del proyecto, se me presentaron y resolvi varios retos de arquitectura y de la propia configuración:

* **Reto:** *Fallo en la inyección de dependencias del Patrón Strategy (El sistema no reconocía el método "CREDIT_CARD").*
  * **Causa:** Spring Boot inyecta mapas (`Map<String, Strategy>`) usando el nombre del Bean por defecto (`pagoTarjetadeCredito`), lo que causaba un desacople con el String enviado por el cliente.
  * **Solución:** Se refactorizó la inyección a una lista (`List<PagoStrategy>`) y se utilizó Java Streams (`.stream().filter(...)`) para buscar dinámicamente la estrategia evaluando el método `getTipoMetodo()` de cada implementación, haciendo el sistema verdaderamente dinámico.

* **Reto:** *Falsos negativos en las Pruebas de Integración (Error: "La reserva no está pendiente de pago").*
* **Causa:** Las pruebas de la lógica de pagos intentaban procesar cobros sobre IDs estáticos (ej. Reserva ID 1) que ya habían sido pagados previamente en la base de datos real, violando el principio de aislamiento de las pruebas.
* **Solución:** Se modificó el ciclo de vida del test para que funcione de manera autónoma: el test ahora crea una reserva temporal fresca mediante código justo antes de intentar pagarla, garantizando que el estado inicial siempre sea el correcto y aplicando `@Transactional` para limpiar la BD al terminar.

* **Reto:** Conflictos de versiones en librerías de Testing (Dependency Hell con JUnit/Mockito).
* **Causa:** El uso de dependencias manuales y de versiones no estándar (`spring-boot-starter-validation-test`) causó un error `NoSuchMethodError` al chocar con las versiones internas que maneja Spring Boot 3.
* **Solución:** Se realizó una limpieza profunda del `pom.xml`, delegando toda la gestión de versiones al Bill of Materials (BOM) de Spring mediante el uso exclusivo de `spring-boot-starter-test`, logrando compilaciones limpias.

## Endpoints Principales

### 1. Consultar Catálogo de Películas
**Propósito:** Verificar la lectura inicial de la base de datos.

- **Método:** `GET`
- **URL:** `http://localhost:8080/pelicula`
- **Respuesta esperada (200 OK):**
  ```json
  [
    { "id": 1, "titulo": "Inception" },
    { "id": 2, "titulo": "The Matrix" }
  ]


### Prueba 2: Consultar Horarios (GET)
**Objetivo:** Verificar la disponibilidad de funciones para una película específica.

* **Método:** `GET`
* **URL:** `http://localhost:8080/showtimes/1`
* **Respuesta esperada (200 OK):** Una lista de funciones vinculadas. 
    > **Dato Clave:** Toma nota del `idFuncion` (debería ser **1**) para las siguientes pruebas.

### El Test de Concurrencia (Usuario B)
**Objetivo:** Verificar que el sistema impide que dos usuarios reserven el mismo asiento simultáneamente.

* **Método:** `POST`
* **URL:** `http://localhost:8080/reserva/reserve`
* **Body (JSON):**
    ```json
    {
      "idUsuario": 2,
      "idFuncion": 1,
      "idButacas": [2]
    }
    ```
* **Respuesta esperada (409 Conflict):**
    ```json
    {
        "message": "Uno o más asientos ya han sido seleccionados por otro usuario.",
        "error": "Conflicto de Reserva"
    }
    ```

---

### Crear una Reserva Temporal
Bloquea los asientos solicitados y crea una reserva en estado `PENDIENTE`.
* **URL:** `/reserva/reserve`
* **Método:** `POST`
* **Body (JSON):**
    ```json
    {
      "idUsuario": 1,
      "idFuncion": 1,
      "idButacas": [2, 3]
    }
    ```

### Consultar una Reserva
Obtiene los detalles de una reserva específica, permitiendo verificar su estado actual (por ejemplo, si está `PENDIENTE` o ya fue `CONFIRMADA`).
* **URL:** `/reserva/{idReserva}`
* **Método:** `GET`
* **Respuesta Exitosa (200 OK):**
    ```json
    {
      "idReserva": 1,
      "estado": "CONFIRMADA",
      "mensaje": "Detalles de la reserva recuperados con éxito."
    }
    ```

### Procesar Pago
Procesa el cobro de una reserva pendiente y cambia su estado a `CONFIRMADA`.
* **URL:** `/reserva/pago`
* **Método:** `POST`
* **Body (JSON):**
    ```json
    {
      "idReserva": 1,
      "montoTotal": 150.00,
      "metodoPago": "CREDIT_CARD"
    }
    ```

