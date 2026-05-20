/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

/**
 *
 * @author aleja
 */
public class BaseDeDatos {

    // Empleados indexados por su Nick
    private static HashMap<String, Empleado> mapaEmpleados = new HashMap<>();

    // Clientes indexados y ordenados automáticamente por su Código
    private static TreeMap<Integer, Cliente> mapaClientes = new TreeMap<>();
    private static TreeMap<Integer, Publicista> mapaPublicistas = new TreeMap<>();

    private static ArrayList<Publicidad> ListaPublicidades = new ArrayList<>();

    // Almacena el empleado que inició sesión
    private static Empleado empleadoAutenticado = null;

    static {
        Publicista pub1 = new Publicista(1, "ale_mkt", "11223344A", 'M', "alejandro@empresa.com", "Alejandro Parra", 30001);
        Publicista pub2 = new Publicista(2, "marta_ads", "55667788B", 'F', "marta.gomez@empresa.com", "Marta Gómez", 28002);

        getMapaPublicistas().put(pub1.getCodPublicista(), pub1);
        getMapaPublicistas().put(pub2.getCodPublicista(), pub2);

        Empleado emp0 = new Empleado("admin", 1, "1234", "34543646Z", 'F', "admin@gmail.com", "admin", 333332);
        Empleado emp1 = new Empleado("Pepe", 1, "1234", "34543646Z", 'M', "algo@gmail.com", "Pepe villuela", 333332);
        Empleado emp2 = new Empleado("admin2", 2, "1234", "34543646E", 'M', "alg2o@gmail.com", "admin sin privilegios", 333331);

        getMapaEmpleados().put(emp0.getNick(), emp0);
        getMapaEmpleados().put(emp1.getNick(), emp1);
        getMapaEmpleados().put(emp2.getNick(), emp2);

        Cliente cli1 = new Cliente(101, 0.0f, new ArrayList<>(), "12345678X", 'M', "juan.perez@gmail.com", "Juan Pérez García", 28001);
        Cliente cli2 = new Cliente(102, 0.0f, new ArrayList<>(), "87654321Y", 'F', "ana.martinez@yahoo.com", "Ana Martínez Ruiz", 41005);

        getMapaClientes().put(cli1.getCod_cliente(), cli1);
        getMapaClientes().put(cli2.getCod_cliente(), cli2);

        java.util.Calendar fechaActual = java.util.Calendar.getInstance();

        Seguro seg1 = new Seguro(501, "Todo Riesgo Coche", fechaActual, null, cli1, null);
        Seguro seg2 = new Seguro(502, "Seguro de Hogar Estándar", fechaActual, null, cli1, null);
        Seguro seg3 = new Seguro(503, "Asistencia Médica Familiar", fechaActual, null, cli2, null);

        cli1.getMisSeguros().add(seg1);
        cli1.getMisSeguros().add(seg2);
        cli2.getMisSeguros().add(seg3);

        Publicidad publi1 = new Publicidad(901, "Campaña de Verano en Radio para Coche", pub1, seg1);
        Publicidad publi2 = new Publicidad(902, "Anuncio Redes Sociales sobre Salud", pub2, seg3);
        Publicidad publi3 = new Publicidad(903, "Folleto Informativo Seguro Hogar", pub1, seg2);

        getListaPublicidades().add(publi1);
        getListaPublicidades().add(publi2);
        getListaPublicidades().add(publi3);

    }

    public static void guardarDatosEnFicheros() {
        try {
            FileWriter fwEmp = new FileWriter("empleados.txt");
            PrintWriter pwEmp = new PrintWriter(fwEmp);
            for (Empleado e : mapaEmpleados.values()) {
                pwEmp.println(e.getNick() + ";" + e.getNivel() + ";" + e.getContraseña() + ";"
                        + e.getDni() + ";" + e.getSexo() + ";" + e.getEmail() + ";"
                        + e.getNombre() + ";" + e.getCod_postal());
            }
            pwEmp.close();
            FileWriter fwPub = new FileWriter("publicistas.txt");
            PrintWriter pwPub = new PrintWriter(fwPub);
            for (Publicista p : mapaPublicistas.values()) {
                pwPub.println(p.getCodPublicista() + ";" + p.getNick() + ";" + p.getDni() + ";"
                        + p.getSexo() + ";" + p.getEmail() + ";" + p.getNombre() + ";" + p.getCod_postal());
            }
            pwPub.close();

            FileWriter fwCli = new FileWriter("clientes.txt");
            PrintWriter pwCli = new PrintWriter(fwCli);
            for (Cliente c : mapaClientes.values()) {
                pwCli.println(c.getCod_cliente() + ";" + c.getDni() + ";" + c.getSexo() + ";"
                        + c.getEmail() + ";" + c.getNombre() + ";" + c.getCod_postal());
            }
            pwCli.close();

            FileWriter fwSeg = new FileWriter("seguros.txt");
            PrintWriter pwSeg = new PrintWriter(fwSeg);
            for (Cliente c : mapaClientes.values()) {
                if (c.getMisSeguros() != null) {
                    for (Seguro s : c.getMisSeguros()) {
                        pwSeg.println(s.getCodSeguro() + ";" + s.getTipo() + ";" + c.getCod_cliente());
                    }
                }
            }
            pwSeg.close();

            FileWriter fwPublicidad = new FileWriter("publicidades.txt");
            PrintWriter pwPublicidad = new PrintWriter(fwPublicidad);
            for (Publicidad p : ListaPublicidades) {
                int idPublicista = (p.getPublicista() != null) ? p.getPublicista().getCodPublicista() : -1;
                int idSeguro = (p.getSeguro() != null) ? p.getSeguro().getCodSeguro() : -1;

                pwPublicidad.println(p.getCodPublicidad() + ";" + p.getDescripcion() + ";" + idPublicista + ";" + idSeguro);
            }
            pwPublicidad.close();

            System.out.println("¡Datos guardados correctamente en archivos .txt!");

        } catch (Exception e) {
            System.out.println("Error al guardar en los ficheros: " + e.getMessage());
        }
    }

