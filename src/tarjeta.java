import java.util.Random;

abstract class tarjeta implements transacciones{
    private static final Random RANDOM = new Random();
    private static final java.util.Set<String> ultimos4Usados = new java.util.HashSet<>();

    public String Titular;
    public String numero; //16
    public String clave; //18
    public String nip; //3
    public String banco;
    public String expiracion;
    public String cvv;
    public double saldo=0;
    public boolean activo=true;
    protected int contadorDepositos = 0;
    protected int contadorTransferencias = 0;
    protected int contadorCompras = 0;
    protected int contadorRetiros = 0;

    public tarjeta() {
        this.numero = generarnum();
        this.clave = generarclav();
        this.nip = null; // se debe asignar despues con setNip()
        this.expiracion = (generarfecha1()+"/"+generarfecha2()+"/"+generarfecha3());
        this.cvv = generarcvv();
    }

    public tarjeta(String titular, String numero, String clave, String nip, String banco, String expiracion, String cvv, double saldo, boolean activo) {
        Titular = titular;
        this.numero = numero;
        this.clave = clave;
        this.nip = nip;
        this.banco = banco;
        this.expiracion = expiracion;
        this.cvv = cvv;
        this.saldo = saldo;
        this.activo = activo;
    }

    //metodos abstractos

    public abstract void verMovimientos();
    public abstract void verInfoTarjeta();

    //




    public String getTitular() {
        return Titular;
    }

    public void setTitular(String titular) {
        Titular = titular;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getExpiracion() {
        return expiracion;
    }

    public void setExpiracion(String expiracion) {
        this.expiracion = expiracion;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public void incrementarDepositos() {
        contadorDepositos++;
    }

    public void incrementarTransferencias() {
        contadorTransferencias++;
    }

    public void incrementarCompras() {
        contadorCompras++;
    }

    public void incrementarRetiros() {
        contadorRetiros++;
    }

    protected void mostrarContadores() {
        System.out.println("Depositos realizados: " + contadorDepositos);
        System.out.println("Transferencias realizadas: " + contadorTransferencias);
        System.out.println("Compras realizadas: " + contadorCompras);
        System.out.println("Retiros realizados: " + contadorRetiros);
    }
    //metodos para generar random nip
    private String generarnum(){
        String numero;
        String ultimos4;
        do {
            StringBuilder n = new StringBuilder();
            for(int i=0;i<16;i++){
                n.append(RANDOM.nextInt(10));
            }
            numero = n.toString();
            ultimos4 = numero.substring(12);
        } while (ultimos4Usados.contains(ultimos4)); // evita que dos tarjetas terminen en los mismos 4 digitos
        ultimos4Usados.add(ultimos4);
        return numero;
    }
    private String generarclav(){
        StringBuilder n = new StringBuilder();
        for(int i=0;i<18;i++){
            n.append(RANDOM.nextInt(10));
        }
        return n.toString();
    }

    private String generarcvv(){
        StringBuilder n = new StringBuilder();
        for(int i=0;i<3;i++){
            n.append(RANDOM.nextInt(10));
        }
        return n.toString();
    }
    private String generarfecha1(){
        StringBuilder n = new StringBuilder();
        for(int i=0;i<2;i++){
            n.append(RANDOM.nextInt(10));
        }
        return n.toString();
    }
    private String generarfecha2(){
        StringBuilder n = new StringBuilder();
        for(int i=0;i<2;i++){
            n.append(RANDOM.nextInt(10));
        }
        return n.toString();
    }
    private String generarfecha3(){
        StringBuilder n = new StringBuilder();
        for(int i=0;i<4;i++) {
            n.append(RANDOM.nextInt(10));
        }
        return n.toString();
    }
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public void bloquear() {
        activo = false;
        System.out.println("Tarjeta " + numero + " bloqueada.");
    }

    @Override
    public void desbloquear() {
        activo = true;
        System.out.println("Tarjeta " + numero + " desbloqueada.");
    }

    @Override
    public void reportarRobo() {
        activo = false;
        System.out.println("Robo reportado. Tarjeta " + numero + " bloqueada por seguridad.");
    }

    public String Digitos4(){
        return numero.substring(numero.length()-4);
    }

    public String getDigitos4(){

        return Digitos4();
    }

    @Override
    public String toString() {
        String tipo = (this instanceof credito) ? "Credito" : "Debito";
        return tipo + " | Titular: " + getTitular() + " | Termina en: " + Digitos4() + " | Banco: " + getBanco();
    }


}