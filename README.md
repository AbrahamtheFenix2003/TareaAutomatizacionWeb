# Curso Autoweb

Mi primer proyecto de automatizacion web con Java, Maven, Serenity BDD, Cucumber y Screenplay. Automatiza flujos sobre `https://www.demoblaze.com/`, incluyendo registro de usuario y compra basica: iniciar sesion, seleccionar producto, agregar al carrito y visualizar carrito.

## Requisitos

| Herramienta  | Version recomendada |
|--------------| --- |
| Java         | 17 |
| Apache-Maven | 3.9.6 |
| Navegador    | Google Chrome |
| IDE          | IntelliJ IDEA|

Validar entorno:

```powershell
java -version
mvn -v        | solucione mi error que tuve cambiando la version de java a 25
```

## Estructura Principal

| Ruta | Descripcion |
| --- | --- |
| `src/test/resources/features` | Features escritos en Gherkin |
| `src/test/java/org/example/stepDefinition` | Step definitions de Cucumber |
| `src/main/java/org/example/Pages` | Page Objects / locators UI |
| `src/main/java/org/example/Tasks` | Acciones Screenplay reutilizables |
| `src/test/resources/serenity.conf` | Configuracion de navegador y Serenity |
| `src/test/java/org/example/RunnerTest.java` | Runner principal de Cucumber + Serenity |

## Flujos Automatizados

| Tag             | Feature | Flujo | Actividad |
|-----------------| --- | --- |--- |
| `@Registrar`    | `registrar_usuario.feature` | Registrar usuario |    Desarrollado en clase  |
| `@LoginCarrito` | `login_carrito.feature` | Iniciar sesion, seleccionar producto, agregar al carrito y visualizar carrito | Tarea   |

## Datos del Flujo Login-Carrito

| Campo | Valor |
| --- | --- |
| Usuario | `usuarioqwer` |
| Password | `pass123` |
| Producto | `Samsung galaxy s7` |

Nota: el usuario debe existir previamente en demoblaze. Si no existe, ejecutar primero el flujo `@Registrar` o registrar la cuenta manualmente.

## Ejecucion

Ejecutar todos los escenarios configurados en el runner:

```powershell
mvn clean verify
```

Ejecutar solo el flujo de login y carrito:

```powershell
mvn clean verify -Dcucumber.filter.tags="@LoginCarrito"
```

Ejecutar solo el flujo de registro:

```powershell
mvn clean verify -Dcucumber.filter.tags="@Registrar"
```

## Reporte Serenity

Despues de ejecutar `mvn clean verify`, el reporte se genera en:

```text
target/site/serenity/index.html
```

Abrir ese archivo en el navegador para revisar los escenarios, pasos ejecutados y capturas configuradas por Serenity.

## Consideraciones

- El proyecto usa Chrome segun `serenity.conf`.
- El flujo `@LoginCarrito` acepta el alert de confirmacion que muestra demoblaze despues de hacer click en `Add to cart`.
- Si el login falla, validar que la cuenta exista y que demoblaze este disponible.
