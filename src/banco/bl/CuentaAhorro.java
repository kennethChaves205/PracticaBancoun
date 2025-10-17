package banco.bl;

public class CuentaAhorro {
    private String numeroCuenta;
    private double saldo;
    private double porcentajeInteres;

    public CuentaAhorro(String numeroCuenta, double porcentajeInteres) {
        this.numeroCuenta = numeroCuenta;
        this.porcentajeInteres = porcentajeInteres;
        this.saldo = 100.0; // saldo inicial fijo
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (saldo - monto >= 100) {
            saldo -= monto;
        } else {
            System.out.println("No se puede retirar, saldo mínimo requerido: $100");
        }
    }

    public void generarInteres() {
        saldo += saldo * (porcentajeInteres / 100);
    }

    public double getSaldo() {
        return saldo;
    }

    public void mostrarInfo() {
        System.out.println("Cuenta Ahorro " + numeroCuenta + " | Saldo: $" + saldo);
    }
}

// Clase para cuentas de ahorro.
// Permite depositar, retirar dinero respetando un saldo mínimo, "100$" y generar intereses.
// También puede mostrar el saldo y la información de la cuenta.
