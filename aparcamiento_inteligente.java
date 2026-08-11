import java.util.Scanner;
public class aparcamiento_inteligente {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] espacios = new String[10];
        String[] placas = new String[10];
        String[] vehiculos = new String[10];
        String[] propietarios = new String[10];
        String[] fechas = new String[10];
        String[] horas = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //---------------------------------------------//
        //--|menu_principal_aparcamiento_inteligente|--//
        //---------------------------------------------//
        do {
            System.out.println("menu principal de aparcamiento inteligente");
            System.out.println("1) Registrar aparcamiento");
            System.out.println("2) Editar aparcamiento");
            System.out.println("3) Listar aparcamientos");
            System.out.println("4) Buscar aparcamiento");
            System.out.println("5) Eliminar aparcamiento");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //----------------------------//
                //--|registrar_aparcamiento|--//
                //----------------------------//
                case 1:
                    int id = total + 1;
                    System.out.println("registro del aparcamiento");
                    System.out.println("id del aparcamiento a registrar: " + id);
                    System.out.print("numero o codigo del espacio: ");
                    espacios[total] = entrada.nextLine();
                    System.out.print("placa del vehiculo: ");
                    placas[total] = entrada.nextLine();
                    System.out.print("tipo de vehiculo: ");
                    vehiculos[total] = entrada.nextLine();
                    System.out.print("nombre del propietario: ");
                    propietarios[total] = entrada.nextLine();
                    System.out.print("fecha de ingreso: ");
                    fechas[total] = entrada.nextLine();
                    System.out.print("hora de ingreso: ");
                    horas[total] = entrada.nextLine();
                    System.out.print("estado del espacio: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Aparcamiento registrado correctamente.");
                    total++;
                    break;
                //-------------------------//
                //--|editar_aparcamiento|--//
                //-------------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen aparcamientos registrados.");
                        break;
                    }
                    System.out.println("Datos de los aparcamientos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Espacio: " + espacios[i] + " | Placa: " + placas[i] + " | Vehiculo: " + vehiculos[i] + " | Propietario: " + propietarios[i] + " | Fecha: " + fechas[i] + " | Hora: " + horas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del aparcamiento: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del aparcamiento");
                        System.out.print("Nuevo numero o codigo del espacio: ");
                        espacios[posicion] = entrada.nextLine();
                        System.out.print("Nueva placa del vehiculo: ");
                        placas[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de vehiculo: ");
                        vehiculos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo nombre del propietario: ");
                        propietarios[posicion] = entrada.nextLine();
                        System.out.print("Nueva fecha de ingreso: ");
                        fechas[posicion] = entrada.nextLine();
                        System.out.print("Nueva hora de ingreso: ");
                        horas[posicion] = entrada.nextLine();
                        System.out.print("Nuevo estado del espacio: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Aparcamiento actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------------//
                //--|listar_aparcamientos|--//
                //--------------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen aparcamientos registrados.");
                    } else {
                        System.out.println("Lista de aparcamientos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Espacio: " + espacios[i] + " | Placa: " + placas[i] + " | Vehiculo: " + vehiculos[i] + " | Propietario: " + propietarios[i] + " | Fecha: " + fechas[i] + " | Hora: " + horas[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //-------------------------//
                //--|buscar_aparcamiento|--//
                //-------------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen aparcamientos registrados.");
                        break;
                    }
                    System.out.println("busqueda de aparcamiento");
                    System.out.print("ingresa la id para buscar aparcamiento: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del aparcamiento encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Espacio: " + espacios[posicion] + " | Placa: " + placas[posicion] + " | Vehiculo: " + vehiculos[posicion] + " | Propietario: " + propietarios[posicion] + " | Fecha: " + fechas[posicion] + " | Hora: " + horas[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------------//
                //--|eliminar_aparcamiento|--//
                //---------------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen aparcamientos registrados.");
                        break;
                    }
                    System.out.println("Datos de los aparcamientos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Espacio: " + espacios[i] + " | Placa: " + placas[i] + " | Vehiculo: " + vehiculos[i] + " | Propietario: " + propietarios[i] + " | Fecha: " + fechas[i] + " | Hora: " + horas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del aparcamiento a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            espacios[i] = espacios[i + 1];
                            placas[i] = placas[i + 1];
                            vehiculos[i] = vehiculos[i + 1];
                            propietarios[i] = propietarios[i + 1];
                            fechas[i] = fechas[i + 1];
                            horas[i] = horas[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Aparcamiento eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 6:
                    System.out.println("Gracias por utilizar Aparcamiento Inteligente.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
        entrada.close();
    }
}