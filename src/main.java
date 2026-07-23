import java.util.ArrayList;
import java.util.Scanner;

public class main {
    static Scanner leer = new Scanner(System.in);
    static ArrayList<tarjeta> tarjetero = new ArrayList<>();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("1) Crear Tarjeta");
            System.out.println("2) Tarjetero");
            System.out.println("0) Salir");
            op = Leern("solo numeros y positivos");
            switch (op) {
                case 1:
                    crearTarjeta();
                    break;
                case 2:
                    abrirTarjetero();
                    break;
                case 0:
                    System.out.println("adios...");
                    break;
                default:
                    System.out.println("ingresa un numero del menu...");
                    break;
            }
        } while (op != 0);
    }

    static void crearTarjeta() {
        int op2=0;
        do {
            System.out.println("0) salir");
            System.out.println("1) Crear tarjeta de credito");
            System.out.println("2) Crear tarjeta de debito");
            op2 = Leern("solo numeros y positivos");
            switch (op2) {
                case 0:
                    break;
                case 1:
                    credito tarjetacred = new credito();
                    System.out.println("ingresar titular");
                    tarjetacred.setTitular(leerl("no dejes vacio"));
                    System.out.println("ingresar el banco");
                    tarjetacred.setBanco(leerl("no dejes vacio"));
                    System.out.println("ingrese nip de 4 digitos");
                    tarjetacred.setNip(leerl("no dejes vacio"));
                    tarjetero.add(tarjetacred);
                    System.out.println("tarjeta de credito creada.");
                    break;
                case 2:
                    debito tarjetadeb = new debito();
                    System.out.println("ingresa nombre del titular");
                    tarjetadeb.setTitular(leerl("no se pueden dejar espacios vacios"));
                    System.out.println("ingresa el banco");
                    tarjetadeb.setBanco(leerl("no se pueden dejar espacios"));
                    System.out.println("ingrese nip de 4 digitos");
                    tarjetadeb.setNip(leerl("no se pueden dejar espacios"));
                    tarjetero.add(tarjetadeb);
                    System.out.println("tarjeta de debito creada.");
                    break;
                default:
                    System.out.println("opcion invalida");
                    break;
            }
        }while (op2 !=0);
    }

    static void abrirTarjetero() {
        if (tarjetero.isEmpty()) {
            System.out.println("No hay tarjetas que mostrar");
            return;
        }
        for (tarjeta t : tarjetero) {
            System.out.println("=".repeat(20));
            System.out.println(t);
        }
        System.out.println("ingresa los ultimos 4 numeros de la tarjeta");
        tarjeta tarjetaselect = tarjetaencontrar(leerl("no dejes vacio"));
        if (tarjetaselect == null) {
            System.out.println("tarjeta no encontrada");
            return;
        }
        menuAcciones(tarjetaselect);
    }

    // Menu de acciones cambia segun sea credito o debito
    static void menuAcciones(tarjeta t) {
        boolean nipB=false;
        int intentos=0;
        final int MAX_INTENTOS=3;
        do{
            System.out.println("ingresa el nip de la tarjeta (0 para cancelar)");
            String nip=leerl("no dejes vacio");
            if(nip.equals("0")){
                System.out.println("operacion cancelada");
                return;
            }
            if(nip.equals(t.getNip())){
                nipB = true;
            } else {
                intentos++;
                if(intentos>=MAX_INTENTOS){
                    System.out.println("demasiados intentos fallidos, tarjeta bloqueada por seguridad");
                    t.bloquear();
                    return;
                }
                System.out.println("nip incorrecto, intentos restantes: " + (MAX_INTENTOS-intentos));
            }
        }while(nipB== false);

        boolean esCredito = t instanceof credito;
        int op;
        do {
            System.out.println("--- Menu de acciones (" + (esCredito ? "Credito" : "Debito") + ") ---");
            if (!esCredito) {
                System.out.println("1) Retirar");
                System.out.println("2) Depositar");
                System.out.println("3) Transferir");
            } else {
                System.out.println("4) Extender credito");
                System.out.println("7) Pagar");
            }
            System.out.println("5) Reportar Robo");
            System.out.println("6) Comprar");
            System.out.println("8) Consultar saldo");
            System.out.println("9) Bloquear/Desbloquear");
            System.out.println("10) Ver movimientos");
            System.out.println("11) Ver info tarjeta");
            System.out.println("0) Regresar");
            op = Leern("solo numeros y positivos");
            switch (op) {
                case 1:
                    if (esCredito) System.out.println("operacion no disponible");
                    else { System.out.println("monto"); t.retirar(leerDouble("solo numeros")); }
                    break;
                case 2:
                    if (esCredito) System.out.println("operacion no disponible");
                    else { System.out.println("monto"); t.depositar(leerDouble("solo numeros")); }
                    break;
                case 3:
                    if (esCredito) System.out.println("operacion no disponible");
                    else transferirFlujo((debito) t);
                    break;
                case 4:
                    if (!esCredito) System.out.println("operacion no disponible");
                    else { System.out.println("monto de extension"); t.extenderCredito(leerDouble("solo numeros")); }
                    break;
                case 5:
                    t.reportarRobo();
                    break;
                case 6:
                    System.out.println("monto de compra");
                    t.comprar(leerDouble("solo numeros"));
                    break;
                case 7:
                    if (!esCredito) System.out.println("operacion no disponible");
                    else { System.out.println("monto de pago"); t.pagar(leerDouble("solo numeros")); }
                    break;
                case 8:
                    System.out.println("Saldo / credito disponible: $" + t.consultarSaldo());
                    break;
                case 9:
                    if (!(t.isActivo())) t.desbloquear(); else t.bloquear();
                    break;
                case 10:
                    t.verMovimientos();
                    break;
                case 11:
                    t.verInfoTarjeta();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("ingresa un numero del menu...");
                    break;
            }
        } while (op != 0);
    }

    static void transferirFlujo(debito origen) {
        ArrayList<tarjeta> disponibles = new ArrayList<>();
        for (tarjeta t : tarjetero) {
            if (t != origen) disponibles.add(t);
        }
        if (disponibles.isEmpty()) {
            System.out.println("no hay otras tarjetas disponibles para transferir");
            return;
        }
        System.out.println("Tarjetas disponibles para transferir:");
        for (tarjeta t : disponibles) {
            System.out.println("=".repeat(20));
            System.out.println(t);
        }
        System.out.println("ultimos 4 digitos de la tarjeta destino (0 para cancelar)");
        String entrada = leerl("no dejes vacio");
        if (entrada.equals("0")) {
            System.out.println("transferencia cancelada");
            return;
        }
        tarjeta destino = tarjetaencontrar(entrada);
        if (destino == null || destino == origen) {
            System.out.println("tarjeta destino no encontrada");
            return;
        }
        System.out.println("monto");
        origen.transferir(leerDouble("solo numeros"), destino);
    }

    public static int Leern(String error) {
        while (true) {
            try {
                int n = leer.nextInt();
                if (n < 0) {
                    System.out.println(error);
                } else {
                    leer.nextLine();
                    return n;
                }
            } catch (Exception ex) {
                leer.nextLine();
                System.out.println(error);
            }
        }
    }

    public static double leerDouble(String error) {
        while (true) {
            try {
                double n = leer.nextDouble();
                if (n < 0) {
                    System.out.println(error);
                } else {
                    leer.nextLine();
                    return n;
                }
            } catch (Exception ex) {
                leer.nextLine();
                System.out.println(error);
            }
        }
    }

    public static String leerl(String error) {
        while (true) {
            String l = leer.nextLine().trim();
            if (l.isEmpty()) {
                System.out.println(error);
            } else {
                return l;
            }
        }
    }

    public static tarjeta tarjetaencontrar(String cuatrodigitos) {
        for (tarjeta t : tarjetero) {
            if (t.Digitos4().equals(cuatrodigitos)) {
                return t;
            }
        }
        return null;
    }

}