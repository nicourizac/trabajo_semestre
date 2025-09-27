abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String email;
    protected String password;
    protected String rol;

    public Usuario(int id, String nombre, String email, String password, String rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRol() { return rol; }
    public String getNombre() { return nombre; }
}
