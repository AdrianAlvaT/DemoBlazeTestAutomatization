@HU02-CompraExitosa
Feature: Compra en DemoBlaze
  Como usuario
  Quiero realizar una compra en DemoBlaze
  Para validar que el flujo de compra sea exitoso

  @IniciarSesion
  Scenario: Iniciar sesión en DemoBlaze
    Given el actor ingresa a la página web de Demon Blaze

  @ESC05 @HappyPath @CompraExitosa
  Scenario: Validar compra exitosa
    Given que el usuario inicia sesión en DemoBlaze
    When selecciona un producto y lo agrega al carrito
    And realiza la orden de compra llenando el formulario
    Then debería ver el mensaje de confirmación "Thank you for your purchase!"
    And el carrito debería estar vacío