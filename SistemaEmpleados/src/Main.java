import org.w3c.dom.ls.LSOutput;
import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//corrige esto porfa q se vea el menu y q escogiendo hago lo q dependa del caso
        Scanner sc = new Scanner(System.in);

        TechESFOT list = new TechESFOT();




        switch ("==MENU DE EMPLEADOS==")
        {

            case "1. Registrar empleado tiempo completo":{

                System.out.println("Ingrese el codigo del empleado");
                String codigo = sc.nextLine();

                System.out.println("Ingrese el nombre del Empleado");
                String nombre = sc.nextLine();

                System.out.println("Ingrese el apellido del Empleado");
                String apellido = sc.nextLine();

                System.out.println("Ingrese el cargo del empleado");
                String cargo = sc.nextLine();

                System.out.println("Ingrese el sueldo del empleado");
                double sueldoBase = sc.nextDouble();

                System.out.println("Ingrese el bono del empleado");
                double bonoAdicional = sc.nextDouble();

                EmpleadosTiempoCompleto emT = EmpleadosTiempoCompleto.crear(codigo, nombre, apellido,cargo, sueldoBase, bonoAdicional);
                emT.mostrarInformacionTC();
                list.agregarEmpleados(emT);

                break;}

            case "2. Registrar empleado medio tiempo":

                System.out.println("Ingrese el codigo del empleado");
                String codigo = sc.nextLine();

                System.out.println("Ingrese el nombre del Empleado");
                String nombre = sc.nextLine();

                System.out.println("Ingrese el apellido del Empleado");
                String apellido = sc.nextLine();

                System.out.println("Ingrese el cargo del empleado");
                String cargo = sc.nextLine();

                System.out.println("Ingrese el sueldo del empleado");
                double sueldoBase = sc.nextDouble();

                System.out.println("Ingrese las horas extras del empleado");
                int horasExtras = sc.nextInt();

                System.out.println("Pago por hora extras: " );
                int pagoHE = sc.nextInt();

                EmpleadosMedioTiempo eMT = EmpleadosMedioTiempo.crear(codigo, nombre, apellido, cargo, sueldoBase, horasExtras, pagoHE);
                eMT.mostrarInformacionMT();
                list.agregarEmpleados(eMT);

                break;

            case "3. Mostrar empleados registrados":{
                System.out.println("Mostrar empledos registrados");
                break;
            }

            case "4. Mostrar Estadísticas.":{
                System.out.println("Mostrar Estadisticas");
                //El empleado con mayor sueldo es: Shekina Chango
                //El promedio salarial entre todos los empleados es:  $575.00
            }

            case "5. Salir":{
                System.out.println("Salir del programa");
                System.exit(0);
            }



        }



    }
}