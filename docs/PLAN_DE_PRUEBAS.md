# Plan de pruebas funcionales - Sistema de Inventario

| ID | Prueba | Datos / accion | Resultado esperado |
|---|---|---|---|
| CP-01 | Registrar producto | Nombre: Teclado; descripcion: USB; cantidad: 10; precio: 45000 | El sistema confirma el registro y muestra un ID. |
| CP-02 | Listar productos | Seleccionar la opcion 2 | Se muestran los productos almacenados. |
| CP-03 | Consultar producto | Ingresar un ID existente | Se visualizan los datos del producto. |
| CP-04 | Consultar ID inexistente | Ingresar un ID que no exista | Se informa que no se encontro el producto. |
| CP-05 | Actualizar producto | Ingresar un ID existente y nuevos datos | Se confirma la actualizacion. |
| CP-06 | Eliminar producto | Ingresar un ID existente y confirmar con S | Se confirma la eliminacion. |
| CP-07 | Cancelar eliminacion | Ingresar un ID y responder N | El producto permanece registrado. |
| CP-08 | Nombre vacio | Dejar el nombre vacio al registrar | El sistema solicita un nombre obligatorio. |
| CP-09 | Cantidad no numerica | Escribir letras en cantidad | El sistema solicita un numero entero valido. |
| CP-10 | Cantidad negativa | Ingresar -1 en cantidad | El sistema rechaza el valor y vuelve a solicitarlo. |
| CP-11 | Precio no numerico | Escribir letras en precio | El sistema solicita un valor numerico. |
| CP-12 | Precio negativo | Ingresar -100 en precio | El sistema rechaza el valor y vuelve a solicitarlo. |

**Importante:** las pruebas deben ejecutarse en el equipo del aprendiz y acompañarse de capturas reales de pantalla. Esta tabla es una guia para registrar los resultados obtenidos; no reemplaza la ejecucion de las pruebas.
