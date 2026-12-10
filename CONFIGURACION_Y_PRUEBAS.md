# Control de Asistencia - correcciones y configuración

## Correcciones aplicadas

- `ClasesJD` ahora utiliza `ClaseController` y guarda/edita/elimina clases, en lugar de modificar carreras.
- `MaestrosJD` ahora utiliza `MaestroController` y sus propios registros.
- `MateriasJD` ahora guarda la relación por `carrera_id`, permite editar y valida campos numéricos.
- `AlumnosJD` ahora guarda la carrera por ID, interpreta correctamente el selector Si/No de becado y permite editar/eliminar el registro seleccionado.
- `Clase` implementa la lectura de horas desde `HH:mm - HH:mm` y la detección de días de la semana.
- `ClaseModel` usa las columnas `hora_inicio` y `hora_fin` y completa los datos relacionados de materia y maestro.
- El inicio de sesión valida al alumno en MySQL mediante el hash SHA-256, y la sesión carga sus clases inscritas.
- Historial y justificación ya no utilizan silenciosamente el alumno de ID 1 como respaldo.
- `EnviarCorreoJD` valida y registra el mensaje en la pila LIFO de la sesión. **No envía correo real**: falta configurar un proveedor SMTP.
- Se eliminó del código la contraseña de la base de datos que estaba escrita directamente. La conexión se configura mediante variables de entorno.
- Se corrigió la clase principal configurada en Maven a `mx.pitalla.controldeasistencia.App`.

## Configurar MySQL en Windows (PowerShell)

Define estas variables con los datos de TU servidor MySQL antes de ejecutar NetBeans desde ese entorno:

```powershell
$env:ASISTENCIA_DB_URL="jdbc:mysql://localhost:3306/pitalla-itson?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Hermosillo"
$env:ASISTENCIA_DB_USER="root"
$env:ASISTENCIA_DB_PASSWORD="TU_CONTRASEÑA"
```

Ajusta el nombre de la base de datos si tu esquema utiliza otro. No compartas la contraseña en capturas ni repositorios.

## Abrir y ejecutar

1. Descomprime el ZIP.
2. En NetBeans selecciona **File > Open Project** y abre la carpeta `Proyecto_Control_Asistencia-master`.
3. Espera a que Maven descargue las dependencias.
4. Configura las variables de MySQL anteriores en el entorno desde el que abrirás NetBeans.
5. Ejecuta `mx.pitalla.controldeasistencia.App`.
6. Inicia sesión con un alumno existente cuyo campo `password` esté guardado como `SHA2(password,256)`, que es el formato que usan las altas del programa.

## Formato de horario y días

- Horario: `08:00 - 09:30` (formato de 24 horas).
- Días: `Lunes, Miércoles, Viernes` (también reconoce nombres completos, abreviaturas de tres letras y números ISO 1-7 separados por coma, punto y coma, barra o espacio).
- La validación de entrada/salida usa una tolerancia de 10 minutos antes y después de la hora configurada.
- En el formulario de clases, Materia y Maestro deben capturarse mediante sus IDs existentes; Carrera también se captura mediante ID en los formularios correspondientes.

## Alcance de las pruebas realizadas aquí

- Prueba ejecutada con `javac` y un programa pequeño de comprobación: extracción de hora de inicio/fin, días de semana y límites exactos de tolerancia de +/-10 minutos. Resultado: **OK**.
- Se hizo análisis estático de todos los formularios `*JD.java` y de sus controladores; se corrigieron referencias cruzadas y botones sin acción identificados.
- No se pudo ejecutar una compilación Maven completa ni probar CRUD contra MySQL en este entorno porque Maven, las dependencias descargadas y el archivo `.sql` de la base de datos no estaban disponibles. Por eso las operaciones que dependen del esquema deben validarse con el `.sql` real del equipo.

## Importante

El ZIP no contiene un volcado `.sql`. La estructura de las consultas se ajustó a los nombres de columnas que el propio código del proyecto utiliza (`carrera_id`, `clave_materia`, `hora_inicio`, `hora_fin`, etc.). Si tu base de datos tiene nombres diferentes, comparte el archivo `.sql` para ajustar el proyecto exactamente a ese esquema.
