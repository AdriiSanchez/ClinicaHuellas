# Clínica Huellas

Aplicación de escritorio en JavaFX para gestionar las mascotas de la Clínica Huellas y sus visitas.
Los datos viven en memoria: al arrancar se cargan datos de ejemplo y los cambios se pierden al cerrar.

## Requisitos

- JDK 21 o superior
- Maven (o IntelliJ IDEA con Maven integrado)

## Ejecución

Desde IntelliJ: abrir la carpeta del proyecto y ejecutar la clase `cesur.dam.huellas.Launcher`.

Desde la terminal:

```
mvn clean javafx:run
```

## Estructura

```
src/main/java/cesur/dam/huellas
├── Launcher.java          punto de entrada
├── HuellasApp.java        carga los datos de ejemplo y abre la ventana principal
├── common                 AppContext (datos compartidos) y SceneNavigator (cambio de vistas)
├── controllers            MainController, AltaController y FichaController
└── models                 Mascota y Visita
src/main/resources/cesur/dam/huellas
├── style.css              manual de estilo
├── img                    logo e icono
└── views                  main-view, alta-view y ficha-view
```
