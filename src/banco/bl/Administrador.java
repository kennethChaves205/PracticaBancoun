package banco.bl;


public class Administrador {
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;

    public Administrador(String nombreCompleto, String cedula, String correoElectronico, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void mostrarInfo() {
        System.out.println("Administrador: " + nombreCompleto + " | Correo: " + correoElectronico);
    }
}

// Clase que representa a un administrador del banco.
// Guarda datos básicos como nombre, cédula, correo y contraseña.
// Permite mostrar la información del administrador.
