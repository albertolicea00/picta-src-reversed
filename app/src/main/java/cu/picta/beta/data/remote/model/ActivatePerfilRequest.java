package cu.picta.beta.data.remote.model;

public record ActivatePerfilRequest(boolean activo) {
    public ActivatePerfilRequest() {
        this(true);
    }
}
