** Preguntas de reflexión **

1. ¿Qué responsabilidades asignaste a cada objeto?
Cada objeto tiene sus propios atributos y métodos, por ejemplo, la clase Paquete conoce su id, su peso, destinatario, su estado, y puede cambiar su estado a través de la implementación de los propios métodos. 
Envio puede administrar su lista de paquetes, controlar el máximo de paquetes mediante el método agregarPaquete(). También los métodos implementados permiten avisar si el envío inicia o finaliza y calcular su propio costo.
App contiene la función principal que permite crear los objetos, conectar las clases entre sí y registrar los envíos diarios y el resumen final.
2. ¿Qué decisiones te resultaron difíciles?
Lo que más me cuesta es definir el encapsulamiento de los atributos y métodos, decidir si colocarlos public, private o protected me resulta un poco confuso al momento de crear los métodos o atributos. Reconozco qué define cada tipo de encapsulamiento, pero me cuesta entender en qué momento usar uno u otro.
3. ¿Qué métodos decidiste hacer privados y por qué?
El único método que hice privado fue calcularCostoPorKilo() en la clase EnvioInternacional, y lo aclaré en como nota para no olvidarme, que como solo es para calcular el costo que utiliza solo esta clase, no es necesario que las otras accedan a este, ya que no lo van a utilizar.
4. ¿Qué setters evitaste implementar y por qué?
En general no implementé setters, para que los cambios se puedan implementar directamente desde los métodos de cada clase, y no sea necesario setear los datos.
5. ¿Qué código tuviste que cambiar al incorporar herencia?
Cuando implementé la herencia cambié el tipo de clase de Envio y la declaré como abstracta ya que no iba a ser necesaria para instanciar objetos, sino que estos se iban a crear mediante sus clases hijas.
Al crear las subclases o clases hijas, a cada una debía crearle sus propias responsabilidades, como la sobreescritura del método para el cálculo del envío propio de cada tipo de envío.