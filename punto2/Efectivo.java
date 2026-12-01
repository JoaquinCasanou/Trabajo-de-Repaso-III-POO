public class Efectivo extends MedioPago {
    private Cliente cliente;

    public Efectivo(Cliente cliente) {
        super(cliente.getNombre());
        this.cliente = cliente;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago en Efectivo");
        System.out.println("Titular: " + getTitular());
        if (cliente.descontarSaldo(monto)) {
            System.out.println("Monto: $" + monto);
            System.out.println("Saldo restante: $" + cliente.getSaldo());
        } else {
            System.out.println("Saldo insuficiente. Saldo actual: $" + cliente.getSaldo());
        }
    }
}
