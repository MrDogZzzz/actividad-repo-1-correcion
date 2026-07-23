public class debito extends tarjeta {
    private double limiteRetiroDiario = 10000;
    private double limiteDepositoDiario = 20000;

    @Override
    public boolean retirar(double monto) {
        if (!isActivo()) { System.out.println("Tarjeta bloqueada."); return false; }
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return false; }
        if (monto > limiteRetiroDiario) { System.out.println("Excede el limite de retiro diario ($" + limiteRetiroDiario + ")."); return false; }
        if (monto > getSaldo()) { System.out.println("Saldo insuficiente."); return false; }
        setSaldo(getSaldo() - monto);
        incrementarRetiros();
        System.out.println("Retiro exitoso. Saldo actual: $" + getSaldo());
        return true;
    }

    @Override
    public boolean depositar(double monto) {
        if (!isActivo()) { System.out.println("Tarjeta bloqueada."); return false; }
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return false; }
        if (monto > limiteDepositoDiario) { System.out.println("Excede el limite de deposito diario ($" + limiteDepositoDiario + ")."); return false; }
        setSaldo(getSaldo() + monto);
        incrementarDepositos();
        System.out.println("Deposito exitoso. Saldo actual: $" + getSaldo());
        return true;
    }

    @Override
    public boolean transferir(double monto, tarjeta destino) {
        if (!isActivo()) { System.out.println("Tarjeta bloqueada."); return false; }
        if (destino == this) { System.out.println("No puedes transferir a la misma tarjeta."); return false; }
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return false; }
        if (monto > getSaldo()) { System.out.println("Saldo insuficiente."); return false; }
        setSaldo(getSaldo() - monto);
        if (destino instanceof credito) {
            ((credito) destino).pagar(monto);
        } else {
            destino.setSaldo(destino.getSaldo() + monto);
        }
        incrementarTransferencias();
        System.out.println("Transferencia exitosa. Saldo actual: $" + getSaldo());
        return true;
    }

    @Override
    public boolean comprar(double monto) {
        if (!isActivo()) { System.out.println("Tarjeta bloqueada."); return false; }
        if (monto <= 0) { System.out.println("El monto debe ser mayor a 0."); return false; }
        if (monto > getSaldo()) { System.out.println("Saldo insuficiente."); return false; }
        setSaldo(getSaldo() - monto);
        incrementarCompras();
        System.out.println("Compra realizada. Saldo actual: $" + getSaldo());
        return true;
    }

    @Override
    public void extenderCredito(double monto) {
        System.out.println("Operacion no disponible: la tarjeta de debito no tiene linea de credito.");
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Operacion no disponible: la tarjeta de debito no tiene deuda.");
    }


    @Override
    public void verInfoTarjeta() {
        System.out.println("=== Info tarjeta de debito ===");
        System.out.println("Titular: " + getTitular());
        System.out.println("Numero: " + getNumero());
        System.out.println("Banco: " + getBanco());
        System.out.println("Saldo: $" + getSaldo());
        System.out.println("Limite retiro diario: $" + limiteRetiroDiario);
        System.out.println("Limite deposito diario: $" + limiteDepositoDiario);
        System.out.println("Estado: " + (isActivo() ? "Activo" : "Bloqueada"));
    }
    @Override
    public void verMovimientos() {
        System.out.println("--- Movimientos tarjeta de debito (" + Digitos4() + ") ---");
        mostrarContadores();
    }
}