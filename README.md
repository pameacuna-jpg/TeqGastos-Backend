# TeqGastos - Backend

## Hito 3 - Desarrollo de Aplicaciones Móviles

**Asignatura:** DSY1105  
**Institución:** Duoc UC - Sede San Andrés, Concepción  
**Socio formador:** TEQMED SpA  
**Versión:** 1.0 - MVP académico  

## 1. Descripción del proyecto

TeqGastos es una aplicación móvil orientada a digitalizar el proceso de rendición de gastos de los trabajadores de TEQMED SpA.

La solución permite registrar gastos en terreno, gestionar fondos por rendir y reembolsos, adjuntar comprobantes, consultar rendiciones y facilitar su revisión administrativa y financiera.

## 2. Objetivo del backend

Proporcionar servicios REST para la gestión y persistencia centralizada de gastos, utilizando Spring Boot y MySQL.

## 3. Tecnologías utilizadas

### Aplicación móvil

- Kotlin
- Jetpack Compose
- Material 3
- Arquitectura MVVM
- Room y SQLite
- Retrofit
- Gson
- Android Studio

### Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- MySQL / MariaDB
- API REST
- Postman
- Visual Studio Code

### Gestión del proyecto

- Git
- GitHub
- Trello

## 4. Arquitectura

La solución contempla las siguientes capas:

- Presentación: Kotlin y Jetpack Compose.
- Lógica: ViewModel y gestión de estados.
- Persistencia local: Room y SQLite.
- Comunicación remota: Retrofit.
- Backend: Spring Boot.
- Persistencia remota: MySQL.

## 5. Microservicio implementado

### ms-gastos

Responsable de gestionar los registros de gastos mediante operaciones CRUD.

Puerto de ejecución: 8082.

Base de datos: teqgastos_gastos.

## 6. Endpoints disponibles

| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/gastos | Listar gastos |
| GET | /api/gastos/{id} | Buscar gasto |
| POST | /api/gastos | Crear gasto |
| PUT | /api/gastos/{id} | Actualizar gasto |
| DELETE | /api/gastos/{id} | Eliminar gasto |
| GET | /api/gastos/rendicion/{rendicionId} | Consultar por rendición |
| GET | /api/gastos/categoria/{categoria} | Consultar por categoría |
| GET | /api/indicadores/{moneda}?fecha=AAAA-MM-DD | Consultar indicador económico |

## 7. Funcionalidades del backend

- Registro y consulta de gastos.
- Actualización y eliminación de registros.
- Clasificación por categoría y rendición.
- Validación de atributos obligatorios.
- Validación de montos positivos.
- Validación de fechas.
- Uso de DTO para transferencia de datos.
- Manejo centralizado de excepciones.
- Persistencia mediante JPA.
- Consumo de API externa de indicadores económicos.

## 8. Instrucciones de ejecución

### Requisitos

- JDK 21 o compatible.
- MySQL o MariaDB.
- XAMPP para ejecución local.
- Maven Wrapper.

### Configuración de base de datos

Iniciar MySQL desde XAMPP y crear la base de datos:

```sql
CREATE DATABASE IF NOT EXISTS teqgastos_gastos;
```

La configuración se encuentra en:

`ms-gastos/src/main/resources/application.properties`

La contraseña de conexión puede configurarse mediante la variable de entorno DB_PASSWORD.

### Ejecutar el microservicio

Desde PowerShell:

```powershell
cd ms-gastos
.\mvnw.cmd spring-boot:run
```

### Verificar funcionamiento

Abrir en el navegador:

http://localhost:8082/api/gastos

## 9. Pruebas funcionales

Se realizaron pruebas mediante Postman para comprobar el funcionamiento del microservicio.

| Prueba | Código HTTP | Resultado |
|---|---|---|
| Crear gasto | 201 | Exitoso |
| Listar gastos | 200 | Exitoso |
| Buscar gasto | 200 | Exitoso |
| Actualizar gasto | 200 | Exitoso |
| Eliminar gasto | 204 | Exitoso |
| Registrar monto negativo | 400 | Validación correcta |
| Consultar gasto inexistente | 404 | Validación correcta |
| Consultar indicador USD | 200 | Exitoso |

La colección de pruebas se encuentra en:

`TeqGastos.postman_collection.json`

## 10. Seguridad

- Autenticación local por roles en la aplicación.
- Almacenamiento de contraseñas mediante hash.
- Validación de datos de entrada.
- Manejo de errores del backend.
- Configuración de contraseña MySQL mediante variable de entorno.
- Uso de datos de prueba para la demostración académica.

La comunicación HTTP se utiliza exclusivamente en el entorno local de desarrollo. La implementación de HTTPS, la autenticación del backend y el cifrado de datos en reposo quedan pendientes para una futura versión.

## 11. Estado del MVP

### Implementado

- Aplicación Android.
- Interfaz con identidad corporativa TEQMED.
- Gestión de usuarios y perfiles.
- Registro de gastos y rendiciones.
- Persistencia local mediante Room.
- Panel de supervisión.
- Panel de finanzas.
- Exportación de información CSV.
- Microservicio Spring Boot.
- Base de datos MySQL.
- Pruebas funcionales Postman.
- Consumo de API externa desde el backend.
- Configuración de Retrofit.
- Generación de APK firmado en modo release.

### Limitaciones y próximos pasos

La integración mediante Retrofit se encuentra implementada en el código Android. Sin embargo, durante las pruebas se detectaron problemas de conectividad que impidieron confirmar el almacenamiento remoto de los gastos enviados desde la aplicación.

Los registros permanecen almacenados localmente mediante Room.

Queda pendiente:

- Validación integral de la comunicación Android y backend.
- Sincronización automática y prevención de duplicados.
- Transferencia remota de fotografías.
- Incorporación de microservicios adicionales.
- Verificación de pruebas unitarias y cobertura JaCoCo.
- Implementación de HTTPS.
- Integración con TeqRuta.

## 12. Repositorios y planificación

### Aplicación Android

https://github.com/pameacuna-jpg/TeqGastos

### Backend Spring Boot

https://github.com/pameacuna-jpg/TeqGastos-Backend

### Tablero Trello

https://trello.com/b/nnspLixN/teqgastos-hito-3-dsy1105

## 13. Alcance académico

TeqGastos corresponde a un producto mínimo viable desarrollado en el contexto de la asignatura DSY1105 de Duoc UC.

La solución está orientada a demostrar la digitalización del proceso de rendición de gastos y no corresponde a un sistema desplegado en producción.

---

**TeqGastos - Digitalizando la gestión de gastos en terreno.**
