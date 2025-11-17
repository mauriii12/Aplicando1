public class Carrera {
    
    private String nombre;
    private String codigo;
    private Materia[] materias;
    private Estudiante[] estudiantes;
    private int cantidadM;
    private int cantidadE;


     public Carrera(String nombre,String codigo,int cantidadMaterias,int cantidadEstudiantes){
        this.nombre = nombre;
        this.codigo = codigo;
        materias = new Materia[cantidadMaterias];
        estudiantes = new Estudiante[cantidadEstudiantes];
        cantidadM = 0;
        cantidadE = 0;
     }
     public void agregarMateria(Materia m){
        
        if (cantidadM < materias.length) materias[cantidadM++] = m;
        else System.out.println("Capacidad maxima alcanzada.");
      
     }

     public void agregarEstudiante(Estudiante s){
        if(cantidadE < estudiantes.length) estudiantes[cantidadE++] = s;
        else System.out.println("Capacidad maxima alcanzada");
     }

 
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
}
