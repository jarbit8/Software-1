# Sistema de Gestion de Biblioteca

Proyecto del curso **Ingenieria de Software II** — **Laboratorio 07: Refactoring y TDD**.

El objetivo del laboratorio es transformar un proyecto con *code smells* (bugs y
vulnerabilidades) en codigo limpio (*clean code*) y diseno simple, aplicando
**refactoring**, principios **SOLID** y el enfoque **TDD** (Test-Driven Development),
reduciendo la deuda tecnica.

## Dominio

Un sistema de gestion de biblioteca que permite:

- Registrar miembros (estudiante, docente, regular) y materiales (libro, revista, DVD).
- Prestar y devolver materiales respetando limites por tipo de miembro.
- Calcular multas por retraso segun el tipo de miembro.
- Autenticar a un administrador.

## Estructura

```
src/
  main/java/com/biblioteca/   Codigo fuente
  test/java/com/biblioteca/   Pruebas unitarias (JUnit 5)
```

## Como construir y probar

```bash
mvn clean compile     # Compilar
mvn test              # Ejecutar pruebas unitarias
```

## Estado del laboratorio

El proyecto parte de una version **legada** llena de code smells (God class,
*primitive obsession*, numeros magicos, codigo duplicado, credenciales
hardcodeadas, etc.) y se refactoriza de forma incremental. Cada commit de
refactoring se asocia a su *issue* correspondiente (`fix #N`).

Ver el reporte de issues en [`docs/REPORTE_ISSUES.md`](docs/REPORTE_ISSUES.md).
