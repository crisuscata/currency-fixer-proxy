## currency-fixer-proxy

Servicio **reactivo** (Spring WebFlux) que actúa como **proxy** del API de tipos de cambio de Fixer (API Layer).  
Expone un endpoint HTTP que recibe `base` y `symbols` y devuelve el **mismo JSON completo** del servicio externo.

### Tecnologías

- **Java 17**
- **Spring Boot 4.x**
- **Spring WebFlux**
- Maven

### Requisitos previos

- JDK 17 instalado
- Maven instalado (`mvn -v`)
- Una API Key válida de **API Layer / Fixer**

### Configuración

1. Abre `src/main/resources/application.properties` (créalo si no existe).
2. Añade tu API Key:

```properties
fixer.api.key=TU_API_KEY_DE_APILAYER
```

3. Asegúrate de que la aplicación se levanta en el puerto por defecto `8080` (o ajusta según tu entorno).

### Compilar y ejecutar

Desde la raíz del proyecto:

```bash
mvn clean package
mvn spring-boot:run
```

o ejecuta la clase `PrjBcpTest2Application` desde tu IDE.

### Endpoints expuestos

#### 1. Proxy de Fixer (reactivo)

- **Path**: `GET /fixer/latest`
- **Parámetros query**:
  - `base` (obligatorio): moneda base. Ejemplo: `USD`
  - `symbols` (obligatorio): puede enviarse como:
    - `symbols=EUR,PEN`
    - o repetido: `symbols=EUR&symbols=PEN`

Ejemplos de llamada:

```text
http://localhost:8080/fixer/latest?base=USD&symbols=EUR,PEN
```

o

```text
http://localhost:8080/fixer/latest?base=USD&symbols=EUR&symbols=PEN
```

#### Respuesta esperada

La respuesta es un JSON con el mismo formato que devuelve `https://api.apilayer.com/fixer/latest`, por ejemplo:

```json
{
  "success": true,
  "timestamp": 1764773167,
  "base": "USD",
  "date": "2025-12-03",
  "rates": {
    "EUR": 0.85755,
    "PEN": 3.367724
  }
}
```

### Cómo funciona internamente

- El controlador `CurrencyConversionController` expone `GET /fixer/latest`.
- El servicio `CurrencyConversionService` usa `WebClient` (WebFlux) para hacer la llamada **asíncrona y no bloqueante** a:

```text
https://api.apilayer.com/fixer/latest?base={base}&symbols={symbols}
```

- Se envía la API Key en el header:

```http
apiKey: {valor de fixer.api.key}
```

- La respuesta se mapea a la clase `CurrencyApiResponse`, donde:
  - `success`: `boolean`
  - `timestamp`: `long`
  - `base`: `String`
  - `date`: `String`
  - `rates`: `Map<String, Double>` (por ejemplo, `EUR`, `PEN`, etc.)

### Probar con Postman

1. Levanta la aplicación (`mvn spring-boot:run` o desde el IDE).
2. En Postman:
   - Método: `GET`
   - URL: `http://localhost:8080/fixer/latest?base=USD&symbols=EUR,PEN`
   - (Opcional) Header `Accept: application/json`
3. Pulsa **Send** y verifica que recibes el JSON completo con `success`, `timestamp`, `base`, `date` y `rates`.

### Notas sobre el modelo reactivo

- El uso de **Spring WebFlux / WebClient** permite:
  - Mejor uso de hilos y recursos (no bloquea mientras espera al API externo).
  - Mayor capacidad de concurrencia con el mismo hardware.
  - Un modelo natural para integrar múltiples llamadas a servicios externos.


