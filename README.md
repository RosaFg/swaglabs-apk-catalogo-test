# Swag Labs: pruebas del catálogo

Pruebas automatizadas del catálogo de la app Android de demostración **Swag Labs** (Sauce Labs), escritas en Gherkin en español.

**Tecnologías:** Java 17 · Appium 3 (UiAutomator2) · Selenium 4 · Cucumber 7 · JUnit 5 · Maven

**Última ejecución local:** 4 pruebas, 0 fallos, en un emulador Pixel 8 Pro.

## Qué se prueba

| Caso | Resultado esperado |
|---|---|
| Ordenar de Z a A | Primero, Test.allTheThings() T-Shirt (Red), $15.99 |
| Ordenar de menor a mayor precio | Primero, Sauce Labs Onesie, $7.99 |
| Ordenar de mayor a menor precio | Primero, Sauce Labs Fleece Jacket, $49.99 |
| Abrir un producto y volver | Nombre y precio correctos, y regreso al catálogo |

## Capturas

| Orden Z a A | Menor precio primero | Mayor precio primero |
|:---:|:---:|:---:|
| <img src="docs/capturas/orden-z-a.png" width="220" alt="Catálogo ordenado de Z a A"> | <img src="docs/capturas/precio-menor-a-mayor.png" width="220" alt="Catálogo del menor al mayor precio"> | <img src="docs/capturas/precio-mayor-a-menor.png" width="220" alt="Catálogo del mayor al menor precio"> |

## Cómo ejecutarlo

Necesitas JDK 17, Maven, Node.js, Android SDK, las variables `JAVA_HOME` y `ANDROID_HOME`, y un emulador con Swag Labs instalada. El APK no está incluido.

1. Instala Appium (solo la primera vez):

   ```powershell
   npm install -g appium
   appium driver install uiautomator2
   ```

2. Inicia `appium` y deja esa terminal abierta.
3. En otra terminal, ejecuta `mvn test`, o abre `RunCucumberTest` en IntelliJ.
4. Abre el reporte: `target/cucumber-report.html`.

Para usar otro dispositivo, cambia `device.name` en `src/test/resources/config.properties`.
