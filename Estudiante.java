public class Estudiante extends Persona implements MiembroUniversidad{

  private double promedio;
  private Carrera[] carrera;
  private Materia[] materia;
 
  private int cantidadC;
  private int cantidadM;

 public Estudiante(String nombre,String apellido,int edad,String dni,double promedio,int cantidadCarreras,int cantidadMaterias){

    super(nombre,apellido,edad,dni);
     this.promedio = promedio;
     carrera = new Carrera[cantidadCarreras];
     materia = new Materia[cantidadMaterias];
     cantidadC = 0;
     cantidadM = 0;
 }
     public boolean agregarCarrera(Carrera c) {
        if ( cantidadC < carrera.length) {
            carrera[cantidadC++] = c;
            return true;
        }
        return false;
    }

    public void agregarMateria(Materia m){
        
        if (cantidadM < materia.length) materia[cantidadM++] = m;
        else System.out.println("Capacidad maxima alcanzada.");
      
     }



 public void agregarCarrera(){
     if (cantidadC > carrera.length){
      cantidadC++;
     }
     else{
      System.out.println("La universidad no puede agregar mas carreras");
     }
 }

 public void agregarMateria(){
   if (cantidadM > materia.length) {
      cantidadM++;
   } else{
      System.out.println("La carrera no permite mas Materias");
   }
 }







  public double getPromedio() {
      return promedio;
  }

public void setPromedio(double promedio){
   this.promedio = promedio;
}
 public String obtenerRol(){
   return "Estudiante";
 }

 
    @Override
    public String obtenerInformacionCompleta() {
   
      String materiasTexto = "";
for (int i = 0; i < cantidadM; i++) {
    materiasTexto += materia[i].getNombre() + " ";
}
   String carrerasTexto = "";
for(int l = 0; l < cantidadC; l++){
  carrerasTexto += carrera[l].getNombre() + " ";
}
       return super.mostrarDatos() + 
      "Promedio:" + promedio + 
      "Carrera:"  + carrerasTexto + 
      "Materias" + materiasTexto;
}
  public static double calcularPromedioRecursivo(Materia[] materias, int i) {
        if (i == materias.length) return 0;
        return materias[i].getNota() + calcularPromedioRecursivo(materias, i + 1);
    }

    // Promedio iterativo
    public double calcularPromedioIterativo(int cantMaterias) {
        double suma = 0;
        for (int i = 0; i < cantMaterias; i++) suma += materia[i].getNota();
        return suma / cantMaterias;
    }

    

        @Override
    public String toString() {
        return obtenerInformacionCompleta();
    }

   




}