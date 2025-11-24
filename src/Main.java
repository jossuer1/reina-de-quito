import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Candidata> lista = new ArrayList<>();

        int op = 0;

        do {
            System.out.println("\n=== REINA DE QUITO ===");
            System.out.println("1. Registrar candidata");
            System.out.println("2. Listar todas");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Votar");
            System.out.println("5. Mostrar ganadora");
            System.out.println("6. Salir");
            System.out.println("7. Editar datos de candidata");
            System.out.println("8. Eliminar candidata");
            System.out.print("Opción: ");
            op = input.nextInt();
            input.nextLine();

            switch (op) {

                // =====================================================
                // 1. REGISTRAR CANDIDATA
                // =====================================================
                case 1:
                    try {
                        System.out.println("\n=== Registrar Candidata ===");
                        System.out.println("1. Candidata Estudiante");
                        System.out.println("2. Candidata Profesional");
                        System.out.print("Elija tipo: ");
                        int tipo = input.nextInt();
                        input.nextLine();

                        System.out.print("ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = input.nextLine();

                        System.out.print("Edad: ");
                        int edad = input.nextInt();
                        input.nextLine();

                        System.out.print("Distrito: ");
                        String distrito = input.nextLine();

                        System.out.print("Puntaje del jurado: ");
                        double puntuacion = input.nextDouble();
                        input.nextLine();

                        if (tipo == 1) {
                            System.out.print("Universidad: ");
                            String universidad = input.nextLine();

                            System.out.print("Carrera: ");
                            String carrera = input.nextLine();

                            lista.add(new CandidataEstudiante(
                                    id, nombre, edad, distrito, puntuacion, universidad, carrera
                            ));

                            System.out.println("✔ Candidata Estudiante registrada.");

                        } else if (tipo == 2) {
                            System.out.print("Profesión: ");
                            String profesion = input.nextLine();

                            System.out.print("Años de experiencia: ");
                            int anios = input.nextInt();
                            input.nextLine();

                            lista.add(new CandidataProfesional(
                                    id, nombre, edad, distrito, puntuacion, profesion, anios
                            ));

                            System.out.println("✔ Candidata Profesional registrada.");

                        } else {
                            System.out.println("❌ Tipo inválido.");
                        }

                    } catch (Exception e) {
                        System.out.println("❌ ERROR: " + e.getMessage());
                    }
                    break;

                // =====================================================
                // 2. LISTAR CANDIDATAS
                // =====================================================
                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("No hay candidatas registradas.");
                    } else {
                        System.out.println("\n=== LISTA DE CANDIDATAS ===");
                        for (Candidata c : lista) {
                            c.mostrarDetalles();
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                // =====================================================
                // 3. BUSCAR POR ID
                // =====================================================
                case 3:
                    System.out.print("Ingrese ID a buscar: ");
                    int idBuscar = input.nextInt();
                    input.nextLine();

                    boolean encontrada = false;

                    for (Candidata c : lista) {
                        if (c.getId() == idBuscar) {
                            System.out.println("\n=== CANDIDATA ENCONTRADA ===");
                            c.mostrarDetalles();
                            encontrada = true;
                        }
                    }

                    if (!encontrada) {
                        System.out.println("❌ No existe candidata con ese ID.");
                    }
                    break;

                // =====================================================
                // 4. VOTAR
                // =====================================================
                case 4:
                    if (lista.isEmpty()) {
                        System.out.println("No hay candidatas para votar.");
                    } else {
                        System.out.print("Ingrese ID para votar: ");
                        int idVoto = input.nextInt();

                        boolean votoHecho = false;

                        for (Candidata c : lista) {
                            if (c.getId() == idVoto) {
                                c.setPuntuacion(c.getPuntuacion() + 1);
                                System.out.println("✔ Voto registrado para " + c.getNombre());
                                votoHecho = true;
                            }
                        }

                        if (!votoHecho) {
                            System.out.println("❌ No existe candidata con ese ID.");
                        }
                    }
                    break;

                // =====================================================
                // 5. MOSTRAR GANADORA
                // =====================================================
                case 5:
                    if (lista.isEmpty()) {
                        System.out.println("No hay candidatas registradas.");
                    } else {
                        Candidata ganadora = lista.get(0);

                        for (Candidata c : lista) {
                            if (c.getPuntuacion() > ganadora.getPuntuacion()) {
                                ganadora = c;
                            }
                        }

                        System.out.println("\n=== GANADORA ===");
                        ganadora.mostrarDetalles();
                    }
                    break;

                // =====================================================
                // 7. EDITAR DATOS DE UNA CANDIDATA
                // =====================================================
                case 7:
                    System.out.print("Ingrese el ID de la candidata a editar: ");
                    int idEdit = input.nextInt();
                    input.nextLine();

                    Candidata edit = null;

                    for (Candidata c : lista) {
                        if (c.getId() == idEdit) {
                            edit = c;
                        }
                    }

                    if (edit == null) {
                        System.out.println("No existe candidata con ese ID.");
                        break;
                    }

                    System.out.println("=== Editar datos de " + edit.getNombre() + " ===");

                    System.out.print("Nuevo nombre: ");
                    edit.setNombre(input.nextLine());

                    System.out.print("Nueva edad: ");
                    edit.setEdad(input.nextInt());
                    input.nextLine();

                    System.out.print("Nuevo distrito: ");
                    edit.setDistrito(input.nextLine());

                    System.out.print("Nuevo puntaje: ");
                    edit.setPuntuacion(input.nextDouble());
                    input.nextLine();

                    if (edit instanceof CandidataEstudiante) {
                        CandidataEstudiante ce = (CandidataEstudiante) edit;

                        System.out.print("Nueva universidad: ");
                        ce.setUniversidad(input.nextLine());

                        System.out.print("Nueva carrera: ");
                        ce.setCarrera(input.nextLine());

                    } else if (edit instanceof CandidataProfesional) {
                        CandidataProfesional cp = (CandidataProfesional) edit;

                        System.out.print("Nueva profesión: ");
                        cp.setProfesion(input.nextLine());

                        System.out.print("Nuevo años de experiencia: ");
                        cp.setAniosExperiencia(input.nextInt());
                        input.nextLine();
                    }

                    System.out.println("Datos actualizados.");
                    break;

                // =====================================================
                // 8. ELIMINAR CANDIDATA
                // =====================================================
                case 8:
                    System.out.print("Ingrese ID de candidata a eliminar: ");
                    int idEliminar = input.nextInt();

                    Candidata eliminar = null;

                    for (Candidata c : lista) {
                        if (c.getId() == idEliminar) {
                            eliminar = c;
                        }
                    }

                    if (eliminar != null) {
                        lista.remove(eliminar);
                        System.out.println("Candidata eliminada.");
                    } else {
                        System.out.println("ID no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 6);
    }
}
