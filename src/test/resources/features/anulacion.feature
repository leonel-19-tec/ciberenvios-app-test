@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anular un envío registrado
    When registra un envío con los siguientes datos
      | destino      | Cusco              |
      | peso         | 2.3                |
      | servicio     | Exprés             |
      | destinatario | Pedro Salas        |
      | dni          | 45678912           |
      | celular      | 987654321          |
      | entrega      | Entrega a domicilio|
      | direccion    | Av. El Sol 315     |
      | cupon        | ENVIO10            |
      | pago         | Yape               |
    And rastrea el envío con el código recibido
    And guarda el estado actual del envío
    Then el estado inicial debería ser "Registrado"
    When intenta anular el envío
    And confirma la anulación
    Then el envío debería estar "Anulado"

  Scenario Outline: Validar la anulación de envíos
    When rastrea el envío "<codigo>"
    And guarda el estado actual del envío
    And intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el estado del envío debería mantenerse igual

    Examples:
      | codigo      | mensaje                                      |
      | ENV-204518  | Solo se puede anular un envío registrado    |
      | ENV-198342  | Solo se puede anular un envío registrado    |
      | ENV-201877  | El envío ya está anulado                    |