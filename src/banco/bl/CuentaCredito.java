package banco.bl;

public class CuentaCredito {
    private String numeroCuenta;
    private double saldo;
    private double limiteCredito;
    private String tipo;

    public CuentaCredito(String numeroCuenta, double limiteCredito, String tipo) {
        this.numeroCuenta = numeroCuenta;
        this.limiteCredito = limiteCredito;
        this.tipo = tipo;
        this.saldo = 0;
    }

    public void retirar(double monto) {
        if (saldo - monto >= -limiteCredito) {
            saldo -= monto;
        } else {
            System.out.println("Límite de crédito alcanzado.");
        }
    }

    public void depositar(double monto) {
        if (saldo + monto <= 0) {
            saldo += monto;
        } else {
            System.out.println("El saldo de crédito no puede ser positivo.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void mostrarInfo() {
        System.out.println("Cuenta Crédito " + numeroCuenta + " (" + tipo + ") | Saldo: $" + saldo);
    }
}

// Clase de cuentas de crédito.
// Permite retirar hasta un límite de crédito y depositar pagos para disminuir la deuda.
// No permite que el saldo sea positivo y muestra información de la cuenta.
