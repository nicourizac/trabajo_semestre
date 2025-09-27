class AdministradorContenido extends Usuario {
    public AdministradorContenido(int id, String nombre, String email, String password) {
        super(id, nombre, email, password, "ADMIN");
    }
}

