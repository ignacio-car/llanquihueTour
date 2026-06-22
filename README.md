# LlanquihueTourApp

## Descripción

Este proyecto corresponde a una aplicación desarrollada en Java que permite gestionar información de empleados de la agencia de turismo “Llanquihue Tour”.

El sistema fue diseñado aplicando principios de programación orientada a objetos, organizando el código en diferentes paquetes según su funcionalidad, y utilizando estructuras dinámicas para almacenar la información.

Los datos de los empleados se cargan desde un archivo externo (.txt), lo que permite simular un sistema más realista y flexible.

---

## Funcionalidades principales

- Carga de empleados desde archivo externo (.txt)
- Almacenamiento de datos en una colección (ArrayList)
- Visualización de todos los empleados
- Búsqueda de empleados por cargo o especialidad
- Conteo total de personal registrado
- Validación de datos y manejo de errores

---

## Estructura del proyecto

El proyecto se organiza en los siguientes paquetes:

- **model**: contiene las clases principales del sistema
  - Empleado
  - Direccion

- **data**: encargado de la lectura de datos desde archivo
  - Gestorempleados

- **ui**: contiene la ejecución del programa y la interacción con el usuario
  - Main

---

## Tecnologías utilizadas

- Java
- IntelliJ IDEA
- Lectura de archivos con BufferedReader
- Colecciones (ArrayList)

---

## Cómo ejecutar el programa

1. descargar el repositorio
2. Abrir el proyecto en IntelliJ IDEA
3. Verificar que el archivo `empleados.txt` esté en la carpeta `resources`
4. Ejecutar la clase `Main`

---

## Formato del archivo de datos

El archivo `empleados.txt` debe contener los datos separados por comas, en el siguiente orden:

Nombre,RUT,Correo,Telefono,Calle,Numero,Ciudad,Region,Cargo,añosDeExperiencia

Ejemplo:

Juan Perez,12345678-9,correo@email.com,987654321,Calle 1,123,Santiago,Metropolitana,Guia turistico,5

---

## Autor

Ignacio Carvacho
