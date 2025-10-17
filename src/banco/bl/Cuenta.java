package banco.bl;

public class Cuenta {
    private String numeroCuenta;
    private double saldo;
    private boolean activa;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.activa = true;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public boolean depositar(double monto) {
        if (!activa || monto <= 0) {
            System.out.println("Operación no válida.");
            return false;
        }
        saldo += monto;
        System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        return true;
    }

    public boolean retirar(double monto) {
        if (!activa || monto <= 0 || monto > saldo) {
            System.out.println("Fondos insuficientes o cuenta inactiva.");
            return false;
        }
        saldo -= monto;
        System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        return true;
    }

    public void mostrarInfo() {
        System.out.println("Cuenta Nº: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
        System.out.println("Activa: " + (activa ? "Sí" : "No"));
    }

    public String toString() {
        return "Cuenta{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", activa=" + activa +
                '}';
    }


    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Cuenta)) return false;
        Cuenta otra = (Cuenta) obj;
        return numeroCuenta.equals(otra.numeroCuenta);
    }
}

//  Cree esta clase basasda solo como referencia general para las cuentas.
// En esta versión no se usa directamente, pero ahi muestracómo sería la estructura común

