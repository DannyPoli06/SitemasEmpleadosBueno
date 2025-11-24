import java.util.ArrayList;
import java.util.Collection;

public class TechESFOT {
    private ArrayList<Empleados> empleados;

    public TechESFOT(ArrayList<Empleados> empleados) {
        this.empleados = empleados;
    }

    public TechESFOT() {
        this.empleados = new ArrayList<>();
    }

    public ArrayList<Empleados> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ArrayList<Empleados> empleados) {
        this.empleados = empleados;
    }

    public void agregarEmpleados(Empleados empleado) {
        if(empleado == null ) {
            throw new IllegalArgumentException("El empleado no puede estar vacio");
        }
    this.empleados.add(empleado);
    }

    public Empleados obtenerEmpleado(int indice) throws ListVaciaException {
        if(empleados.isEmpty()) {
            throw new ListVaciaException("El empleado no existe");
        }
        if(indice < 0 || indice >= empleados.size()) {
            throw new ListVaciaException("El indice del empleado no existe");
        }

        return empleados.get(indice);
    }

    public void mostrarEmpleadosRegistrados() {
        System.out.println("===Empleados===");
        for (int i = 0; i < empleados.size(); i++) {
            System.out.println("Nombre: " + empleados.get(i).getNombre());
        }
        System.out.println("=====================\n");
    }

    public int cantidadEmpleadosRegistrados(){
        return empleados.size();
    }



}
