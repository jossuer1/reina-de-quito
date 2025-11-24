public class CandidataEstudiante extends Candidata {
    private String universidad;
    private  String carrera;

    public CandidataEstudiante(int id,String nombre,int edad,String distrito,double puntuacion,String universidad,String carrera){
        super(id, nombre, edad, distrito, puntuacion);
        setCarrera(carrera);
        setUniversidad(universidad);
    }

    public String getUniversidad() {
        return universidad;
    }
    public String getCarrera() {
        return carrera;
    }

    public void setUniversidad(String universidad) {
        if (universidad == null || universidad.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: NO SE PUEDE AGREGAR UNA UNIVERSIDAD VACIO.");
        }
        this.universidad = universidad;
    }

    public void setCarrera(String carrera) {
        if (carrera == null || carrera.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: NO SE PUEDE AGREGAR UNA CARRERA VACIO.");
        }
        this.carrera = carrera;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("=== Candidata Estudiante ===");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Distrito: " + getDistrito());
        System.out.println("Universidad: " + getUniversidad());
        System.out.println("Carrera: " + getCarrera());
        System.out.println("Puntaje Jurado: " + getPuntuacion());
    }

}
