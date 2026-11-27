# ProBlock Business

**Plataforma de gestión de criptomonedas basada en tecnología Blockchain**

ProBlock Business es un prototipo de aplicación diseñado para la gestión y administración de operaciones relacionadas con criptomonedas. Su objetivo es desarrollar una plataforma que permita gestionar billeteras digitales, registrar transacciones y mantener un historial de operaciones mediante una blockchain propia implementada en Java.

El proyecto busca explorar los fundamentos de la tecnología blockchain y aplicarlos a un sistema de gestión financiera, utilizando principios de desarrollo de software, programación orientada a objetos y arquitectura basada en servicios.

> **Estado del proyecto:** En desarrollo. Actualmente se está construyendo el núcleo de la blockchain y sus componentes principales.

## Objetivos del proyecto

- Implementar una blockchain propia utilizando Java.s
- Gestionar billeteras digitales de usuarios.
- Registrar y validar transacciones entre billeteras.
- Garantizar la integridad de los bloques mediante funciones hash SHA-256.
- Mantener un historial encadenado de transacciones.
- Desarrollar una API REST para administrar las operaciones de la plataforma.
- Construir posteriormente una interfaz web para visualizar las operaciones financieras.

## Tecnologías utilizadas

| Tecnología | Propósito |
|---|---|
| Java 21 | Lenguaje principal |
| Spring Boot 4 | Framework backend |
| Maven | Gestión de dependencias y construcción |
| JUnit 5 | Pruebas unitarias |
| SHA-256 | Generación de hashes |
| PostgreSQL | Persistencia de información (etapa futura) |
| Hibernate / JPA | Mapeo objeto-relacional (etapa futura) |
| Spring Security | Seguridad y autenticación (etapa futura) |
| Angular | Interfaz web (etapa futura) |

## Arquitectura del proyecto

El proyecto se organiza inicialmente mediante componentes independientes que representan las responsabilidades principales del sistema.

```text
ProBlock-business
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.example.ProBlock.business
│   │   │       │
│   │   │       ├── blockchain
│   │   │       │   ├── Block.java
│   │   │       │   ├── Transaction.java
│   │   │       │   └── Blockchain.java
│   │   │       │
│   │   │       ├── wallet
│   │   │       │   └── Wallet.java
│   │   │       │
│   │   │       └── ProBlockBusinessApplication.java
│   │   │
│   │   └── resources
│   │       └── application.yml
│   │
│   └── test
│       └── java
│           └── ProBlockBusinessApplicationTests.java
│
└── pom.xml
```

*La estructura representa la organización lógica prevista; los paquetes deben ajustarse a la estructura real del proyecto.*

## Componentes principales

### 1. Blockchain

Administra la cadena de bloques y permite:

- Crear el bloque génesis.
- Registrar transacciones pendientes.
- Generar nuevos bloques.
- Mantener la relación entre bloques mediante `previousHash`.
- Validar la integridad de la cadena.

### 2. Block

Representa cada bloque de la blockchain.

Contiene:

- Índice del bloque.
- Fecha de creación.
- Lista de transacciones.
- Hash del bloque anterior.
- Hash propio generado mediante SHA-256.

### 3. Transaction

Representa una operación entre dos billeteras.

Información registrada:

- Identificador único.
- Wallet de origen.
- Wallet de destino.
- Cantidad transferida.
- Fecha y hora de la operación.

### 4. Wallet

Representa una billetera digital asociada a un propietario.

Actualmente permite:

- Generar un identificador único.
- Consultar el propietario.
- Consultar el saldo.
- Simular depósitos.
- Simular retiros con validación de fondos.

## Funcionamiento de la blockchain

El proceso de registro de operaciones sigue este flujo:

1. Se crean las billeteras de los usuarios.
2. Se registra una transacción entre dos billeteras.
3. La transacción se almacena como pendiente.
4. Se agrupan las transacciones para generar un bloque.
5. Se calcula el hash SHA-256 del bloque.
6. El nuevo bloque se vincula con el hash del bloque anterior.
7. Se valida la integridad de la cadena.

Ejemplo conceptual:

```text
             BLOCK #0
             GENESIS
                 |
                 v
             BLOCK #1
          Alice -> Bob
             2 BTC
                 |
                 v
             BLOCK #2
         Bob -> Carlos
             0.5 BTC
```

## Seguridad e integridad

La primera versión utiliza SHA-256 para generar identificadores criptográficos del contenido de cada bloque.

La validación de la cadena permite detectar modificaciones en los bloques y comprobar la relación entre sus hashes.

En futuras etapas se contempla implementar:

- Firmas digitales.
- Criptografía de clave pública y privada.
- Validación de transacciones.
- Control de saldos.
- Autenticación y autorización de usuarios.
- Mecanismos de consenso.

## Pruebas

El proyecto utiliza JUnit 5 para verificar el funcionamiento de sus componentes.

Las pruebas iniciales contemplan:

- Creación de billeteras.
- Registro de transacciones.
- Generación de bloques.
- Verificación de hashes.
- Validación de la blockchain.

Para ejecutar las pruebas:

```bash
mvn clean test
```

## Roadmap

- [x] Implementación de Transaction.
- [x] Implementación de Block.
- [x] Implementación de Blockchain.
- [x] Implementación inicial de Wallet.
- [x] Primera prueba de integración lógica entre los componentes.
- [ ] Servicio de transferencias entre billeteras.
- [ ] Validación de saldos y prevención del doble gasto.
- [ ] Implementación de firmas digitales.
- [ ] Persistencia con PostgreSQL y JPA.
- [ ] API REST con Spring Boot.
- [ ] Autenticación y autorización con Spring Security y JWT.
- [ ] Interfaz web con Angular.
- [ ] Dashboard de transacciones y movimientos.
- [ ] Visualización gráfica de la blockchain.
- [ ] Contenerización con Docker.

## Consideraciones

ProBlock Business es un proyecto experimental y educativo. La blockchain implementada inicialmente es una cadena local simplificada, no una red blockchain distribuida.

No permite actualmente realizar operaciones con criptomonedas reales, conectarse a exchanges ni custodiar activos digitales.

Los saldos y depósitos son simulados mientras se desarrolla el mecanismo de validación de transacciones.

---

**ProBlock Business — Blockchain-based Cryptocurrency Management Prototype.**