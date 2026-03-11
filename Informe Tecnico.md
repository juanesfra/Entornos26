# Informe Técnico de Incidencia - BuggyWebApp

## 1. Descripción del problema
[cite_start]El formulario permite procesar el registro de usuarios aunque los campos de nombre y email estén vacíos[cite: 24, 104].

## 2. Cómo se reproduce
[cite_start]Al ejecutar MainApp y enviar strings vacíos ("") al método createUser, el programa continúa la ejecución sin lanzar errores ni validar los datos[cite: 105].

## 3. Análisis técnico
Usando el Debugger, se ha verificado que en `UserController.java`, el método `createUser` recibe parámetros con valor `""`. [cite_start]El flujo de ejecución no se detiene y llama directamente a `userService.addUser()`, procesando datos inválidos[cite: 106].

## 4. Causa raíz
[cite_start]Ausencia de una estructura de control (if) que valide si el contenido de los campos es nulo o está vacío antes de procesar el registro[cite: 107].

## 5. Propuesta de solución
[cite_start]Incorporar una validación de seguridad mediante un bloque `if` utilizando `.trim().isEmpty()` para bloquear el proceso si los datos no son válidos[cite: 108].