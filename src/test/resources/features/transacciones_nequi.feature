@Transacciones
Feature: Automatización de transacciones con Nequi
  Como un usuario de la API de Wompi
  Quiero realizar un pago utilizando el medio de pago Nequi
  Para validar la integración exitosa del servicio

  Background: Obtener aceptación de términos y condiciones
    Given que el "Analista" obtiene el token de aceptacion de Wompi

  @PagoExitosoNequi
  Scenario: Realizar una transacción de pago exitosa con Nequi
    When solicita la creacion de una transaccion con los siguientes datos:
      | amountInCents | currency | email            | phoneNumber | reference      |
      | 500000        | COP      | juana@example.com | 3001234467  | REF_harold_002  |
    Then el codigo de respuesta debe ser 201
    And el estado de la transaccion debe ser "PENDING"
    And la respuesta debe contener el ID de la transaccion 

  @PagoFallidoMontoMinimo
  Scenario: Intento de pago con un monto inferior al mínimo permitido
    When solicita la creacion de una transaccion con los siguientes datos:
      | amountInCents | currency | email            | phoneNumber | reference      |
      | 149999           | COP      | juan@example.com | 3001234567  | REF_LOW_VALUE  |
    Then el codigo de respuesta debe ser 422
    And el mensaje de error debe contener "El monto mínimo de una transacción es $1,500 exceptuando impuestos" en el campo "valid_amount_in_cents"

   
  @PagoFallidoEmailInvalido
  Scenario: Intento de pago con un correo electrónico inválido
    When solicita la creacion de una transaccion con los siguientes datos:
      | amountInCents | currency | email             | phoneNumber | reference        |
      | 500000        | COP      | juanexample.com   | 3001234567  | REF_INVALID_EMAIL|
    Then el codigo de respuesta debe ser 422
    And el mensaje de error debe contener "Email inválido" en el campo "customer_email"
  
  @PagoFallidoTelefonoInvalido
  Scenario: Intento de pago con un número de teléfono inválido
    When solicita la creacion de una transaccion con los siguientes datos:
      | amountInCents | currency | email            | phoneNumber  | reference         |
      | 500000        | COP      | juan@example.com | 30012345678910  | REF_INVALID_PHONE| 
    Then el codigo de respuesta debe ser 422
    And el mensaje de error debe contener "El tamaño no puede ser mayor que 10" en el campo "payment_method.messages.phone_number"
  
  @PagoFallidoMonedaInvalida
  Scenario: Intento de pago con una moneda no soportada
    When solicita la creacion de una transaccion con los siguientes datos:
      | amountInCents | currency | email            | phoneNumber | reference        |
      | 500000        | USD      | juan@example.com | 3001234567  | REF_INVALID_CURRENCY|
    Then el codigo de respuesta debe ser 422
    And el mensaje de error debe contener "Debe ser igual a COP" en el campo "currency"
