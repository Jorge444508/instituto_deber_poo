# Sistema Académico con Login y Notas (Java + JDBC + MySQL)

Aplicación de consola en Java (`Scanner`) conectada a MySQL mediante JDBC (`instituto-jdbc-login`), con autenticación por usuario y contraseña, autorización por perfil (`ESTUDIANTE` y `PROFESOR`) y registro/consulta de calificaciones.

## Requisitos e instalación del driver

1. Contar con **MySQL 8.0.16 o posterior** activo en local (por defecto en `127.0.0.1:3306`, base de datos `instituto`).
2. Descargar el driver **MySQL Connector/J** (`.jar`) desde:
   `https://dev.mysql.com/downloads/connector/j/`
3. En **IntelliJ IDEA**, agregar el `.jar` al proyecto:
   - Ir a **File > Project Structure > Libraries**.
   - Hacer clic en **`+` > Java**, seleccionar el archivo `.jar` de MySQL Connector/J y confirmar.
   - Verificar en **Modules > Dependencies** que la librería quede incluida.
<img width="355" height="208" alt="image" src="https://github.com/user-attachments/assets/59ab7ed7-db89-49bc-a964-6dcc26934cf2" />
<img width="1024" height="346" alt="image" src="https://github.com/user-attachments/assets/5cc4dbc0-6c63-4cb5-bde7-7520293a7f14" />

## Base de datos y variables de entorno

1. Ejecutar el script `sql/instituto.sql` en MySQL Workbench o phpMyAdmin para crear la base de datos `instituto`, las tablas en orden de dependencia (`estudiantes`, `asignaturas`, `usuarios`, `notas`) y los datos de prueba.
2. <img width="847" height="601" alt="image" src="https://github.com/user-attachments/assets/5e67d16a-5879-493c-924b-2c710c7ab7a0" />

3. Configurar las variables de entorno en IntelliJ IDEA (sin escribir credenciales en el código):
   - Ir a **Run > Edit Configurations...** y seleccionar la configuración de `Main`.
   - En **Environment variables**, definir:
     - `MYSQL_USER`: tu usuario local de MySQL (por ejemplo, `root`).
     - `MYSQL_PASSWORD`: tu contraseña local de MySQL.
<img width="450" height="272" alt="image" src="https://github.com/user-attachments/assets/1da107b9-70c8-418c-a21e-0908b7c674bf" />
<img width="261" height="116" alt="image" src="https://github.com/user-attachments/assets/90f94384-e633-492c-9a50-ed226e603067" />
<img width="797" height="449" alt="image" src="https://github.com/user-attachments/assets/64349498-716e-4088-8ef5-5645371c0b05" />


## Ejecución

1. Verificar que el servicio de MySQL esté encendido.
2. Ejecutar la clase `Main` en IntelliJ IDEA.
3. Interactuar desde la consola con `Scanner` (no utiliza interfaz gráfica, web ni móvil).

## Cuentas de prueba

| Usuario | Contraseña | Perfil | Alcance |
| :--- | :--- | :--- | :--- |
| `profesor` | `profe123` | `PROFESOR` | Consultar estudiantes y asignaturas, registrar notas y ver todas las notas |
| `ana` | `ana123` | `ESTUDIANTE` | Consultar exclusivamente sus propias notas |
| `luis` | `luis123` | `ESTUDIANTE` | Consultar exclusivamente sus propias notas |

## Resultados de las pruebas

- **Credenciales incorrectas:** se muestra `"Credenciales incorrectas"` y se rechaza el acceso.
<img width="318" height="256" alt="image" src="https://github.com/user-attachments/assets/f898a000-745d-4665-b55a-237aaf2f7f15" />

- **Perfil `PROFESOR`:** permite consultar estudiantes y asignaturas, registrar notas (por ejemplo, `9.50` para Ana y `8.00` para Luis) y consultar todas las notas registradas.
<img width="444" height="231" alt="image" src="https://github.com/user-attachments/assets/784142e8-14f4-47a4-bb92-bf7e599f0192" />
<img width="390" height="253" alt="image" src="https://github.com/user-attachments/assets/8d80cd19-1ca5-4d31-93ac-024bd5866f9b" />
<img width="479" height="413" alt="image" src="https://github.com/user-attachments/assets/6d0ceba6-dc46-44e0-830c-5aefec1313c2" />

- **Perfil `ESTUDIANTE`:** cada estudiante (`ana` y `luis`) ve únicamente sus propias calificaciones filtradas por su ID en sesión, sin ver las de otros compañeros.
- **Validaciones y restricciones:**
  - Calificaciones fuera del rango `0` a `10` o `NaN` son rechazadas.
  - IDs inexistentes de estudiante o asignatura son rechazados por clave foránea en MySQL.
<img width="409" height="335" alt="image" src="https://github.com/user-attachments/assets/1bd10962-b224-4bad-9560-c2bac79d1fc5" />
<img width="348" height="324" alt="image" src="https://github.com/user-attachments/assets/1379d3a1-790a-46fd-963f-30aca2003f91" />
<img width="401" height="264" alt="image" src="https://github.com/user-attachments/assets/6d22df7d-1bf9-4403-b96e-1b868aa6831a" />



  - Calificaciones duplicadas para el mismo estudiante y asignatura son rechazadas por restricción `UNIQUE`.
  - Entradas no numéricas al registrar notas son capturadas y el menú continúa sin cerrarse.
- **Cerrar sesión y persistencia:** cerrar sesión permite iniciar con otro perfil, y las notas registradas persisten en la tabla `notas` tras reiniciar el programa.
