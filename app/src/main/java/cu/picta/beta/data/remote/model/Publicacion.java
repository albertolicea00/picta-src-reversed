package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record Publicacion(
        int id,
        String nombre,
        String descripcion,
        CanalPublicacion canal,
        String descarga,
        @SerializedName("slug_url") String slugUrl,
        @SerializedName("url_imagen") String urlImagen,
        @SerializedName("fecha_publicado") String fechaPublicado,
        @SerializedName("duracion") String duracion,
        @SerializedName("url_manifiesto") String urlManifiesto,
        @SerializedName("url_subtitulo") String urlSubtitulo,
        @SerializedName("cantidad_visitas") int cantidadVisitas,
        @SerializedName("cantidad_reproducciones") int cantidadReproducciones,
        @SerializedName("cantidad_comentarios") int cantidadComentarios,
        @SerializedName("cantidad_me_gusta") int cantidadMeGusta,
        @SerializedName("cantidad_no_me_gusta") int cantidadNoMeGusta,
        @SerializedName("tiempo_creacion") String tiempoCreacion,
        @SerializedName("lista_reproduccion_canal") List<ListaReproduccion> listaReproduccionCanal,
        boolean descargable,
        List<Precios> precios,
        String tipo,
        Categoria categoria,
        boolean only_subs,
        UserPublicacion usuario,
        @SerializedName("planes") List<PlanVideo> plans) {
    public Publicacion {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(canal);
        Objects.requireNonNull(descarga);
        Objects.requireNonNull(slugUrl);
        Objects.requireNonNull(urlImagen);
        Objects.requireNonNull(fechaPublicado);
        Objects.requireNonNull(duracion);
        Objects.requireNonNull(urlManifiesto);
        Objects.requireNonNull(urlSubtitulo);
        Objects.requireNonNull(tiempoCreacion);
        Objects.requireNonNull(listaReproduccionCanal);
        Objects.requireNonNull(precios);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(categoria);
        Objects.requireNonNull(usuario);
        Objects.requireNonNull(plans);
    }
}
