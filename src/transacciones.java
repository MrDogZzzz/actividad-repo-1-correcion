public interface transacciones {
    boolean retirar(double monto);              // (D)
    boolean depositar(double monto);             // (D)
    boolean transferir(double monto, tarjeta destino); // (D)

    void extenderCredito(double monto);          // (C)
    void pagar(double monto);                    // (C)

    void reportarRobo();                         // (CD)
    boolean comprar(double monto);                // (CD)
    double consultarSaldo();                      // (CD)
    void bloquear();                              // (CD)
    void desbloquear();                           // (CD)
}
