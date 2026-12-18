package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record ApiResponse<T>(int count, Integer next, Integer previus, List<T> results) {
    public ApiResponse {
        Objects.requireNonNull(results);
    }

    public boolean hasPrevious() {
        return previus != null;
    }

    public boolean hasNext() {
        return next != null;
    }
}
