public class Universidad  {
    private String nombre;
    private String direccion;
    private MiembroUniversidad[] miembros;
    private int cantidad;

    public Universidad(String nombre,String direccion,int cantidadMiembros){
        this.nombre = nombre;
        this.direccion = direccion;
        miembros = new MiembroUniversidad[cantidadMiembros];
        cantidad = 0;
    
    }
    


    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
    
   
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }

      public void agregarMiembro(MiembroUniversidad m) {
        if (cantidad < miembros.length) miembros[cantidad++] = m;
        else System.out.println("Capacidad máxima alcanzada.");
    }

    public void listarMiembros(){
        for(int i = 0; i < cantidad;i++){
            System.out.println(miembros[i]);
        }
    }
    public MiembroUniversidad buscarPorRol(String rol) {
    System.out.println("Buscando miembros con el rol: " + rol);
    boolean encontrado = false;

    for (int i = 0; i < cantidad; i++) {
        if (miembros[i].obtenerRol().equalsIgnoreCase(rol)) {
            System.out.println(miembros[i].obtenerInformacionCompleta());
            encontrado = true;
        }
    }

    if (!encontrado) {
        System.out.println("No se encontraron miembros con el rol: " + rol);
    }

    return null; 
}


   public Estudiante[] ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
    int n = estudiantes.length;

    for (int i = 0; i < n - 1; i++) {
        int indiceMinimo = i;

        
        for (int j = i + 1; j < n; j++) {
            if (estudiantes[j].getApellido().compareTo(estudiantes[indiceMinimo].getApellido()) < 0) {
                indiceMinimo = j;
            }
        }

     
        if (indiceMinimo != i) {
            Estudiante temp = estudiantes[i];
            estudiantes[i] = estudiantes[indiceMinimo];
            estudiantes[indiceMinimo] = temp;
        }
    }

    return estudiantes;
}

public Estudiante[] obtenerEstudiantes() {
    int contador = 0;

   
    for (int i = 0; i < cantidad; i++) {
        if (miembros[i] instanceof Estudiante)
            contador++;
    }

    Estudiante[] estudiantes = new Estudiante[contador];
    int index = 0;

 
    for (int i = 0; i < cantidad; i++) {
        if (miembros[i] instanceof Estudiante)
            estudiantes[index++] = (Estudiante) miembros[i];
    }

    return estudiantes;
}



public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {

    if (indice == estudiantes.length) {
        return 0;
    }

    int suma = 0;

    Estudiante e = estudiantes[indice];

    if (e != null) {
        for (int i = 0; i < e.cantidadC; i++) {
            if (e.carrera[i].getNombre().equalsIgnoreCase(carrera)) {
                suma = 1;
                break;
            }
        }
    }

    return suma + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
}



public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
    int contador = 0;

    for (Estudiante e : estudiantes) {
        if (e != null) {
            for (int i = 0; i < e.cantidadC; i++) {
                if (e.carrera[i].getNombre().equalsIgnoreCase(carrera)) {
                    contador++;
                    break;
                }
            }
        }
    }
    return contador;
}



public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {

    if (indice == estudiantes.length) {
        return null;
    }

    if (estudiantes[indice] != null && estudiantes[indice].getDni().equals(documento)) {
        return estudiantes[indice];
    }

    return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);
}


public Estudiante buscarEstudianteRecursivo(String dni) {
    Estudiante[] est = obtenerEstudiantes();
    return buscarEstudianteRecursivo(est, dni, 0);
}



public Estudiante buscarEstudianteIterativo(String dni) {
    Estudiante[] est = obtenerEstudiantes();

    for (Estudiante e : est) {
        if (e.getDni().equals(dni)) {
            return e;
        }
    }
    return null;
}



    
}
