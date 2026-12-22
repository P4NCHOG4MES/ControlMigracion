# ControlMigracion

Sistema de escritorio desarrollado en **Java** (proyecto NetBeans) con base de datos **MySQL** (`registro_de_migracion.sql`) para gestionar el control migratorio de pasajeros.

## Características principales

* **Inicio de sesión y usuarios:** Autenticación y gestión de cuentas (`Login`, `Ctrl_Usuario`, `InterfazNuevoUsuario`, `InterfazAdminUsuarios`).
* **Gestión de pasajeros:** Registro y administración de datos de pasajeros (`NuevoPasajero`, `InterfazAdminPasajeros`).
* **Control migratorio:** Registro de movimientos de entrada y salida (`RegistroEntradaSalida`).
* **Historial y consultas:** Visualización de registros históricos (`HistorialRegistros`, `VisualizadorRegistros`).
* **Menú principal:** Navegación centralizada (`FrmMenu`).

## Tecnologías utilizadas

* **Lenguaje:** Java (Swing / Ant - NetBeans)
* **Base de datos:** MySQL (`Conexion.java`)

## Instalación y ejecución

1. Importa el script `registro_de_migracion.sql` en tu servidor **MySQL**.
2. Clona este repositorio y ábrelo en **NetBeans**.
3. Configura los parámetros de conexión a la base de datos en `src/controlmigracion/Conexion.java`.
4. Compila y ejecuta el proyecto desde `Login.java`.
