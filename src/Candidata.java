public abstract class Candidata {
    private int id;
    private String nombre;
    private  int edad;
    private String distrito;
    private  double puntuacion;

    public Candidata(int id,String nombre,int edad,String distrito,double puntuacion){
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setDistrito(distrito);
        setPuntuacion(puntuacion);
    }

    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public String getDistrito() {
        return distrito;
    }
    public double getPuntuacion() {
        return puntuacion;
    }

    public void setId(int id) {
        if (id <= 0){
            throw new IllegalArgumentException("error: solo se puede ingresar numeros mayores a 0");
        }
        this.id = id;
    }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: NO SE PUEDE AGREGAR UN NOMBRE VACIO.");
        }
        this.nombre = nombre;
    }
    public void setEdad(int edad) {
        if (edad <= 16){
            throw new IllegalArgumentException("ERROR : NO SE PUEDE INGRESAR EDADES MENORES A 16. ");
        }
        this.edad = edad;
    }
    public void setDistrito(String distrito) {
        if (distrito == null || distrito.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: NO SE PUEDE AGREGAR UN DISTRITO VACIO.");
        }
        this.distrito = distrito;
    }
    public void setPuntuacion(double puntuacion) {
        if (puntuacion <= 0){
            throw new IllegalArgumentException("ERROR : NO SE PUEDE INGRESAR PUNTUACIONES MENORES A 0. ");
        }
        this.puntuacion = puntuacion;
    }

    public abstract void mostrarDetalles();

}
