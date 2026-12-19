Feature: Inicio de sesión en CiberEnvíos

  @login
  Scenario: Iniciar sesión correctamente
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "ana" y la clave "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  @login
  Scenario: Validar usuario vacío
    Given que Ana abre CiberEnvíos
    When envía el formulario con el usuario vacío
    Then debería ver el error de usuario "El usuario es obligatorio"

  @login
  Scenario: Validar contraseña vacía
    Given que Ana abre CiberEnvíos
    When envía el formulario con la contraseña vacía
    Then debería ver el error de contraseña "La contraseña es obligatoria"

  @login
  Scenario: Validar contraseña incorrecta
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "ana" y la clave "Incorrecta123"
    Then debería ver el error de credenciales "Credenciales inválidas"