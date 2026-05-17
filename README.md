SERVICIO REST DISTRIBUIDORAMX

//PRODUCTOS
//agregar producto
POST http://localhost:8080/api/productos
body: {
    "clave":"string",
    "nombre":"string",
    "tipoProductoId":int,
    "precio":int
}
//buscar producto por clave y tipo de producto
GET http://localhost:8080/api/productos?clave=ABC&idTipoProducto=1
//borrar producto
DELETE http://localhost:8080/api/productos/6
//actualizar producto
PUT http://localhost:8080/api/productos/3
body:{
  "clave":"string",
  "nombre":"string",
  "tipoProductoId":int,
  "precio":int
}
//obtener productos
GET http://localhost:8080/api/productos/listado
Response {
    "status": 200,
    "mensaje": "Listado de productos",
    "data": [
        {
            "id": string,
            "clave": string,
            "nombre": string,
            "tipoProductoId": int,
            "precio": int
        }
        ]
      }
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//TIPO PRODUCTO
//listado de tipo de productos
GET http://localhost:8080/api/tipoproducto/listado
Response
{
    "status": 200,
    "mensaje": "Listado de productos",
    "data": [
        {
            "id": int,
            "tipo": string
        }
        ]
    }
//listado de proveedores
GET http://localhost:8080/api/proveedor/listado
Response
{
    "status": 200,
    "mensaje": "Listado de proveedores",
    "data": [
        {
            "id": int,
            "nombre": string
        }
      ]
  }
//agregar producto proveedor
POST http://localhost:8080/api/proveedor
body: {
    "claveInterna":"string",
    "id_proveedor":int,
    "id_producto":int,
    "costo":int
}
