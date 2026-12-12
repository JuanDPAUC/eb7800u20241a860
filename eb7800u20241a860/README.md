# Netafim - AgroFlow Platform

## Descripción

AgroFlow es una API REST para consultar estaciones de abastecimiento de agua y registrar órdenes de suministro para riego. El caso busca ayudar a productores agrícolas del Perú a reservar agua según sus necesidades, optimizando su disponibilidad y promoviendo una agricultura sostenible.

El proyecto está en desarrollo progresivo. Este README describe el alcance y las reglas del caso; no implica que todos los endpoints y reglas ya estén implementados.

## Irrigation Bounded Context

El contexto `irrigation` gestiona dos aggregates independientes:

- **WaterStation**: estación, ubicación, volumen disponible para nuevas reservas y el identificador de la orden que ocupa su único punto de despacho.
- **SupplyOrder**: solicitud asociada a una estación y a un productor, con volumen solicitado, estado y fecha de solicitud.

`WaterVolume` contiene un monto decimal no negativo y una unidad (`M3` o `L`). Los montos deben poder representarse exactamente con hasta dos decimales y dentro del rango `DECIMAL(15,2)`. No se convierten unidades entre sí.

El estado de estación se calcula, no se persiste:

- `AVAILABLE`: tiene volumen disponible mayor que cero y no tiene una orden activa.
- `UNAVAILABLE`: en cualquier otro caso.

El registro de una orden reserva volumen y ocupa el punto de despacho, pero no inicia el suministro físico. Las órdenes válidas comienzan en estado `PENDING`; las rechazadas no se guardan.

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/v1/supply-orders` | Registra una orden de suministro. Retorna `201 Created` solo después de confirmar la transacción. |
| `GET` | `/api/v1/water-stations` | Consulta todas las estaciones, incluyendo `activeOrderId` y el `stationStatus` calculado. |

La respuesta de estaciones no expone auditoría ni versión de persistencia. La respuesta de una orden tampoco expone atributos de auditoría.

### Reglas al registrar una orden

- La estación debe existir y estar disponible.
- `farmCode` debe tener tres letras mayúsculas seguidas de tres dígitos (por ejemplo, `AGR456`).
- El volumen solicitado debe ser mayor que cero, usar la misma unidad que la estación y no exceder su volumen disponible.
- `requestedAt` debe usar el formato `yyyy-MM-dd HH:mm:ss` y no ser posterior a la hora actual en la zona `America/Lima`.
- La orden y el descuento de volumen deben confirmarse en una única transacción. Si una estación recibe solicitudes válidas concurrentes, solo una puede reservarla; las demás reciben `409 Conflict` sin persistir una orden ni descontar volumen.
- Al crear una orden se publica `SupplyOrderCreatedEvent`. El handler síncrono revalida la estación, descuenta el volumen y asigna `activeOrderId`; el control de concurrencia usa optimistic locking en persistencia.
- Repetir un POST que ya se procesó no es idempotente: si la estación ya no está disponible, la solicitud retorna `409 Conflict`.

Las transiciones de estado de órdenes, la restitución de volumen y la liberación del punto de despacho están fuera del alcance.

## Estaciones iniciales

Al iniciar la aplicación, el seeding debe insertar estas estaciones solo si la tabla está vacía. Los identificadores son referenciales: los valores reales son autogenerados y se consultan mediante `GET /api/v1/water-stations`.

| ID referencial | Código | Ubicación | Volumen disponible | Unidad |
|---:|---|---|---:|---|
| 1 | `AF-310001` | `ICA01` | 75 | `M3` |
| 2 | `AF-310002` | `ICA02` | 95000 | `L` |
| 3 | `AF-310003` | `ICA03` | 0 | `M3` |
| 4 | `AF-310004` | `ICA04` | 42.75 | `M3` |

## Tecnologías y ejecución

El proyecto usa Java 21, Spring Boot 4.2, Maven, Spring Data JPA y MySQL. Configura la conexión a MySQL en `src/main/resources/application.properties`.

```bash
./mvnw clean test
./mvnw spring-boot:run
```

La documentación OpenAPI/Swagger UI está disponible en `/swagger-ui.html` cuando la aplicación está en ejecución. Los mensajes de validación y error deben admitir internacionalización.
