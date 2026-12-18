package cu.picta.beta.data.remote.model.pubRecomended;

import com.google.gson.annotations.SerializedName;
import cu.picta.beta.data.remote.model.Precios;
import java.util.List;
import java.util.Objects;

public record PublicacionRecomendadaItem(
        @SerializedName("canal") String canal,
        @SerializedName("canal_alias") String canalAlias,
        @SerializedName("canal_avatar") String canalAvatar,
        @SerializedName("canal_id") int canalId,
        @SerializedName("canal_slug_url") String canalSlugUrl,
        @SerializedName("cantidad_comentarios") int cantidadComentarios,
        @SerializedName("cantidad_descargas") int cantidadDescargas,
        @SerializedName("cantidad_me_gusta") int cantidadMeGusta,
        @SerializedName("cantidad_no_me_gusta") int cantidadNoMeGusta,
        @SerializedName("cantidad_reproducciones") int cantidadReproducciones,
        @SerializedName("cantidad_visitas") int cantidadVisitas,
        @SerializedName("categoria") Categoria categoria,
        @SerializedName("convertido") boolean convertido,
        @SerializedName("descarga") String descarga,
        @SerializedName("descargable") boolean descargable,
        @SerializedName("descripcion") String descripcion,
        @SerializedName("duracion") String duracion,
        @SerializedName("eliminado") boolean eliminado,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("fecha_publicado") String fechaPublicado,
        @SerializedName("hd") boolean hd,
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("palabra_clave") List<String> palabraClave,
        @SerializedName("precios") List<Precios> precios,
        @SerializedName("premium") boolean premium,
        @SerializedName("publicado") boolean publicado,
        @SerializedName("score") double score,
        @SerializedName("slug_url") String slugUrl,
        @SerializedName("tiempo_creacion") String tiempoCreacion,
        @SerializedName("tipo") String tipo,
        @SerializedName("url_descarga") String urlDescarga,
        @SerializedName("url_imagen") String urlImagen,
        @SerializedName("url_manifiesto") String urlManifiesto,
        @SerializedName("url_subtitulo") String urlSubtitulo,
        @SerializedName("usuario") String usuario,
        @SerializedName("usuario_username") String usuarioUsername) {
    public PublicacionRecomendadaItem {
        Objects.requireNonNull(canal);
        Objects.requireNonNull(canalAlias);
        Objects.requireNonNull(canalAvatar);
        Objects.requireNonNull(canalSlugUrl);
        Objects.requireNonNull(categoria);
        Objects.requireNonNull(descarga);
        Objects.requireNonNull(descripcion);
        Objects.requireNonNull(duracion);
        Objects.requireNonNull(fechaCreacion);
        Objects.requireNonNull(fechaPublicado);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(palabraClave);
        Objects.requireNonNull(slugUrl);
        Objects.requireNonNull(tiempoCreacion);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(urlImagen);
        Objects.requireNonNull(usuario);
        Objects.requireNonNull(usuarioUsername);
    }
}
