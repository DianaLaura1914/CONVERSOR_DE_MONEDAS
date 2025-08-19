Conversor de Monedas en Java

Este proyecto es un conversor de monedas básico, desarrollado en Java con un enfoque en la programación orientada a objetos. La aplicación utiliza la API de ExchangeRate-API para acceder a tasas de cambio en tiempo real.

Funcionalidades

- Permite la conversión entre diversas monedas.
- Integra la API ExchangeRate-API para obtener tasas de cambio actualizadas.
- Está diseñado siguiendo principios de programación orientada a objetos.

Requisitos

- Java 8 o versiones posteriores.
- Conexión a Internet para acceder a la API.
- Una clave de API de ExchangeRate-API (puedes registrarte en [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener una clave gratuita).

Instrucciones de Instalación

1. Clona este repositorio en tu máquina local:

  bash
   git clone https://github.com/Abraham1403/ConversorMonedas.git
  

2. Accede al directorio del proyecto:
bash
   cd conversor-monedas-java
  
3. Abre el proyecto en tu entorno de desarrollo integrado (IDE) preferido, como Eclipse o IntelliJ.

4. Asegúrate de reemplazar `YOUR_API_KEY` en la clase `Conversor` con tu clave de API de ExchangeRate-API.

 Uso

1. Compila y ejecuta la clase `Main`.

2. La aplicación realizará la conversión de una cantidad de una moneda a otra. Por defecto, convierte 100 Euros a Dólares.

3. Puedes modificar el código en la clase `Main` para realizar otras conversiones, cambiando las instancias de `Moneda` y la cantidad a convertir.

Contribuciones

Las contribuciones son bienvenidas. Si deseas mejorar la aplicación, sigue estos pasos:

1. Realiza un fork del repositorio.
2. Crea una nueva rama con el comando: `git checkout -b feature/nueva-caracteristica`.
3. Realiza tus cambios y guarda un commit con: `git commit -m 'Añadir nueva característica'`.
4. Sube la rama a tu repositorio con: `git push origin feature/nueva-caracteristica`.
5. Abre una solicitud de extracción para que tus cambios sean revisados.