
import java.util.Scanner;
import util.Colores;
import util.LectorConsola;

public class CaminoALaLiga {

    static final int NUM_TITULARES = 11;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] equipos = obtenerEquipos();
        String[][] jugadores = obtenerJugadores();

        int[] puntos = new int[equipos.length];
        int[] partidos = new int[equipos.length];
        String[] titulares = new String[NUM_TITULARES];

        mostrarBienvenida(sc);
        int equipo = elegirEquipo(sc, equipos);

        int opcion;
        do {
            opcion = mostrarMenu(sc);

            switch (opcion) {
                case 1:
                    verPlantilla(jugadores[equipo]);
                    break;
                case 2:
                    elegirTitulares(sc, jugadores[equipo], titulares);
                    break;
                case 3:
                    jugarPartido(sc, equipos, equipo, titulares, puntos, partidos);
                    break;
                case 4:
                    mostrarClasificacion(equipos, partidos, puntos);
                    break;
                case 5:
                    System.out.println("Gracias por jugar a CAMINO A LA LIGA.");
                    System.out.println("¡Esperamos que te lo hayas pasado bien!");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }

            if (opcion != 5) {
                System.out.println("\nPulsa ENTER para volver al menu...");
                sc.nextLine();
            }

        } while (opcion != 5);

        sc.close();
    }

   

    // Equipos disponibles
    public static String[] obtenerEquipos() {
        return new String[]{
            "Real Madrid", "Barcelona", "Liverpool", "Manchester City",
            "PSG", "Roma", "Juventus", "Atletico de Madrid"
        };
    }

    // Jugadores de cada equipo, cada {...,...}corresponde a un equipo.
    public static String[][] obtenerJugadores() {
        return new String[][]{
            {"Courtois", "Lunin", "Guler", "Cucurella", "Rudiger", "Militao", "Diomande", "Mendy", "Fran Garcia", "Valverde", "Bellingham", "Camavinga", "Tchouameni", "Modric", "Ceballos", "Vinicius", "Mbappe", "Rodrygo", "Brahim Diaz", "Endrick"},
            {"Ter Stegen", "Inaki Pena", "Szczesny", "Kounde", "Araujo", "Cubarsi", "Christensen", "Balde", "Eric Garcia", "Gerard Martin", "Pedri", "Gavi", "De Jong", "Fermin Lopez", "Casado", "Raphinha", "Lewandowski", "Lamine Yamal", "Ferran Torres", "Dani Olmo"},
            {"Alisson", "Kelleher", "Alexander-Arnold", "Bradley", "Van Dijk", "Konate", "Gomez", "Robertson", "Tsimikas", "Mac Allister", "Szoboszlai", "Gravenberch", "Jones", "Endo", "Elliott", "Salah", "Luis Diaz", "Darwin Nunez", "Gakpo", "Jota"},
            {"Ederson", "Ortega", "Walker", "Lewis", "Dias", "Gvardiol", "Akanji", "Stones", "Ake", "Rodri", "De Bruyne", "Bernardo Silva", "Kovacic", "Gundogan", "Foden", "Haaland", "Doku", "Grealish", "Savinho", "Nunes"},
            {"Donnarumma", "Safonov", "Hakimi", "Marquinhos", "Pacho", "Lucas Hernandez", "Nuno Mendes", "Beraldo", "Zague", "Vitinha", "Joao Neves", "Fabian Ruiz", "Warren Zaire-Emery", "Mayulu", "Dembele", "Barcola", "Kvaratskhelia", "Goncalo Ramos", "Kolo Muani", "Asensio"},
            {"Svilar", "Ryan", "Mancini", "Ndicka", "Hummels", "Angelino", "Celik", "Hermoso", "Saud Abdulhamid", "Cristante", "Paredes", "Pellegrini", "Pisilli", "Le Fee", "Bove", "Dybala", "Dovbyk", "El Shaarawy", "Baldanzi", "Sule"},
            {"Di Gregorio", "Perin", "Pinsoglio", "Kalulu", "Bremer", "Gatti", "Danilo", "Cambiaso", "Savona", "Locatelli", "Thuram", "Koopmeiners", "Douglas Luiz", "McKennie", "Fagioli", "Yildiz", "Vlahovic", "Conceicao", "Weah", "Milik"},
            {"Oblak", "Musso", "Molina", "Gimenez", "Le Normand", "Witsel", "Reinildo", "Azpilicueta", "Lenglet", "De Paul", "Koke", "Llorente", "Barrios", "Gallagher", "Lemar", "Griezmann", "Julian Alvarez", "Sorloth", "Correa", "Riquelme"}
        };
    }

    

    public static void mostrarBienvenida(Scanner sc) {
        System.out.println(Colores.CIAN+"================================");
        System.out.println("         CAMINO A LA LIGA       ");
        System.out.println("================================"+Colores.RESET);
        System.out.println("¡BIENVENIDO AL JUEGO!\n");
        System.out.println("Pulsa ENTER para continuar...");
        sc.nextLine();
    }

        // Elección de equipo
    public static int elegirEquipo(Scanner sc, String[] equipos) {
        System.out.println(Colores.CIAN+"ELIGE TU EQUIPO:");
        System.out.println("================================"+Colores.RESET);
        //recorremos y mostramos el numero de cada equipo
        for (int i = 0; i < equipos.length; i++) {
            System.out.println((i + 1) + ". " + equipos[i]);
        }

        int equipo = LectorConsola.pedirEntero(
            sc,
            "Elige un equipo de los mostrados marcando su número (1-" + equipos.length + ") y después pulsa ENTER: ",
            1,
            equipos.length
        ) - 1;

        //Filtro para obligar que se eliga un número del 1 al 8, si no se elige muestra dicho error
        System.out.println("Bienvenido a tu nuevo club: " + equipos[equipo] + ". Suerte en la temporada, las expectativas son muy altas.");
        return equipo;
    }

       // Menu
    public static int mostrarMenu(Scanner sc) {
        System.out.println(Colores.CIAN+"\n========= MENU =========");
        System.out.println("========================"+Colores.RESET);
        System.out.println("1. Ver Plantilla");
        System.out.println("2. Elegir equipo titular");
        System.out.println("3. Jugar partido");
        System.out.println("4. Clasificación");
        System.out.println("5. Salir del juego");
        System.out.println(Colores.CIAN+"========================"+Colores.RESET);

        int opcion = LectorConsola.pedirEntero(
            sc,
            "Elige una opción (1-5) y después pulsa ENTER: ",
            1,
            5
        );

        return opcion;
    }

    

    // Ver jugadores del equipo seleccionado, recorre la matriz 
    public static void verPlantilla(String[] plantillaEquipo) {
        for (int i = 0; i < plantillaEquipo.length; i++) {
            System.out.println((i + 1) + " - " + plantillaEquipo[i]);
        }
    }

    //Mostramos los jugadores disponibles con su número asociado
    public static void elegirTitulares(Scanner sc, String[] plantillaEquipo, String[] titulares) {
        boolean[] elegidos = new boolean[plantillaEquipo.length];

        for (int i = 0; i < plantillaEquipo.length; i++) {
            System.out.println((i + 1) + ". " + plantillaEquipo[i]);
            System.out.println(Colores.CIAN+"========================"+Colores.RESET);
        }

        for (int i = 0; i < titulares.length; i++) {
            int numero = LectorConsola.pedirEntero(
                sc,
                "Elige jugador " + (i + 1) + ": ",
                1,
                plantillaEquipo.length
            );

             //Filtro para que el numero marcado esté entre el rango 1 y 20, no valen negativos,0 o mayores de 20 puesto solo tenemos 20 jugadores
            while (elegidos[numero - 1]) {
                System.out.print("Jugador incorrecto o repetido. Elige otro: ");

                numero = LectorConsola.pedirEntero(
                    sc,
                    "Elige jugador " + (i + 1) + ": ",
                    1,
                    plantillaEquipo.length
                );
            }

            //para reconocer elemento seleccionado
            elegidos[numero - 1] = true;
            titulares[i] = plantillaEquipo[numero - 1];
        }

        //Mostramos al acabar la selección los 11 jugadores elegidos
        System.out.println(Colores.CIAN+"\nTU EQUIPO TITULAR:"+Colores.RESET);
        for (int i = 0; i < NUM_TITULARES; i++) {
            System.out.println((i + 1) + ". " + titulares[i]);
        }
    }

    // Jugar partido
    public static void jugarPartido(Scanner sc, String[] equipos, int equipo, String[] titulares, int[] puntos, int[] partidos) {
        // Comprobar si hay 11 titulares
        if (titulares[0] == null) {
            System.out.println("Primero debes elegir tus once jugadores del equipo titular.");
            return;
        }

        int rival = generarRival(equipo, equipos.length);
        int golesLocal = (int) (Math.random() * 5);
        int golesRival = (int) (Math.random() * 5);

        System.out.println("\nTU EQUIPO: " + equipos[equipo]);
        System.out.println("RIVAL: " + equipos[rival]);
        System.out.println("Pulsa ENTER para ver el resultado...");
        sc.nextLine();

        System.out.println(Colores.CIAN+"\nRESULTADO:"+Colores.RESET);
        System.out.println(equipos[equipo] + " " + golesLocal + " - " + golesRival + " " + equipos[rival]);

        actualizarClasificacion(equipo, rival, golesLocal, golesRival, puntos, partidos);
    }

    public static int generarRival(int equipoUsuario, int totalEquipos) {
        //selección del rival,se multiplica por totalEquipos por si en un futuro se añaden mas equipos/jugadores. Si no seria *8 
        int rival;
        do {
            rival = (int) (Math.random() * totalEquipos);
        }
        //por si el math.random saca el numero de tu equipo, para que no de error, vuelve a salir(para no jugar contra tu mismo) 
        while (rival == equipoUsuario);
        return rival;
    }

    public static void actualizarClasificacion(int equipo, int rival, int golesLocal, int golesRival, int[] puntos, int[] partidos) {
       //aumentar numero de partidos en la clasificación
        partidos[equipo]++;
        partidos[rival]++;

        if (golesLocal > golesRival) {//si el equipo1 mete mas goles que el equipo2 gana y suma 3 puntos
            puntos[equipo] += 3;
            System.out.println(Colores.VERDE+"¡HAS GANADO! +3 PUNTOS"+ Colores.RESET);
        } else if (golesLocal == golesRival) {//si el equipo1 mete los mismos goles que el equipo2 se suma 1 punto
            puntos[equipo]++;
            puntos[rival]++;
            System.out.println(Colores.AMARILLO+"EMPATE. +1 PUNTO"+Colores.RESET);
        } else {//si el equipo1 mete menos goles que el equipo2 no gana nada, 0 puntos
            puntos[rival] += 3;
            System.out.println(Colores.ROJO+"HAS PERDIDO. 0 PUNTOS"+Colores.RESET);
        }
    }

    //Clasificación
    public static void mostrarClasificacion(String[] equipos, int[] partidos, int[] puntos) {
        System.out.println(Colores.CIAN+"====== CLASIFICACIÓN ======"+Colores.RESET);
        for (int i = 0; i < equipos.length; i++) {
            System.out.printf("%-20s "+Colores.MORADO+"Partidos:"+Colores.RESET+" %2d   "+Colores.MORADO+"Puntos:"+Colores.RESET+" %2d%n", equipos[i], partidos[i], puntos[i]);
        }
    }
}
