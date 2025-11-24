public   class Empleados {
    private String codigo;
    private String nombre;
    private String apellido;
    private String cargo;
    private double sueldoBase;

    public Empleados(String codigo, String nombre, String apellido, String cargo, double sueldoBase) {
        if(sueldoBase < 470 ) {
            throw new IllegalArgumentException("El sueldo no puede ser menos del basico");
        }
        if(codigo == null || codigo.isEmpty()) {
            throw new IllegalArgumentException("El codigo no puede ir vacio ");
        }
        if(nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ir vacio ");
        }
        if(apellido == null || apellido.isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede ir vacio ");
        }
        if(cargo == null || cargo.isEmpty()) {
            throw new IllegalArgumentException("El cargo no puede ir vacio ");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.sueldoBase = sueldoBase;
    }



    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }



    @Override
    public String toString() {
        return "Empleados{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", cargo='" + cargo + '\'' +
                ", sueldoBase=" + sueldoBase +
                '}';
    }
}
