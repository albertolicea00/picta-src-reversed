package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record PaymentsMethodsResponse(List<String> methods) {
    public PaymentsMethodsResponse {
        Objects.requireNonNull(methods);
    }
}
