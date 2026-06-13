# Reporte de Issues — Laboratorio 07

> `reporte de issues = issues SonarQube + issues Manual`

Este documento recoge la **revisión manual de código** sobre la versión legada del
sistema de biblioteca. Debe complementarse con el reporte automático de **SonarQube**
(ejecutado en el IDE/servidor local, según el laboratorio).

Cada issue indica: categoría, ubicación, descripción y la **técnica de refactoring**
prevista. Los commits de solución se asocian con `fix #N`.

## Resumen

| # | Título | Categoría | Técnica de refactoring |
|---|--------|-----------|------------------------|
| 1 | God Class `GestorBiblioteca` (viola SRP) | code smell | Extract Class |
| 2 | Primitive Obsession: tipo de miembro como `String` | code smell | Replace Conditional with Polymorphism |
| 3 | Primitive Obsession: tipo de material como `String` | code smell | Replace Conditional with Polymorphism |
| 4 | Long Method: `prestar()` | code smell | Extract Method |
| 5 | Números mágicos (límites, días, tasas) | code smell | Extract Constant / mover a clases |
| 6 | Código duplicado: cálculo de multa | code smell | Extract Class (`CalculadoraMulta`) |
| 7 | Credenciales de administrador hardcodeadas | vulnerability | Externalizar configuración |
| 8 | Clave de miembro almacenada en texto plano | vulnerability | Hash con salt (SHA-256) |
| 9 | `Random` no seguro para generar IDs | vulnerability | `SecureRandom` / UUID |
| 10 | Comparación de `String` con `==` | bug | Usar `equals()` |
| 11 | Falta de validación de entradas (`NullPointerException`) | bug | Validación + excepciones |
| 12 | Acoplamiento fuerte, sin interfaces (viola DIP) | code smell | Extract Interface + Repositorios |

---

## Detalle

### #1 — God Class `GestorBiblioteca` (viola SRP) · *code smell*
**Ubicación:** `GestorBiblioteca.java`
**Descripción:** Una sola clase concentra registro, préstamos, devoluciones, cálculo de
multas, autenticación y generación de IDs. Viola el *Single Responsibility Principle*.
**Refactoring:** Extract Class → `ServicioPrestamo`, `CalculadoraMulta`,
`ServicioAutenticacion`, repositorios.

### #2 — Primitive Obsession: tipo de miembro como `String` · *code smell*
**Ubicación:** `Miembro.tipo`, `GestorBiblioteca.prestar()`, `.devolver()`, `.calcularMulta()`
**Descripción:** El tipo de miembro se modela con `String` y se decide con cadenas de
`if/else`. Frágil y no escalable.
**Refactoring:** Replace Conditional with Polymorphism → jerarquía `Miembro` con
`MiembroEstudiante`, `MiembroDocente`, `MiembroRegular`.

### #3 — Primitive Obsession: tipo de material como `String` · *code smell*
**Ubicación:** `Material.tipo`, `GestorBiblioteca.prestar()`
**Descripción:** Igual que #2 pero para materiales (días de préstamo decididos por `String`).
**Refactoring:** Jerarquía `Material` con `Libro`, `Revista`, `Dvd`.

### #4 — Long Method: `prestar()` · *code smell*
**Ubicación:** `GestorBiblioteca.prestar()`
**Descripción:** Método largo que busca, valida, calcula límites y días, y registra.
Alta carga cognitiva.
**Refactoring:** Extract Method y delegación en clases de dominio/servicio.

### #5 — Números mágicos · *code smell*
**Ubicación:** límites (3, 5, 2), días (14, 7, 3), tasas (1.0, 0.5, 2.0)
**Descripción:** Valores literales sin nombre, repartidos por el código.
**Refactoring:** Encapsular en las clases de dominio correspondientes.

### #6 — Código duplicado: cálculo de multa · *code smell*
**Ubicación:** `GestorBiblioteca.devolver()` y `.calcularMulta()`
**Descripción:** La misma lógica de multa está duplicada en dos métodos.
**Refactoring:** Extract Class → `CalculadoraMulta`.

### #7 — Credenciales de administrador hardcodeadas · *vulnerability*
**Ubicación:** `GestorBiblioteca.adminUser`, `.adminPass`
**Descripción:** Usuario y contraseña del admin embebidos en el código fuente.
**Refactoring:** Inyectar configuración / credenciales hasheadas, no en el código.

### #8 — Clave de miembro en texto plano · *vulnerability*
**Ubicación:** `Miembro.clave`
**Descripción:** Las contraseñas se guardan sin cifrar.
**Refactoring:** Almacenar hash con salt (SHA-256).

### #9 — `Random` no seguro para IDs · *vulnerability*
**Ubicación:** `GestorBiblioteca.generarId()`
**Descripción:** `java.util.Random` es predecible; no apto para identificadores.
**Refactoring:** `SecureRandom` o `UUID`.

### #10 — Comparación de `String` con `==` · *bug*
**Ubicación:** `GestorBiblioteca.autenticarAdmin()`
**Descripción:** Compara cadenas por referencia (`==`) en lugar de por valor.
**Refactoring:** Usar `equals()`.

### #11 — Falta de validación de entradas · *bug*
**Ubicación:** `GestorBiblioteca.prestar()`, `.devolver()`
**Descripción:** No valida `null` cuando no encuentra el miembro/material →
`NullPointerException`.
**Refactoring:** Validar y lanzar excepciones descriptivas.

### #12 — Acoplamiento fuerte, sin interfaces (viola DIP) · *code smell*
**Ubicación:** `GestorBiblioteca` (usa `ArrayList`/`HashMap` directamente)
**Descripción:** La lógica de negocio depende de detalles concretos de almacenamiento.
**Refactoring:** Extract Interface → `Repositorio<T>` + implementaciones en memoria;
inyección de dependencias.
