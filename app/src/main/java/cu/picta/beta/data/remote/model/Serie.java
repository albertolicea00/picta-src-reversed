package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record Serie(
        String nombre,
        @SerializedName("pelser_id") int id,
        @SerializedName("ano") String year,
        @SerializedName("cantidad_capitulos") int numberOfChapters,
        @SerializedName("cantidad_temporadas") int numberOfSeasons,
        @SerializedName("pais") String country,
        @SerializedName("imagen_secundaria") String secondaryImage,
        @SerializedName("sinopsis") String synopsis,
        List<Genero> genero,
        CanalPublicacion canal,
        List<RepartoItem> reparto) {
    public Serie {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(year);
        Objects.requireNonNull(country);
        Objects.requireNonNull(secondaryImage);
        Objects.requireNonNull(genero);
        Objects.requireNonNull(canal);
    }
}
