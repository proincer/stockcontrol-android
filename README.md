# StockControl

Aplicación Android para la **gestión de un almacén**: consulta y mantenimiento del catálogo de productos y proveedores, registro de entradas y salidas de stock, recuentos de inventario y mapa de proveedores.

Proyecto de la asignatura **Programación Multimedia y Dispositivos Móviles** (2º DAM, Fundación San Valero). La aplicación consume la API REST **Warehouse API**, desarrollada en la asignatura de Acceso a Datos (Spring Boot + MariaDB).

## Propósito

En un almacén, el personal necesita consultar y actualizar el stock desde el propio pasillo, sin depender de un ordenador. **StockControl** permite a un operario:

- Consultar los productos, su stock y su ubicación, y detectar de un vistazo los que están **por debajo del stock mínimo**.
- Dar de alta, modificar y eliminar **productos** y **proveedores**.
- Registrar **movimientos de stock**: entradas de mercancía, salidas y ajustes.
- Anotar **recuentos de inventario** en el propio móvil, incluso para revisarlos más tarde.
- Ver en un **mapa** dónde se encuentra cada proveedor.

## Características

| Pantalla | Qué hace | Operaciones |
|---|---|---|
| Principal | Menú de acceso a todas las secciones | — |
| Productos | Listado con aviso de stock bajo, actualización desde la ActionBar | `GET /products` |
| Detalle de producto | Todos los datos del producto; borrado con diálogo de confirmación | `GET /products/{id}`, `DELETE /products/{id}` |
| Formulario de producto | Alta y edición con desplegables de categoría, proveedor y ubicación | `POST /products`, `PUT /products/{id}`, `GET /categories`, `GET /suppliers`, `GET /locations` |
| Proveedores | Listado de proveedores | `GET /suppliers` |
| Formulario de proveedor | Alta, edición y borrado (con diálogo de confirmación) | `GET /suppliers/{id}`, `POST /suppliers`, `PUT /suppliers/{id}`, `DELETE /suppliers/{id}` |
| Mapa de proveedores | Un marcador por cada proveedor con coordenadas (Mapbox) | `GET /suppliers` |
| Movimiento de stock | Entrada, salida o ajuste de stock de un producto | `GET /employees`, `POST /movements` |
| Recuentos de inventario | Listado de recuentos guardados en el móvil | Room (SQLite) |
| Formulario de recuento | Alta, edición y borrado de recuentos | Room (SQLite) |

Además:

- **Dos idiomas**: inglés (por defecto) y español, según el idioma del dispositivo.
- **ActionBar** con menú de opciones en cada pantalla y **diálogos** de confirmación al eliminar.
- Los **mensajes de error de la API** (validaciones, conflictos…) se muestran al usuario tal como los devuelve el servidor.

## Requisitos de la primera entrega

| Requisito | Cómo se cumple |
|---|---|
| ≥ 7 Activities, controles, 2 idiomas, ActionBar y diálogos | 10 Activities; ImageView, TextView, Button, CheckBox, RecyclerView y Spinner; inglés y español; menú en la ActionBar; diálogos al eliminar |
| Consumo de la API (≥ 2 operaciones de GET, POST, PUT y DELETE) | GET (productos, proveedores, categorías, ubicaciones, empleados), POST (productos, proveedores, movimientos), PUT (productos, proveedores), DELETE (productos, proveedores) |
| Base de datos local con CRUD completo y RecyclerView con adaptador propio | Recuentos de inventario con Room |
| Patrón MVP | Contract, Model, View y Presenter en todas las pantallas |
| Mapas | Mapa de proveedores con Mapbox (coordenadas añadidas al recurso `suppliers` de la API) |

## Tecnologías

- **Java 11**, Android Studio, Gradle (Kotlin DSL)
- `minSdk` 30, `targetSdk` 37
- **Retrofit** + **Gson** para consumir la API REST
- **Room** para la base de datos local
- **Mapbox Maps SDK** para los mapas
- **Lombok**
- Material Components

## Arquitectura (MVP)

```
com.svalero.stockcontrol
├── adapter     Adaptadores de los RecyclerView
├── api         Cliente Retrofit e interfaz con los endpoints
├── contract    Contratos MVP (Model, View y Presenter de cada pantalla)
├── db          Base de datos Room y DAO
├── domain      Clases de datos (lo que se envía y recibe de la API y la entidad Room)
├── model       Acceso a los datos (API o Room)
├── presenter   Lógica de cada pantalla
├── util        Constantes y utilidades
└── view        Activities
```

Cada pantalla tiene un **Contract** con tres interfaces: la **View** (la Activity) solo muestra datos y avisa de las acciones del usuario, el **Presenter** coordina y el **Model** obtiene los datos de la API (de forma asíncrona, con *listeners*) o de Room.

## Puesta en marcha

1. **Arrancar la API** (Warehouse API) en el puerto `8080`, con su base de datos MariaDB.
2. La app se conecta a `http://10.0.2.2:8080/`, que es la dirección del ordenador vista desde el **emulador** de Android Studio. Se puede cambiar en `util/Constants.java` (`BASE_URL`).
3. **Token de Mapbox** (necesario para el mapa): el token **no se sube al repositorio**. Crea una cuenta gratuita en [mapbox.com](https://account.mapbox.com/auth/signup/), copia tu *Default public token* (empieza por `pk.`) y añade esta línea al fichero `local.properties` de la raíz del proyecto:

   ```
   MAPBOX_ACCESS_TOKEN=pk.tu_token
   ```

4. Abrir el proyecto en Android Studio, sincronizar Gradle y ejecutar en un emulador (probado en **Pixel 8, API 35**).

## Control de versiones

- **Git Flow**: `main` (entregas etiquetadas), `develop` (desarrollo) y una rama `feature/...` por funcionalidad.
- Cada funcionalidad se integra en `develop` mediante un **Pull Request** en GitHub.
- Los problemas encontrados se registran como **Issues** y se cierran desde el PR correspondiente.
