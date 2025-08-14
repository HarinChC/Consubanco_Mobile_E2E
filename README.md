# 📝 Caso de Prueba CA01: Solicitud de cotización en Consubanco

## 📋 Descripción General
Este caso de prueba verifica el correcto funcionamiento del flujo de cotización en la aplicación móvil de Consubanco, desde el inicio de sesión hasta la visualización de los resultados.

## 🛠️ Recomendaciones

- ⚠️ **El archivo APK no se incluye en el repositorio debido a su tamaño.**
- 📥 **Para ejecutar las pruebas, agrega manualmente el archivo APK en la ruta:** `test/resources/apk`
- 📝 **Configura la ruta del APK en el archivo** `serenity.properties` **antes de ejecutar las pruebas.**
- 🔍 **Verifica que el nombre y la ubicación del archivo APK coincidan con la configuración para evitar errores de ejecución.**

## ⚙️ Precondiciones
* 📱 Aplicación Consubanco instalada en el dispositivo.
* 🌐 Conexión a internet estable.
* * 🔑 Credenciales de acceso válidas:
* 👤 Usuario: 0010007676
* 🔒 Contraseña: Promotor1
* 
* * Nota Importante:*
* * Se agrego un usuario adicional al json para  darle  opciones a la prueba de ejecucion con otro usuario este genera error ya que no es un usuario valido.
* * 👤 Usuario: 000000001
* * 🔒 Contraseña: Promotor2

## 🗂️ Datos de Prueba
* 🏢 **Sucursal:** Consupago Cd. de México, D.F. - Corporativo
* 👥 **Grupo de convenios:** Educación SNTE
* 📄 **Convenio:** SNTE SECC. 35, COAHUILA
* 🔁 **¿Renovación Intercompañía y/o CNCA?:** No
* 💰 **¿Cómo desea cotizar?:** Por monto
* 💵 **Monto:** 50000

## 🧭 Pasos a Seguir
1. **🔓 Iniciar Sesión:**
   * Abrir la aplicación Consubanco.
   * Ingresar las credenciales proporcionadas.
   * Tocar el botón "Iniciar sesión".
2. **🆕 Acceder a Nueva Solicitud:**
   * Ubicar y seleccionar la opción "Nueva Solicitud".
3. **📊 Seleccionar Parámetros de Cotización:**
   * Seleccionar los valores indicados en la sección de Datos de Prueba.
4. **📝 Realizar la Cotización:**
   * Verificar que todos los campos estén correctamente seleccionados.
   * Tocar el botón "Cotizar".
5. **✅ Validar Resultados:**
   * La aplicación debe mostrar la pantalla de resultados de la cotización.
   * Verificar que la información coincida con los parámetros ingresados.

## 📱 Datos de la Aplicación
* **Paquete:** com.consubanco.ecsb

## 🎯 Resultados Esperados
* La cotización se genera correctamente y los resultados se muestran de forma clara.
* No se presentan errores durante el proceso.

## 📝 Resultados Reales
* Se completó el flujo de cotización sin errores.

## 💡 Observaciones
* **Se presentaron dos dificultades durante la ejecución del caso de prueba:**
  * Error al al interactuar con el elemento de Grupo de convenios En la aplicacion se sobre pone un elemento que no deja interactuar con normalidad por medio de selectorres en este caso se  logro pasar esa barrera con una interacion por medio de coordenadas  al igual que el elemento de Convenio
    * Grupo de convenios : Educación SNTE .
    *  Convenio : SNTE SECC. 35, COAHUILA.

## 🗂️ Estructura del Proyecto

```
src/
 ├── main/
 │    ├── java/
 │    │    └── consubanco/
 │    │         ├── interactions/
 │    │         ├── Models/
 │    │         ├── questions/
 │    │         ├── tasks/
 │    │         ├── userInterface/
 │    │         └── utils/
 │    └── resources/
 ├── test/
 │    ├── java/
 │    │    └── consubanco/
 │    │         ├── runners/
 │    │         └── stepDefinitions/
 │    └── resources/
 │         ├── apk/
 │         └── features/
 │              └── cotizacion_solicitud.feature
 │         └── serenity.conf
```
### 🗂️ Descripción de Carpetas

- 📁 **main/java/consubanco**: Lógica principal de automatización (PageObjects, modelos, helpers).
- 📁 **test/java/consubanco**: Step Definitions y Runners para la ejecución de los escenarios.
- 📝 **test/resources/features**: Archivos `.feature` que describen los escenarios de prueba en Gherkin.
- 📦 **test/resources/apk**: Archivos APK para pruebas en dispositivos móviles.
- ⚙️ **test/resources/serenity.conf**: Configuración de Serenity BDD.