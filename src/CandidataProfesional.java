public class CandidataProfesional extends  Candidata{
    private String profesion;
    private  int aniosExperiencia;

    public CandidataProfesional(int id,String nombre,int edad,String distrito,double puntuacion,String profesion,int aniosExperiencia){
        super(id, nombre, edad, distrito, puntuacion);
        setProfesion(profesion);
        setAniosExperiencia(aniosExperiencia);
    }
    public String getProfesion() {return profesion;}
    public int getAniosExperiencia() {return aniosExperiencia;}

    public void setProfesion(String profesion) {
        if (profesion== null || profesion.trim().isEmpty()){
            throw new IllegalArgumentException("ERROR: NO SE PUEDE AGREGAR UNA UNIVERSIDAD VACIO.");
        }
        this.profesion = profesion;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia <= 0){
            throw new IllegalArgumentException("ERROR : NO SE PUEDE INGRESAR ANIOS DE EXPERIENCIA NEGATIVOS o 0. ");
        }
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("=== Candidata Profesional ===");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Distrito: " + getDistrito());
        System.out.println("Profesión: " + getProfesion());
        System.out.println("Años de experiencia: " + getAniosExperiencia());
        System.out.println("Puntaje Jurado: " + getPuntuacion());
    }
}
