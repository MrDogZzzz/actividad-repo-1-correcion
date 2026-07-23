public class credito extends tarjeta {
    private double limiteCredito = 500;
    private double deudaActual;
    private String fechaPago;
    private String cuentaVinculada;

    public void setLimiteCredito(double limiteCredito) { this.limiteCredito = limiteCredito; }
    public double getLimiteCredito() { return limiteCredito; }
    public void setFechaPago(String f_Pago) { this.fechaPago = f_Pago; }
    public String getFechaPago() { return fechaPago; }
    public void setCuentaVinculada(String cuentaVinculada) { this.cuentaVinculada = cuentaVinculada; }
    public String getCuentaVinculada() { return cuentaVinculada; }

    @Override
    public boolean retirar(double monto) {
        System.out.println("Operacion no disponible para tarjeta de credito.");
        return false;
    }

    @Override
    public boolean depositar(double monto) {
        System.out.println("Operacion no disponible para tarjeta de credito.");
        return false;
    }

    @Override
    public boolean transferir(double monto, tarjeta destino) {
        System.out.println("Operacion no disponible para tarjeta de credito.");
        return false;
    }

    @Override
    public boolean comprar(double monto) {
        if (!isActivo()) { System.out.println("Tarjeta bloqueada."); return false; }
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return false; }
        if (deudaActual + monto > limiteCredito) { System.out.println("Excede el limite de credito."); return false; }
        deudaActual += monto;
        incrementarCompras();
        System.out.println("Compra realizada. Deuda actual: $" + deudaActual);
        return true;
    }

    @Override
    public void extenderCredito(double monto) {
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return; }
        limiteCredito += monto;
        System.out.println("Nuevo limite de credito: $" + limiteCredito);
    }

    @Override
    public void pagar(double monto) {
        if(deudaActual<=0 ) {
            System.out.println("no hay deuda");
            return;
        }else if (monto <= 0) {
            System.out.println("El monto debe ser mayor a 0.");
            return;
        }else if (monto > deudaActual) monto = deudaActual;
        deudaActual -= monto;
        System.out.println("Pago realizado. Deuda restante: $" + deudaActual);
    }

    @Override
    public double consultarSaldo() {
        return limiteCredito - deudaActual; // credito disponible
    }

    @Override
    public void verMovimientos() {
        System.out.println("--- Movimientos tarjeta de credito (" + Digitos4() + ") ---");
        mostrarContadores();
    }

    @Override
    public void verInfoTarjeta() {
        System.out.println("=== Info tarjeta de credito ===");
        System.out.println("Titular: " + getTitular());
        System.out.println("Numero: " + getNumero());
        System.out.println("Banco: " + getBanco());
        if(cuentaVinculada != null) {
            System.out.println("Cuenta vinculada: " + cuentaVinculada);

        }else{
            System.out.println("Cuenta vinculada: ninguna");
        }
        if(fechaPago != null) {
            System.out.println("Fecha de pago: " + fechaPago);
        }else{
            System.out.println("Fecha de pago: ninguna" );
        }
        System.out.println("Limite de credito: $" + limiteCredito);
        System.out.println("Deuda actual: $" + deudaActual);
        System.out.println("Credito disponible: $" + consultarSaldo());
        System.out.println("Estado: " + (isActivo() ? "Activa" : "Bloqueada"));
    }
}