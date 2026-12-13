
# Sistema Académico (Java + JDBC + MySQL)

Aplicación de consola en Java que conecta con MySQL mediante JDBC para gestionar estudiantes, asignaturas, autenticación de usuarios (`ESTUDIANTE` y `PROFESOR`) y registro/consulta de calificaciones.

## Estructura del proyecto

- `src/conexiones/conectorMysql.java`: gestión de conexión JDBC a MySQL.
- `src/modelos/`: clases `Estudiante`, `Asignatura`, `Usuario` y `Nota`.
- `src/dao/`: clases `EstudianteDAO`, `AsignaturaDAO`, `UsuarioDAO` y `NotaDAO`.
- `src/Main.java`: menú de consola, login, validación de permisos y operaciones.
- `sql/instituto.sql`: creación de base de datos, tablas en orden de dependencias y datos de prueba.
- `.gitignore`: exclusión de archivos de IDE, compilados, librerías `.jar` y `.env`.

## Instalación del driver (MySQL Connector/J)

1. Descarga **MySQL Connector/J** desde el sitio oficial de MySQL y extrae el archivo `.jar` (por ejemplo, `mysql-connector-j-26.10.0.jar`).
2. En IntelliJ IDEA, abre **File > Project Structure > Modules > Dependencies**.
3. Haz clic en **+ > JARs or directories...**, selecciona el `.jar` y aplica los cambios.

## Base de datos y variables de entorno

1. Asegúrate de que el servicio local de MySQL esté en ejecución (puerto `3306`).
2. Ejecuta el script `sql/instituto.sql` en MySQL Workbench para crear `instituto` y poblar las tablas (`estudiantes`, `asignaturas`, `usuarios`, `notas`).
3. Configura las variables de entorno en tu equipo o en la configuración de ejecución de IntelliJ (sin guardar claves reales en el código):
   - `DB_URL`: `jdbc:mysql://localhost:3306/instituto`
   - `DB_USER`: `root`
   - `DB_PASSWORD`: *(tu contraseña local de MySQL)*

## Ejecución

1. Abre el proyecto en IntelliJ IDEA y verifica el JDK.
2. Ejecuta la clase `Main` (interfaz por consola).

## Cuentas de prueba

| Usuario | Contraseña | Perfil | Detalle |
| :--- | :--- | :--- | :--- |
| `ana` | `ana123` | `ESTUDIANTE` | Vinculada a `estudiante_id = 1` |
| `luis` | `luis123` | `ESTUDIANTE` | Vinculada a `estudiante_id = 2` |
| `profesor` | `profe123` | `PROFESOR` | `estudiante_id = NULL`, habilitada para registrar notas |

## Resultados de las pruebas

- **Conexión y BD (`sql/instituto.sql`):** creación de `instituto` y las 4 tablas (`estudiantes`, `asignaturas`, `usuarios`, `notas`) sin errores de llaves foráneas ni restricciones `CHECK`/`UNIQUE`.
- **Login:** autenticación correcta con `ana`, `luis` y `profesor` comparando hashes SHA-256; rechazo de credenciales inválidas.
- **Permisos:** perfil `ESTUDIANTE` restringido a consultar sus datos/notas; perfil `PROFESOR` autorizado para registrar calificaciones.
- **Registro y consultas:** inserción y consulta de estudiantes, asignaturas y notas (0 a 10, una nota por estudiante y asignatura), sin modificar el promedio histórico de `estudiantes`.
