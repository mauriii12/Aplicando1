public class Profesor extends Persona implements MiembroUniversidad {

    private String especialidad;
    private Materia[] materiasAsignadas;
    private String anoIngreso;
    private int cantidadM;

    public Profesor(String nombre, String apellido, int edad, String dni, String especialidad, String anoIngreso,
            int cantidadM) {

        super(nombre, apellido, edad, dni);
        this.especialidad = especialidad;
        materiasAsignadas = new Materia[5];
        this.anoIngreso = anoIngreso;
        cantidadM = 0;

    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getAnoIngreso() {
        return anoIngreso;
    }

    public void setAnoIngreso(String anoIngreso) {
        this.anoIngreso = anoIngreso;
    }

    public boolean agregarCarrera(Materia m) {
        if (cantidadM < 5) {
            materiasAsignadas[cantidadM++] = m;
            return true;
        }
        return false;
    }

    @Override
    public String obtenerRol() {

        return "Profesor";
    }

    public String obtenerInformacionCompleta(int i) {
          
        if (materiasAsignadas[i] != null) {
            
             toString();
            }
        return "no encontrado";
        }
    
        
         


    @Override
    public String toString() {
        String AsignadasTexto = "";
        
    
            for (int i = 0; i < 5; i++) {
                AsignadasTexto += materiasAsignadas[i].getNombre() + "";
                return super.mostrarDatos() +
                    "Especialidad:" + especialidad +
                    "Materias Asignadas:" + AsignadasTexto +
                    "Ano ingreso:" + anoIngreso; 
        }
            return "mostradas";
    }

    @Override
    public String obtenerInformacionCompleta() {
       return toString();
    }

   
  

   

}
