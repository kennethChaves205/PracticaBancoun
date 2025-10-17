package banco.bl;

public class CuentaDebito {
    private String numeroCuenta;
    private double saldo;
    private double porcentajeInteres;

    public CuentaDebito(String numeroCuenta, double saldoInicial, double porcentajeInteres) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.porcentajeInteres = porcentajeInteres;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
        } else {
            System.out.println("Fondos insuficientes en la cuenta débito.");
        }
    }

    public void generarInteres() {
        saldo += saldo * (porcentajeInteres / 100);
    }

    public double getSaldo() {
        return saldo;
    }

    public void mostrarInfo() {
        System.out.println("Cuenta Débito " + numeroCuenta + " | Saldo: $" + saldo);
    }
}

// Clase para cuentas débito.
// Permite depositar, retirar dinero (si hay fondos suficientes) y generar intereses.
// También puede mostrar el saldo y la información de la cuenta.