    public static void cargarDatosDesdeFicheros() {
        try {

            File fEmp = new File("empleados.txt");
            if (fEmp.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(fEmp));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(";");

                    String nick = datos[0];
                    int nivel = Integer.parseInt(datos[1]);
                    String contrasenia = datos[2];
                    String dni = datos[3];
                    char sexo = datos[4].charAt(0);
                    String email = datos[5];
                    String nombre = datos[6];
                    int cp = Integer.parseInt(datos[7]);

                    // Instanciamos el Empleado tal cual lo definiste
                    Empleado emp = new Empleado(nick, nivel, contrasenia, dni, sexo, email, nombre, cp);
                    mapaEmpleados.put(dni, emp);
                }
                br.close();
            }
            File fPub = new File("publicistas.txt");
            if (fPub.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(fPub));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(";");
                    int cod = Integer.parseInt(datos[0]);
                    String nick = datos[1];
                    String dni = datos[2];
                    char sexo = datos[3].charAt(0);
                    String email = datos[4];
                    String nombre = datos[5];
                    int cp = Integer.parseInt(datos[6]);

                    Publicista p = new Publicista(cod, nick, dni, sexo, email, nombre, cp);
                    mapaPublicistas.put(cod, p);
                }
                br.close();
            }

            File fCli = new File("clientes.txt");
            if (fCli.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(fCli));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(";");
                    int cod = Integer.parseInt(datos[0]);
                    String dni = datos[1];
                    char sexo = datos[2].charAt(0);
                    String email = datos[3];
                    String nombre = datos[4];
                    int cp = Integer.parseInt(datos[5]);

                    Cliente c = new Cliente(cod, 0.0f, new ArrayList<>(), dni, sexo, email, nombre, cp);
                    mapaClientes.put(cod, c);
                }
                br.close();
            }

            File fSeg = new File("seguros.txt");
            if (fSeg.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(fSeg));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(";");
                    int codSeguro = Integer.parseInt(datos[0]);
                    String tipo = datos[1];
                    int codCliente = Integer.parseInt(datos[2]);

                    if (mapaClientes.containsKey(codCliente)) {
                        Cliente c = mapaClientes.get(codCliente);
                        Seguro s = new Seguro(codSeguro, tipo, java.util.Calendar.getInstance(), null, c, null);
                        c.getMisSeguros().add(s);
                    }
                }
                br.close();
            }

            File fPublicidad = new File("publicidades.txt");
            if (fPublicidad.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(fPublicidad));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(";");
                    int codPub = Integer.parseInt(datos[0]);
                    String desc = datos[1];
                    int idPubli = Integer.parseInt(datos[2]);
                    int idSeg = Integer.parseInt(datos[3]);

                    Publicista publicistaAsociado = mapaPublicistas.get(idPubli);

                    Seguro seguroAsociado = null;
                    if (idSeg != -1) {
                        for (Cliente c : mapaClientes.values()) {
                            for (Seguro s : c.getMisSeguros()) {
                                if (s.getCodSeguro() == idSeg) {
                                    seguroAsociado = s;
                                }
                            }
                        }
                    }

                    Publicidad p = new Publicidad(codPub, desc, publicistaAsociado, seguroAsociado);
                    ListaPublicidades.add(p);
                }
                br.close();
            }

        } catch (Exception e) {
            System.out.println("Error al cargar los ficheros: " + e.getMessage());
        }
    }

    /**
     * @return the mapaEmpleados
     */
    public static HashMap<String, Empleado> getMapaEmpleados() {
        return mapaEmpleados;
    }

    /**
     * @param aMapaEmpleados the mapaEmpleados to set
     */
    public static void setMapaEmpleados(HashMap<String, Empleado> aMapaEmpleados) {
        mapaEmpleados = aMapaEmpleados;
    }

    /**
     * @return the mapaClientes
     */
    public static TreeMap<Integer, Cliente> getMapaClientes() {
        return mapaClientes;
    }

    /**
     * @param aMapaClientes the mapaClientes to set
     */
    public static void setMapaClientes(TreeMap<Integer, Cliente> aMapaClientes) {
        mapaClientes = aMapaClientes;
    }

    /**
     * @return the empleadoAutenticado
     */
    public static Empleado getEmpleadoAutenticado() {
        return empleadoAutenticado;
    }

    /**
     * @param aEmpleadoAutenticado the empleadoAutenticado to set
     */
    public static void setEmpleadoAutenticado(Empleado aEmpleadoAutenticado) {
        empleadoAutenticado = aEmpleadoAutenticado;
    }

    /**
     * @return the mapaPublicistas
     */
    public static TreeMap<Integer, Publicista> getMapaPublicistas() {
        return mapaPublicistas;
    }

    /**
     * @param aMapaPublicistas the mapaPublicistas to set
     */
    public static void setMapaPublicistas(TreeMap<Integer, Publicista> aMapaPublicistas) {
        mapaPublicistas = aMapaPublicistas;
    }

    /**
     * @return the ListaPublicidades
     */
    public static ArrayList<Publicidad> getListaPublicidades() {
        return ListaPublicidades;
    }

    /**
     * @param aListaPublicidades the ListaPublicidades to set
     */
    public static void setListaPublicidades(ArrayList<Publicidad> aListaPublicidades) {
        ListaPublicidades = aListaPublicidades;
    }
}
