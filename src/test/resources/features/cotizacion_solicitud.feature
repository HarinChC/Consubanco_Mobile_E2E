# language: es
#Author:Harin Chaverra Coronado
    #Correo:Harin911227@hotmail.com

@Regresion
Característica: Solicitud de Cotización
  Como usuario de la aplicación Consubanco
  Quiero realizar diferentes tareas en el aplicativo
  Para poder solicitar una cotización en el Banco Consubanco

  @NuevaSolicitudDeCredito
  Esquema del escenario: Generar Nueva solicitud de cotizacion exitosa en consubanco app
    Dado que abrimos la apk de Consubanco
    Cuando hacemos el inicio de sesion con las credenciales<idUsuario>
    Entonces se mostrará la pantalla inicial con la opción “Nueva Solicitud”
    Cuando hacemos clic la opción “Nueva Solicitud”
    Entonces nos abrirá la pantalla del Cotizador
    Cuando seleccionamos una Sucursal, Grupo de convenios y Convenio.
    Entonces al llenar los campos requeridos para realizar una cotización.
    Cuando hacemos click en el botón “Cotizar”
    Entonces redirecciona a la pantalla de “Resultados de cotizaciones”
    Ejemplos:
      | idUsuario |
      | 0         |
    # | 1         |

      #IMPORTANTE
      #El valor idUsuario: 0 corresponde al primer usuario definido en el archivo JSON de usuarios (usuario: 0010007676, clave: Promotor1).
      #El valor idUsuario: 1 corresponde al segundo usuario del JSON (usuario: 000000001, clave: Promotor2).
      #El segundo usuario solo se usa como ejemplo adicional y no es un usuario válido para la prueba.
