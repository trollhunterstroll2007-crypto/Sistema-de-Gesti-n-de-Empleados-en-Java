# Sistema de Gestión de Empleados (Java Swing)

Este es el proyecto para la actividad evaluativa de POO. Consiste en una aplicación de escritorio para registrar empleados (Por hora, Temporales y Permanentes) y calcular sus sueldos.

# Cómo lo ejecuto en mi computadora
1. Abrí el proyecto en Visual Studio Code.
2. Para compilar desde la terminal, usé: `javac -d bin -sourcepath src src\app\Main.java`
3. Para arrancar el programa, ejecuté: `java -cp bin app.Main`
4. *(Opcional)* También se puede lanzar abriendo `Main.java` y dándole al botón de "Run" de VSCode.

# Detalles de implementación
- Usé un arreglo estático (`Empleado[] lista`) como pedía la asignación, limitado a 100 registros.
- La interfaz tiene un tema oscuro personalizado (modifiqué los colores de los JOptionPane con `UIManager`).
- Las validaciones de cédulas duplicadas y fechas se hacen antes de instanciar los objetos.