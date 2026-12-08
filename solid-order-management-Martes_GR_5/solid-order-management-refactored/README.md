# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: Martes_GR_5
- Integrantes:
  - Jonathan Tipan
  - Ronny Quispe
  - Wilson Egas

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | `OrderService` acumulaba múltiples responsabilidades: cálculo de cobro, persistencia, formateo de facturas e impresión en consola y envío de notificaciones. | Se extrajo `InvoiceGenerator` para construir el texto de la factura y `OrderNotifier` para gestionar la notificación de confirmación, dejando a `OrderService` únicamente como coordinador del flujo. | Alta cohesión y aislamiento de cambios: modificar el formato de factura o el flujo de notificación ya no obliga a tocar la lógica central de procesamiento de pedidos. |
| OCP       | `DiscountCalculator` usaba condicionales `if/else` rígidos sobre cadenas (`"REGULAR"`, `"PREMIUM"`), obligando a editar la clase cada vez que surgía un nuevo tipo de cliente. | Se introdujo la interfaz `DiscountPolicy` y las implementaciones `RegularDiscountPolicy` (5 %), `PremiumDiscountPolicy` (10 %) y `VipDiscountPolicy` (20 %). `DiscountCalculator` evalúa una lista inyectada de políticas. | Extensibilidad sin modificación: se incorporó el descuento VIP del 20 % y cualquier política futura se agrega creando una nueva clase sin alterar el motor de cálculo. |
| LSP       | `DeferredPayment` rompía el contrato declarado en `Payment` ("cobrar el monto completo ahora") y obligaba a `OrderService` a usar `instanceof DeferredPayment` como caso especial. | Se redefinió el contrato de `Payment` para representar el monto cobrado inmediatamente según la modalidad de pago (`CreditCardPayment` cobra el 100 % y `DeferredPayment` retorna `0`), eliminando el `instanceof` en `OrderService`. | Sustitución polimórfica limpia: cualquier implementación de `Payment` es intercambiable de forma transparente sin ramas condicionales por tipo concreto. |
| ISP       | La interfaz monolítica `NotificationService` forzaba a `EmailNotification` a implementar `sendSMS` y `sendPush` lanzando `UnsupportedOperationException`. | Se segregó la interfaz en contratos específicos por canal: `EmailNotifier`, `SmsNotifier` y `PushNotifier`, haciendo que `EmailNotification` implemente únicamente `EmailNotifier`. | Interfaces cohesivas y seguras: las clases solo dependen de los métodos que realmente soportan y utilizan, eliminando excepciones por métodos no soportados. |
| DIP       | `OrderService` instanciaba directamente `MemoryOrderRepository`, `DiscountCalculator` y `EmailNotification` con `new`, acoplándose a detalles concretos. | Se definió la abstracción `OrderRepository` (implementada por `MemoryOrderRepository` e `InMemoryAuditOrderRepository`) y se aplicó inyección de dependencias por constructor en `OrderService` (manteniendo un constructor por defecto compatible). | Bajo acoplamiento y facilidad de prueba: el mecanismo de almacenamiento y los colaboradores pueden sustituirse desde el exterior sin modificar `OrderService`. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

## 5. Conclusión grupal

La mejora más significativa fue desacoplar `OrderService` mediante la combinación de SRP, OCP y DIP, extrayendo políticas de descuento, generación de facturas, notificaciones y almacenamiento detrás de abstracciones inyectadas por constructor. Antes, cualquier cambio en reglas de negocio o infraestructura obligaba a modificar una única clase central con lógica condicional rígida. Con la nueva arquitectura, cada componente tiene una responsabilidad única y bien definida, permitiendo incorporar el descuento VIP del 20 % y sustituir el repositorio en memoria por uno alternativo con auditoría sin alterar el flujo principal ni romper las pruebas de regresión.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
