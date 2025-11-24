public class EmpleadosTiempoCompleto extends Empleados {
    private double bonoAdicional;

    public EmpleadosTiempoCompleto(String codigo, String nombre, String apellido, String cargo, double sueldoBase, double bonoAdicional) {
        super(codigo, nombre, apellido, cargo, sueldoBase);
        this.bonoAdicional = bonoAdicional;
    }

    public static EmpleadosTiempoCompleto crear(String codigo, String nombre, String apellido, String cargo, double sueldoBase, double bonoAdicional ) {
        return new EmpleadosTiempoCompleto(codigo, nombre, apellido, cargo, sueldoBase,bonoAdicional);
    }

    public double getBonoAdicional() {
        return bonoAdicional;
    }

    public void setBonoAdicional(double bonoAdicional) {
        this.bonoAdicional = bonoAdicional;
    }

   public double sueldoFinal(){
        return getSueldoBase() + getBonoAdicional();
   }



    public void mostrarInformacionTC() {
        System.out.println("OPCION 1: Regitrar empleado tiempo completo");
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Nombre: " + getNombre()+ " " + getApellido());
        System.out.println("Cargo: " + getCargo());
        System.out.println("Sueldo Base: " + getSueldoBase());
        System.out.println("Bono Adicional: " + getBonoAdicional());
        System.out.println("Empleado tiempom compelto registrado exitosamente");
    }

    @Override
    public String toString() {
        return "Empleado Tiempo Completo{" +
                "codigo='" + getCodigo() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", cargo='" + getCargo() + '\'' +
                ", sueldoBase=" + getSueldoBase() +
                ", sueldoIncluidoBonos=" + getSueldoBase()+
                '}';
    }
}
