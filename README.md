# Finance App - Backend

API REST desarrollada con Spring Boot para gestionar cuentas bancarias y transacciones financieras.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Tecnologías](#tecnologías)
- [Modelo de Datos](#modelo-de-datos)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Ejecución](#instalación-y-ejecución)
- [Endpoints API](#endpoints-api)
- [Reglas de Negocio](#reglas-de-negocio)
- [Decisiones Técnicas](#decisiones-técnicas)
- [Estructura del Proyecto](#estructura-del-proyecto)

## ✨ Características

- ✅ Consulta de cuentas bancarias por ID
- ✅ Registro de transacciones (depósitos y retiros)
- ✅ Validación de saldo insuficiente
- ✅ Validación de montos positivos
- ✅ Actualización automática de saldos
- ✅ Respuestas API estandarizadas
- ✅ Manejo global de excepciones
- ✅ Base de datos H2 en memoria

## 🛠 Tecnologías

- **Java 17**
- **Spring Boot 3.5.9**
- **Spring Data JPA**
- **H2 Database** (en memoria)
- **Lombok**
- **Maven**
- **Jakarta Validation**

## 📊 Modelo de Datos

![Modelo de Datos](./database_model_diagram.webp)

### Entidades

#### Account (Cuenta)

- `id`: Identificador único (auto-generado)
- `accountNumber`: Número de cuenta único
- `balance`: Saldo actual de la cuenta
- `createdAt`: Fecha de creación

#### Transaction (Transacción)

- `id`: Identificador único (auto-generado)
- `type`: Tipo de transacción (DEPOSIT o WITHDRAWAL)
- `amount`: Monto de la transacción
- `createdAt`: Fecha de la transacción
- `account`: Relación con Account (Many-to-One)

### Relaciones

- Una cuenta (`Account`) puede tener muchas transacciones (`Transaction`) - Relación **1:N**

## 📦 Requisitos Previos

- Java 17 o superior
- Maven 3.6+

## 🚀 Instalación y Ejecución

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd FinanceAppBack
```

### 2. Compilar el proyecto

```bash
mvnw clean install
```

### 3. Ejecutar la aplicación

```bash
mvnw spring-boot:run
```

La aplicación se ejecutará en `http://localhost:8080`

### 4. Acceder a la consola H2

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:financedb`
- Usuario: `sa`
- Contraseña: _(vacío)_

## 🏗 Decisiones Técnicas

### 1. Arquitectura en Capas

Se implementó una arquitectura en capas clara y separada:

- **Controller**: Manejo de peticiones HTTP y respuestas
- **Service**: Lógica de negocio y validaciones
- **Repository (DAO)**: Acceso a datos con Spring Data JPA
- **Entity**: Modelos de dominio
- **DTO**: Objetos de transferencia de datos
- **Mapper**: Conversión entre entidades y DTOs

**Justificación**: Separación de responsabilidades, facilita testing y mantenimiento.

### 2. Inyección de Dependencias por Constructor

Se utilizó inyección por constructor con campos `private final` en lugar de `@Autowired`:

```java
private final AccountRepository accountRepository;

public AccountServiceImpl(AccountRepository accountRepository) {
    this.accountRepository = accountRepository;
}
```

**Justificación**:

- Inmutabilidad de dependencias
- Facilita testing con mocks
- Previene NullPointerException
- Mejor práctica recomendada por Spring

### 3. Patrón Mapper

Se creó una clase `EntityMapper` centralizada para conversiones:

```java
@Component
public class EntityMapper {
    public AccountDTO toAccountDTO(Account account) { ... }
    public TransactionDTO toTransactionDTO(Transaction transaction) { ... }
}
```

**Justificación**:

- Código DRY (Don't Repeat Yourself)
- Fácil mantenimiento
- Reutilizable en múltiples servicios

### 4. ApiResponse Genérica

Se implementó una clase `ApiResponse<T>` para estandarizar respuestas:

```java
@Builder
public class ApiResponse<T> {
    private Boolean error;
    private Integer code;
    private String title;
    private String message;
    private T data;
    private LocalDateTime date;
    private String type;
}
```

**Justificación**:

- Respuestas consistentes en toda la API
- Facilita integración con frontend
- Mejor experiencia de desarrollo
- Incluye metadata útil (timestamp, códigos de error)

### 5. Manejo Global de Excepciones

Se utilizó `@ControllerAdvice` para centralizar el manejo de errores:

```java
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(...) { ... }
}
```

**Justificación**:

- Evita código duplicado en controladores
- Respuestas de error consistentes
- Fácil agregar nuevos tipos de errores

### 6. H2 en Memoria

Se eligió H2 en modo memoria para desarrollo:

**Ventajas**:

- Configuración cero
- Rápido para pruebas
- No requiere instalación externa
- Consola web integrada

**Consideración**: Para producción se recomienda PostgreSQL o MySQL.

### 7. Validación con Jakarta Validation

Se utilizaron anotaciones de validación en DTOs:

```java
@NotNull(message = "El ID de la cuenta es requerido")
@DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
```

**Justificación**:

- Validación declarativa
- Mensajes personalizados
- Integración automática con Spring

### 8. Transacciones con @Transactional

Se aplicó `@Transactional` en operaciones críticas:

```java
@Transactional
public TransactionDTO registerTransaction(TransactionRequest request) { ... }
```

**Justificación**:

- Garantiza consistencia de datos
- Rollback automático en caso de error
- Integridad referencial

## 📝 Datos de Prueba

Al iniciar la aplicación, se crean automáticamente 2 cuentas:

- **MC-01**: Saldo inicial $1000.00 (ID: 1)
- **JC-02**: Saldo inicial $500.00 (ID: 2)
