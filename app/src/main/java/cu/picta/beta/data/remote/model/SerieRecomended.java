package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record SerieRecomended(
        String nombre,
        Integer id,
        @SerializedName("ano") String year,
        @SerializedName("cantidad_capitulos") int numberOfChapters,
        @SerializedName("cantidad_temporadas") int numberOfSeasons,
        @SerializedName("pais") String country,
        @SerializedName("imagen_secundaria") String secondaryImage,
        List<Genero> genero) {
    public SerieRecomended {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(year);
        Objects.requireNonNull(country);
        Objects.requireNonNull(secondaryImage);
        Objects.requireNonNull(genero);
    }
}
