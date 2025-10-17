package banco.bl;

public class Cliente {
    private String nombreCompleto;
    private String cedula;
    private String sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;

    public Cliente(String nombreCompleto, String cedula, String sexo, String correoElectronico, String profesion, String direccion) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.sexo = sexo;
        this.correoElectronico = correoElectronico;
        this.profesion = profesion;
        this.direccion = direccion;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getSexo() {
        return sexo;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getProfesion() {
        return profesion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void mostrarInfo() {
        System.out.println("Cliente: " + nombreCompleto + " | Cédula: " + cedula + " | Profesión: " + profesion);
    }
}

// Clase que representa a un cliente del banco.
// Contiene información personal como nombre, cédula, sexo, correo, profesión y dirección.
// Permite mostrar algunos datos del cliente.

