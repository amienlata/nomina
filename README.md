# Aplicación web de nóminas — versión 2.0 MVC

Refactorización académica de la aplicación original para incorporar MVC, Front Controller y los patrones Command, Factory Method y Strategy.

## Requisitos
- JDK 17
- Maven 3.8 o superior
- Apache Tomcat 9.x (la aplicación usa `javax.servlet` 4.0.1)
- MariaDB y una base de datos `nomina` con las tablas `Empleados` y `Nominas`
- Driver MariaDB incluido mediante Maven

> Nota sobre el proyecto original: `ConexionBD` utilizaba MariaDB, mientras que el README anterior mencionaba SQLite y el ZIP contenía un fichero `nominas.db`. El código JDBC que se ha conservado consulta MariaDB; por tanto, ese fichero SQLite no se utiliza en esta versión.

## Configuración de la base de datos

La conexión ya no lleva la contraseña escrita en el código. Se configura con propiedades JVM:

```bash
-Dnomina.db.url=jdbc:mariadb://localhost:3306/nomina
-Dnomina.db.user=root
-Dnomina.db.password=TU_CONTRASEÑA
```

También se admiten las variables de entorno `NOMINA_DB_USER` y `NOMINA_DB_PASSWORD`. La URL puede cambiarse con `nomina.db.url`.

## Compilar y desplegar

Desde la carpeta del proyecto:

```bash
mvn clean package
```

Se genera `target/empresa.war`. Copia el WAR a `TOMCAT_HOME/webapps/` y abre:

`http://localhost:8080/empresa/`

## Funcionalidades web conservadas
1. Listado de empleados.
2. Consulta de salario por DNI.
3. Búsqueda por nombre, DNI, sexo, categoría y años trabajados.
4. Validación de filtros y páginas de resultado/error.

## Rutas

Todas las operaciones de la aplicación pasan por el servlet `/controlador/*`:

- `/controlador/inicio`
- `/controlador/empleados`
- `/controlador/form-salario`
- `/controlador/salario`
- `/controlador/form-busqueda`
- `/controlador/buscar`

Las páginas JSP de resultado están bajo `WEB-INF/vistas` para que se acceda a ellas mediante el controlador.

## Patrones
Consulta `MEMORIA_PATRONES.md` para la explicación de MVC, Front Controller, Command, Factory Method y Strategy.
