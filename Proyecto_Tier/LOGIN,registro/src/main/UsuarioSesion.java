package main;

/** Guarda los datos del usuario que inicio sesion. */
public class UsuarioSesion {
    private int idUsuario;
    private String nombre;
    private String correo;
    private String rol;

    public UsuarioSesion(int idUsuario, String nombre, String correo, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
    }

    public int getIdUsuario() { return idUsuario; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getRol() { return rol; }
    public boolean esAdmin() { return "ADMINISTRADOR".equalsIgnoreCase(rol); }
}
