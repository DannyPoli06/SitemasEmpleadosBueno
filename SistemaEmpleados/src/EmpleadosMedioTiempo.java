public class EmpleadosMedioTiempo extends Empleados {
    private int horasExtras;
    private int pagoHE;

    public EmpleadosMedioTiempo(String codigo, String nombre, String apellido, String cargo, double sueldoBase, int horasExtras, int pagoHE) {
        super(codigo, nombre, apellido, cargo, sueldoBase);
        this.horasExtras = horasExtras;
        this.pagoHE = pagoHE;
    }

    public static EmpleadosMedioTiempo crear(String codigo, String nombre, String apellido, String cargo, double sueldoBase, int horasExtras, int pagoHE ) {
        return new EmpleadosMedioTiempo(codigo, nombre, apellido, cargo, sueldoBase, horasExtras, pagoHE);
    }

    public int getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(int horasExtras) {
        this.horasExtras = horasExtras;
    }

    public int getPagoHE() {
        return pagoHE;
    }

    public void setPagoHE(int pagoHE) {
        this.pagoHE = pagoHE;
    }

    public double sueldoConHorasExtras() {
        return  getSueldoBase() + (horasExtras * 5);
    }


    public void mostrarInformacionMT() {
        System.out.println("OPCION 2: Regitrar empleado medio tiempo");
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Nombre: " + getNombre() + " " + getApellido());
        System.out.println("Horas Extras: " + horasExtras);
        System.out.println("Pago por hora: "+ pagoHE );
        System.out.println("Empleado medio tiempo registrado exitosamente");
    }

    @Override
    public String toString() {
        return "Empleados con Medipo Tiempo{" +
                "codigo='" + getCodigo() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", cargo='" + getCargo() + '\'' +
                ", sueldoBase=" + getSueldoBase() +
                ", Horas extras hechas =" + horasExtras +
                ", sueldo Incluyendo las horas extras=" + sueldoConHorasExtras() +
                '}';
    }
}
