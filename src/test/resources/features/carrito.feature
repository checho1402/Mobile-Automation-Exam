#language: es
@carrito
Característica: Validar funcionalidad del carrito de compras
  Como usuario de la aplicación
  Quiero agregar productos al carrito
  Para realizar mis compras correctamente

  Antecedentes:
    Dado estoy en la aplicación de SauceLabs
    Y valido que carguen correctamente los productos en la galeria

  @carrito_agregar

  Esquema del escenario: Caso 01 - Agregar producto al carrito
    Cuando agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Entonces valido el carrito de compra actualice correctamente <UNIDADES> productos

    Ejemplos:
      | PRODUCTO                        | UNIDADES |
      | Sauce Labs Backpack     | 1                   |
      | Sauce Labs Bolt - T-Shirt | 1                   |
      | Sauce Labs Bike Light     | 2                   |


