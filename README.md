# Servicio REST - DistribuidoraMX

API REST desarrollada con **Spring Boot** para la administración de productos, proveedores y tipos de producto.
## Características
* Gestión de productos (CRUD)
* Gestión de tipos de producto
* Gestión de proveedores
* Asociación entre proveedores y productos
* Respuestas estructuradas mediante API Response
* Arquitectura basada en capas
---
## Tecnologías utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok

---

## Ejecutar proyecto

Clonar repositorio:

```bash
git clone https://github.com/usuario/distribuidoramx.git
```

Entrar al proyecto:

```bash
cd distribuidoramx
```

Ejecutar:

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```bash
http://localhost:8080
```

---

# Endpoints

## Productos

### Agregar producto

**POST**

```http
/api/productos
```

Body:

```json
{
    "clave":"ABC001",
    "nombre":"Laptop HP",
    "tipoProductoId":1,
    "precio":15000
}
```

---

### Buscar producto por clave y tipo

**GET**

```http
/api/productos?clave=ABC001&idTipoProducto=1
```

---

### Obtener listado de productos

**GET**

```http
/api/productos/listado
```

Respuesta:

```json
{
    "status":200,
    "mensaje":"Listado de productos",
    "data":[
        {
            "id":1,
            "clave":"ABC001",
            "nombre":"Laptop HP",
            "tipoProductoId":1,
            "precio":15000
        }
    ]
}
```

---

### Actualizar producto

**PUT**

```http
/api/productos/{id}
```

Ejemplo:

```http
/api/productos/3
```

Body:

```json
{
    "clave":"ABC001",
    "nombre":"Laptop HP Actualizada",
    "tipoProductoId":1,
    "precio":18000
}
```

---

### Eliminar producto

**DELETE**

```http
/api/productos/{id}
```

Ejemplo:

```http
/api/productos/6
```

---

## Tipos de producto

### Obtener listado de tipos de producto

**GET**

```http
/api/tipoproducto/listado
```

Respuesta:

```json
{
    "status":200,
    "mensaje":"Listado de productos",
    "data":[
        {
            "id":1,
            "tipo":"Electrónica"
        }
    ]
}
```

---

## Proveedores

### Obtener listado de proveedores

**GET**

```http
/api/proveedor/listado
```

Respuesta:

```json
{
    "status":200,
    "mensaje":"Listado de proveedores",
    "data":[
        {
            "id":1,
            "nombre":"Proveedor MX"
        }
    ]
}
```

---

### Asociar producto a proveedor

**POST**

```http
/api/proveedor
```

Body:

```json
{
    "claveInterna":"P001",
    "id_proveedor":1,
    "id_producto":1,
    "costo":5000
}
```

---

## Estructura de respuesta

La API utiliza una estructura estándar:

```json
{
    "status":200,
    "mensaje":"Operación exitosa",
    "data":{}
}
```

---

## Autor

Desarrollado por Jorge Antonio

```
```
