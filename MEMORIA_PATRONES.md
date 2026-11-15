# Memoria breve — refactorización MVC de la aplicación de nóminas

## 1. Arquitectura MVC y Front Controller

La aplicación se ha reorganizado siguiendo MVC:

- **Modelo:** las clases de dominio (`Empleado`, `Persona`, `Nomina`), la lógica de cálculo y el acceso a datos (`EmpleadoDAO`, `ConexionBD`).
- **Vista:** las páginas JSP de `src/main/webapp/WEB-INF/vistas`. Se mantienen separadas de la lógica de negocio y no son accesibles directamente desde el navegador.
- **Controlador:** `FrontControllerServlet`, que recibe las operaciones web, identifica la acción y delega en el comando correspondiente.

Se aplica **Front Controller** mediante un único servlet registrado en `/controlador/*`. Los formularios y enlaces de operaciones utilizan esa ruta. Los recursos estáticos (CSS) y el documento inicial siguen siendo servidos por el contenedor web.

## 2. Patrones de diseño añadidos

### 2.1 Command (comportamiento)

**Dónde:** paquete `com.nominas.comando`, interfaz `Comando` y clases `ListarEmpleadosComando`, `BuscarEmpleadosComando`, `ConsultarSalarioComando` y `MostrarFormularioComando`.

**Cómo:** cada operación de la aplicación encapsula su trabajo en un objeto que implementa `ejecutar(request, response)`. El servlet no contiene la lógica concreta de listar, buscar o consultar salarios: delega en el comando.

**Por qué:** separa las acciones, facilita añadir operaciones y evita que el servlet crezca con una cadena extensa de condiciones.

### 2.2 Factory Method (creacional)

**Dónde:** `ComandoFactory` y `ComandoNominasFactory`, paquete `com.nominas.factory`.

**Cómo:** la clase abstracta define el método de creación `crearComando`. La fábrica concreta decide qué implementación de `Comando` corresponde al identificador de acción.

**Por qué:** desacopla al Front Controller de las clases concretas de comandos. Para incorporar una acción se amplía la fábrica y se crea su comando sin introducir la lógica de la operación en el servlet.

### 2.3 Strategy (comportamiento)

**Dónde:** `CalculoNominaStrategy`, `CalculoNominaEstandar` y `CalculadoraNomina`, en los paquetes `estrategia` y `servicio`.

**Cómo:** `CalculadoraNomina` recibe una estrategia mediante el constructor y delega en ella el cálculo. `CalculoNominaEstandar` conserva la fórmula que ya utilizaba el proyecto: salario base según categoría más 5.000 por cada año trabajado. La clase `Nomina` mantiene el método estático utilizado por el resto del modelo y delega en la calculadora.

**Por qué:** permite sustituir o incorporar nuevas reglas de cálculo sin modificar el flujo que guarda o consulta nóminas. Por ejemplo, podrían añadirse estrategias para convenios o modalidades diferentes.

## 3. Patrón preexistente que no se contabiliza

El proyecto original ya tenía `EmpleadoDAO`, que concentra las consultas e instrucciones SQL. Esto corresponde al patrón **Data Access Object (DAO)**. Se conserva, pero no se presenta como patrón nuevo para cumplir el mínimo exigido.

## 4. Resumen de cambios

- Se sustituyeron los tres servlets originales (`EmpleadosServlet`, `BuscarEmpleadosServlet` y `SalarioServlet`) por `FrontControllerServlet`.
- Las operaciones web se enrutan por `/controlador/*`.
- Las vistas JSP se agrupan bajo `WEB-INF/vistas`.
- Se incorporaron Command, Factory Method y Strategy.
- Se conservó la fórmula de nómina existente.
- Se retiró la contraseña JDBC del código y se pasó a configuración externa.

## 5. Consideraciones para la ejecución

El código original usa `javax.servlet` 4.0.1 y el driver JDBC de MariaDB. Por ello esta versión está preparada para Tomcat 9.x, no Tomcat 10.1/Jakarta sin migrar los imports y dependencias.

Además, en el ZIP original el README mencionaba SQLite y se incluía `nominas.db`, pero la clase `ConexionBD` utilizaba una URL JDBC de MariaDB. Esta entrega conserva el acceso MariaDB y documenta la configuración. Es necesario disponer de una base de datos MariaDB con las tablas y datos esperados para probar las consultas web.

## 6. Catálogo de referencia

Los tres patrones se han seleccionado del catálogo indicado en el enunciado:
https://refactoring.guru/es/design-patterns/catalog
