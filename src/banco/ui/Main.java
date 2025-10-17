package banco.ui;
import banco.bl.Administrador;
import banco.bl.Cliente;
import banco.bl.CuentaAhorro;
import banco.bl.CuentaDebito;
import banco.bl.CuentaCredito;

public class Main {
    public static void main(String[] args) {

        Administrador admin = new Administrador("Luisito miguel", "101230456", "Luisi@gmail.com", "1234");
        Cliente cliente1 = new Cliente("Kenneth", "12345678", "M", "ken@correo.com", "Ingeniero", "San José");

        CuentaAhorro ahorro = new CuentaAhorro("ABC1", 2.5);
        CuentaDebito debito = new CuentaDebito("ABC1", 200, 1.5);
        CuentaCredito credito = new CuentaCredito("ABC", 500, "Cashback");

        System.out.println("--- DATOS DEL ADMINISTRADOR ---");
        admin.mostrarInfo();

        System.out.println("\n--- DATOS DEL CLIENTE ---");
        cliente1.mostrarInfo();

        System.out.println("\n--- OPERACIONES DE CUENTAS ---");
        ahorro.depositar(50);
        ahorro.retirar(30);
        ahorro.generarInteres();
        ahorro.mostrarInfo();

        debito.retirar(100);
        debito.generarInteres();
        debito.mostrarInfo();

        credito.retirar(100);
        credito.depositar(50);
        credito.mostrarInfo();

        System.out.println("\nPrograma finalizado correctamente.");
    }
}
