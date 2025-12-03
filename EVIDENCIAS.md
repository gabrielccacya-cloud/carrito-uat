Este documento contiene los resultados de las pruebas, los escenarios validados y la reflexión final solicitada en el laboratorio.

---

## 1. Resultados de ejecución de pruebas (mvn test)

Las pruebas fueron ejecutadas usando:

mvn test

PS E:\carrito-uat-java\carrito-uat> mvn test
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::staticFieldBase has been called by com.google.inject.internal.aop.HiddenClassDefiner (file:/E:/apache-maven-3.9.11/lib/guice-5.1.0-classes.jar)
WARNING: Please consider reporting this to the maintainers of class com.google.inject.internal.aop.HiddenClassDefiner
WARNING: sun.misc.Unsafe::staticFieldBase will be removed in a future release
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------------< com.ejemplo:carrito-uat >-----------------------
[INFO] Building carrito-uat 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ carrito-uat ---
[WARNING] Using platform encoding (UTF-8 actually) to copy filtered resources, i.e. build is platform dependent!
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ carrito-uat ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ carrito-uat ---
[WARNING] Using platform encoding (UTF-8 actually) to copy filtered resources, i.e. build is platform dependent!
[INFO] skip non existing resourceDirectory E:\carrito-uat-java\carrito-uat\src\test\resources
[INFO] 
[INFO]
[INFO] --- resources:3.3.1:testResources (default-testResources) @ carrito-uat ---
[WARNING] Using platform encoding (UTF-8 actually) to copy filtered resources, i.e. build is platform dependent!
[INFO] skip non existing resourceDirectory E:\carrito-uat-java\carrito-uat\src\test\resources
[INFO]
[INFO] --- resources:3.3.1:testResources (default-testResources) @ carrito-uat ---
[WARNING] Using platform encoding (UTF-8 actually) to copy filtered resources, i.e. build is platform dependent!
[INFO] skip non existing resourceDirectory E:\carrito-uat-java\carrito-uat\src\test\resources
[INFO]
[WARNING] Using platform encoding (UTF-8 actually) to copy filtered resources, i.e. build is platform dependent!
[INFO] skip non existing resourceDirectory E:\carrito-uat-java\carrito-uat\src\test\resources
[INFO]
[INFO] skip non existing resourceDirectory E:\carrito-uat-java\carrito-uat\src\test\resources
[INFO]
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ carrito-uat ---
[INFO]
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ carrito-uat ---
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ carrito-uat ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] Nothing to compile - all classes are up to date.
[INFO]
[INFO] --- surefire:3.0.0-M9:test (default-test) @ carrito-uat ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO]
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.model.ShoppingCartTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.model.ShoppingCartTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.model.ShoppingCartTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO] -------------------------------------------------------
[INFO] Running com.example.model.ShoppingCartTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO]
[INFO] Results:
[INFO] Running com.example.model.ShoppingCartTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO]
[INFO] Results:
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.065 s - in com.example.model.ShoppingCartTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Results:
[INFO]
[INFO]
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.848 s
[INFO] Finished at: 2025-12-03T11:35:01-05:00
[INFO] ------------------------------------------------------------------------

Todas las pruebas se ejecutaron correctamente sin fallos.


## 2. Resultados detallados de los casos de prueba

| ID   |           Caso probado          |Resultado|                     Observación                      |
|------|---------------------------------|---------|------------------------------------------------------|
| CA01 | Ver resumen del carrito         |  Pasó | Se muestran productos, cantidades, subtotales y total. |
| CA02 | Cálculo del total del carrito   |  Pasó | Se suman correctamente los subtotales.                 |
| CA03 | Vaciar carrito                  |  Pasó | Carrito queda vacío y total en 0.                      |
| CA04 | Cantidad inválida al agregar    |  Pasó | Se lanza excepción por cantidad ≤ 0.                   |
| CA05 | Cantidad inválida al actualizar |  Pasó | Se lanza excepción por cantidad negativa.              |

No se registraron fallas durante la ejecución de los casos de prueba.

---

## 3. Reflexión final

Durante este laboratorio aprendimos la importancia de las pruebas de aceptación del usuario (UAT) para asegurar que el sistema realmente cumpla las expectativas del usuario final. A diferencia de las pruebas unitarias, que validan funciones pequeñas del código, las UAT evalúan flujos completos y comportamientos reales de uso. Trabajar con historias de usuario y criterios Dado–Cuando–Entonces nos permitió traducir requisitos funcionales en casos verificables. También comprendimos que si estas funcionalidades fallaran en producción, el usuario no podría gestionar su carrito correctamente, afectando la experiencia y la confianza en el sistema. Ejecutar estas pruebas antes de desplegar garantiza un software más estable, usable y alineado con las necesidades reales del usuario.

---

# ✔ Documento completo y listo para entregar.
