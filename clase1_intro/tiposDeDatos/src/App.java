import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
       
        //Declarar variables
        int edad;
        double salario;
        float promedio;
        char sexo;
        boolean estado;
        String nombre;

        // Entrada de datos por ventana emergente
        nombre = JOptionPane.showInputDialog("Digite el nombre del estudiante: ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Digite la edad del estudiante: "));
        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite el salario: "));
        promedio = Float.parseFloat(JOptionPane.showInputDialog("Digite el promedio: "));
        sexo = JOptionPane.showInputDialog("Digite el sexo: ").charAt(0);
        estado = Boolean.parseBoolean(JOptionPane.showInputDialog("Digite el estado: "));


        // Salida de datos ventana emergente
        JOptionPane.showMessageDialog(null,"Nombre: " + nombre + "\nEdad: " + edad + "\nSalario: " + salario + "\nPromedio: " + promedio + "\nSexo: " + sexo + "\nEstado: " + estado );

        // Entrada de datos por consola
        // Scanner entrada = new Scanner(System.in);

        // System.out.print("Digite el nombre del estudiante: ");
        // nombre = entrada.nextLine();
        // System.out.print("Digite la edad: ");
        // edad = entrada.nextInt();
        // System.out.print("Digite el salario: ");
        // salario = entrada.nextDouble();
        // System.out.print("Digite el sexo: ");
        // sexo = entrada.next().charAt(0);
        // System.out.print("Digite el estado del estudiante: ");
        // estado = entrada.nextBoolean();

        // Salida de datos consola

        // System.out.println("El nombre del estudiante es: " + nombre);
        // System.out.println("La edad del estudiante es: " + edad);
        // System.out.println("El salario del estudiante es: " + salario);
        // System.out.println("El sexo del estudiante es: " + sexo);
        // System.out.println("El estado del estudiante es: " + estado);

    }
}
