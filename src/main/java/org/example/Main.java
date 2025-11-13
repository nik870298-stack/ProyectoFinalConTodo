package org.example;

import org.example.dao.*;
import org.example.model.Curso;
import org.example.model.Estudiante;
import org.example.model.Matricula;
import org.example.model.Profesor;
import org.example.util.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Tabla Estudiantes");
            System.out.println("2. Tabla Profesores");
            System.out.println("3. Tabla Cursos");
            System.out.println("4. Tabla Matriculas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        EstudianteDAO estudianteDAO = new EstudianteDAOImpl(connection);
                        Scanner sc = new Scanner(System.in);
                        int op;

                        do {
                            System.out.println("\nMenu:");
                            System.out.println("1. Registrar Estudiantes");
                            System.out.println("2. Leer Estudiantes");
                            System.out.println("3. Actualizar Estudiantes");
                            System.out.println("4. Eliminar Estudiantes");
                            System.out.println("5. Listar Estudiantes");
                            System.out.println("0. Salir");
                            System.out.print("Elige una opción: ");
                            op = sc.nextInt();
                            sc.nextLine();

                            switch (op) {
                                case 1: // Registrar
                                    Scanner read = new Scanner(System.in);
                                    System.out.println("ID del estudiantes: ");
                                    int id = read.nextInt();
                                    System.out.println("Nombre: ");
                                    String nombre = read.next();
                                    System.out.println("Apellido: ");
                                    String apellido = read.next();
                                    System.out.println("Correo: ");
                                    String correo = read.next();
                                    System.out.println("Programa: ");
                                    String programa = read.next();
                                    System.out.println("Promedio: ");
                                    double promedio = read.nextDouble();

                                    Estudiante estudiantes = new Estudiante(id, nombre, apellido, correo, programa, promedio);
                                    estudianteDAO.crear(estudiantes);
                                    System.out.println("Estudiante registrado");

                                    break;

                                case 2:
                                    Scanner r = new Scanner(System.in);
                                    System.out.println("Ingrese la ID del estudiante: ");
                                    String estudianteLeerID = r.nextLine();
                                    Estudiante estudiante = estudianteDAO.leer(estudianteLeerID);
                                    if (estudiante != null){
                                        System.out.println(estudiante);
                                    }else {
                                        System.out.println("Estudiante no encontrado");
                                    }
                                    break;

                                case 3:
                                    Scanner re = new Scanner(System.in);
                                    System.out.println("ID del estudiante a actualizar: ");
                                    String idActualizar = re.nextLine();
                                    Estudiante clienteActualizar = estudianteDAO.leer(idActualizar);
                                    if (clienteActualizar != null) {
                                        System.out.println("Nuevo nombre: ");
                                        clienteActualizar.setNombre(re.nextLine());
                                        System.out.println("Nuevo apellido: ");
                                        clienteActualizar.setApellido(re.nextLine());
                                        System.out.println("Nuevo correo: ");
                                        clienteActualizar.setCorreo(re.nextLine());
                                        System.out.println("Nuevo programa: ");
                                        clienteActualizar.setPrograma(re.nextLine());
                                        System.out.println("Nueva promedio: ");
                                        clienteActualizar.setPromedio(re.nextDouble());

                                        estudianteDAO.actualizar(clienteActualizar);
                                        System.out.println("Estudiante actualizado");
                                    }break;

                                case 4:
                                    Scanner rea = new Scanner(System.in);
                                    System.out.println("ID del estudiante a eliminar: ");
                                    String idEliminar = rea.nextLine();
                                    estudianteDAO.eliminar(idEliminar);
                                    System.out.println("Estudiante eliminado");
                                    break;

                                case 5:
                                    List<Estudiante> listaEstudiantes = estudianteDAO.listar();
                                    for (Estudiante p : listaEstudiantes){
                                        System.out.println(p);
                                    }
                                    break;

                                case 0:
                                    System.out.println("Saliendo...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (op != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case 2:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        ProfesorDAO profesorDAO = new ProfesorDAOImpl(connection);
                        Scanner sr = new Scanner(System.in);
                        int on;

                        do {
                            System.out.println("\nMenu:");
                            System.out.println("1. Crear Profesor");
                            System.out.println("2. Leer Profesor");
                            System.out.println("3. Actualizar Profesor");
                            System.out.println("4. Eliminar Profesor");
                            System.out.println("5. Listar Profesores");
                            System.out.println("0. Salir");
                            System.out.print("Elige una opción: ");
                            on = sr.nextInt();
                            sr.nextLine();

                            switch (on) {
                                case 1:

                                    Scanner read = new Scanner(System.in);
                                    System.out.println("ID del profesor: ");
                                    int profesorID = read.nextInt();
                                    System.out.println("Nombre del profesor: ");
                                    String nombre = read.next();
                                    System.out.println("Apellido del profesor: ");
                                    String apellido = read.next();
                                    System.out.println("Correo del profesor: ");
                                    String correo = read.next();
                                    System.out.println("Departamento del profesor: ");
                                    String dep = read.next();
                                    System.out.println("Salario del profesor: ");
                                    double salario = read.nextDouble();

                                    Profesor profesor = new Profesor(profesorID, nombre, apellido, correo, dep, salario);
                                    profesorDAO.crear(profesor);
                                    System.out.println("Registro registrado");

                                    break;

                                case 2:
                                    Scanner r = new Scanner(System.in);
                                    System.out.println("Ingrese la ID del profesor: ");
                                    String clienteLeerID = r.nextLine();
                                    Profesor cliente = profesorDAO.leer(clienteLeerID);
                                    if (cliente != null){
                                        System.out.println(cliente);
                                    }else {
                                        System.out.println("Profesor no encontrado");
                                    }
                                    break;

                                case 3:
                                    Scanner re = new Scanner(System.in);
                                    System.out.println("ID del profesor a actualizar: ");
                                    String idActualizar = re.nextLine();
                                    Profesor clienteActualizar = profesorDAO.leer(idActualizar);
                                    if (clienteActualizar != null) {
                                        System.out.println("Nuevo nombre del profesor: ");
                                        clienteActualizar.setNombre(re.next());
                                        System.out.println("Nuevo apellido del profesor: ");
                                        clienteActualizar.setApellido(re.next());
                                        System.out.println("Nuevo correo del profesor: ");
                                        clienteActualizar.setCorreo(re.next());
                                        System.out.println("Nuevo departamento de profesor: ");
                                        clienteActualizar.setDepartamento(re.next());
                                        System.out.println("Nuevo salario de profesor: ");
                                        clienteActualizar.setSalario(re.nextDouble());

                                        profesorDAO.actualizar(clienteActualizar);
                                        System.out.println("Profesor actualizado");
                                    }break;

                                case 4:
                                    Scanner rea = new Scanner(System.in);
                                    System.out.println("ID del profesor a eliminar: ");
                                    String idEliminar = rea.nextLine();
                                    profesorDAO.eliminar(idEliminar);
                                    System.out.println("Profesor eliminado");
                                    break;

                                case 5:
                                    List<Profesor> listaProfesores = profesorDAO.listar();
                                    for (Profesor p : listaProfesores){
                                        System.out.println(p);
                                    }
                                    break;

                                case 0:
                                    System.out.println("Saliendo...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (on != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case 3:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        CursoDAO cursoDAO = new CursoDAOImpl(connection);
                        Scanner an = new Scanner(System.in);
                        int ci;

                        do {
                            System.out.println("\nMenu:");
                            System.out.println("1. Crear Cursos");
                            System.out.println("2. Leer Cursos");
                            System.out.println("3. Actualizar Cursos");
                            System.out.println("4. Eliminar Cursos");
                            System.out.println("5. Listar Cursos");
                            System.out.println("0. Salir");
                            System.out.print("Elige una opción: ");
                            ci = an.nextInt();
                            an.nextLine();

                            switch (ci) {
                                case 1:

                                    Scanner read = new Scanner(System.in);
                                    System.out.println("ID del curso: ");
                                    int cursoID = read.nextInt();
                                    System.out.println("Nombre del curso: ");
                                    String nombre = read.next();
                                    System.out.println("Creditos del curso: ");
                                    int creditos = read.nextInt();
                                    System.out.println("Id del Profesor encargado del curso: ");
                                    int profesorID = read.nextInt();

                                    Curso servicio = new Curso(cursoID, nombre, creditos, profesorID );
                                    cursoDAO.crear(servicio);
                                    System.out.println("Curso registrado");

                                    break;

                                case 2:
                                    Scanner r = new Scanner(System.in);
                                    System.out.println("Ingrese la ID del curso: ");
                                    String cursID = r.nextLine();
                                    Curso servici = cursoDAO.leer(cursID);
                                    if (servici != null){
                                        System.out.println(servici);
                                    }else {
                                        System.out.println("Curso no encontrado");
                                    }
                                    break;

                                case 3:
                                    Scanner re = new Scanner(System.in);
                                    System.out.println("ID del curso a actualizar: ");
                                    String idActualizar = re.nextLine();
                                    Curso clienteActualizar = cursoDAO.leer(idActualizar);
                                    if (clienteActualizar != null) {
                                        System.out.println("Nuevo nombre del curso: ");
                                        clienteActualizar.setNombre(re.next());
                                        System.out.println("Nuevos creditos del curso: ");
                                        clienteActualizar.setCreditos(re.nextInt());
                                        System.out.println("Nuevo ID del profesor encargado del curso: ");
                                        clienteActualizar.setProfesorId(re.nextInt());

                                        cursoDAO.actualizar(clienteActualizar);
                                        System.out.println("Curso actualizado");
                                    }break;

                                case 4:
                                    Scanner rea = new Scanner(System.in);
                                    System.out.println("ID del curso a eliminar: ");
                                    String idEliminar = rea.nextLine();
                                    cursoDAO.eliminar(idEliminar);
                                    System.out.println("Curso eliminado");
                                    break;

                                case 5:
                                    List<Curso> listaServicios = cursoDAO.listar();
                                    for (Curso p : listaServicios){
                                        System.out.println(p);
                                    }
                                    break;

                                case 0:
                                    System.out.println("Saliendo...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (ci != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case 4:
                    try (Connection connection = ConexionBD.obtenerConexion()) {
                        MatriculaDAO matriculaDAO = new MatriculaDAOImpl(connection);
                        Scanner ner = new Scanner(System.in);
                        int cion;

                        do {
                            System.out.println("\nMenu:");
                            System.out.println("1. Registrar Matriculas");
                            System.out.println("2. Leer Matriculas");
                            System.out.println("3. Actualizar Matriculas");
                            System.out.println("4. Eliminar Matriculas");
                            System.out.println("5. Listar Matriculas");
                            System.out.println("0. Salir");
                            System.out.print("Elige una opción: ");
                            cion = ner.nextInt();
                            ner.nextLine();

                            switch (cion) {
                                case 1:

                                    Scanner read = new Scanner(System.in);
                                    System.out.println("ID de la Matricula: ");
                                    int matriculaID = read.nextInt();
                                    System.out.println("ID del estudiante de la matricula: ");
                                    int estuID = read.nextInt();
                                    System.out.println("ID del curso del matriculado: ");
                                    int curID = read.nextInt();
                                    System.out.println("Nota final del Matriculado: ");
                                    double nota = read.nextDouble();

                                    Matricula vehiculo = new Matricula(matriculaID, estuID, curID, nota);
                                    matriculaDAO.crear(vehiculo);
                                    System.out.println("Matricula registrado");

                                    break;

                                case 2:
                                    Scanner r = new Scanner(System.in);
                                    System.out.println("Ingrese la ID de la Matricula: ");
                                    String vehiculoLeerID = r.nextLine();
                                    Matricula cliente = matriculaDAO.leer(vehiculoLeerID);
                                    if (cliente != null){
                                        System.out.println(cliente);
                                    }else {
                                        System.out.println("Matricula no encontrado");
                                    }
                                    break;

                                case 3:
                                    Scanner re = new Scanner(System.in);
                                    System.out.println("ID de la Matricula a actualizar: ");
                                    String idActualizar = re.nextLine();
                                    Matricula clienteActualizar = matriculaDAO.leer(idActualizar);
                                    if (clienteActualizar != null) {
                                        System.out.println("Nuevo ID de la Matricula: ");
                                        clienteActualizar.setMatriculaID(re.nextInt());
                                        System.out.println("Nuevo id del estudiante: ");
                                        clienteActualizar.setEstudianteID(re.nextInt());
                                        System.out.println("Nuevo id del curso : ");
                                        clienteActualizar.setCursoID(re.nextInt());
                                        System.out.println("Nueva Nota Final del Matriculado: ");
                                        clienteActualizar.setNotaFinal(re.nextDouble());

                                        matriculaDAO.actualizar(clienteActualizar);
                                        System.out.println("Matricula actualizada");
                                    }break;

                                case 4:
                                    Scanner rea = new Scanner(System.in);
                                    System.out.println("ID de la Matricula a eliminar: ");
                                    String idEliminar = rea.nextLine();
                                    matriculaDAO.eliminar(idEliminar);
                                    System.out.println("Matricula eliminada");
                                    break;

                                case 5:
                                    List<Matricula> matriculas = matriculaDAO.listar();
                                    for (Matricula p : matriculas){
                                        System.out.println(p);
                                    }
                                    break;

                                case 0:
                                    System.out.println("Saliendo...");
                                    break;

                                default:
                                    System.out.println("Opción no válida.");
                            }
                        } while (cion != 0);

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}