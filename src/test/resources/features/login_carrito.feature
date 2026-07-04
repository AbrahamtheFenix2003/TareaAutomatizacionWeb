Feature: Flujo de compra - login, seleccion y carrito
  @LoginCarrito
  Scenario Outline: Compra completa de un producto
    Given el usuario esta en la pagina de inicio
    When inicia sesion con usuario "<username>" y contrasenia "<password>"
    And selecciona el producto "<producto>"
    And agrega el producto al carrito
    Then visualiza el carrito con el producto "<producto>"
    Examples:
      | username    | password | producto            |
      | usuarioqwer | pass123  | Samsung galaxy s7 |