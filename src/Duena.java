class Duena extends Usuario {
    private String claveMaestra;

    public Duena(int id, String nombre, String email, String password, String claveMaestra) {
        super(id, nombre, email, password, "DUENA");
        this.claveMaestra = claveMaestra;
    }
}
