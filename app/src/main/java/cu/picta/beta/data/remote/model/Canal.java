package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Gson model whose nullable raw fields are private and exposed through
 * non-null computed getters. A record would make the raw accessors public.
 */
public final class Canal {
    @SerializedName("alias") private final String aliasRaw;
    @SerializedName("cantidad_suscripciones") private final int cantidadSuscripciones;
    @SerializedName("cantidad_suscripciones_planes") private final int cantidadSuscripcionesPlanes;
    @SerializedName("descripcion") private final String descripcionRaw;
    @SerializedName("fecha_creacion") private final String fechaCreacionRaw;
    @SerializedName("fecha_publicado") private final String fechaPublicadoRaw;
    @SerializedName("id") private final int id;
    @SerializedName("nombre") private final String nombreRaw;
    @SerializedName("palabraClave") private final List<String> palabraClaveRaw;
    @SerializedName("prioridad") private final int prioridad;
    @SerializedName("publicado") private final boolean publicado;
    @SerializedName("score") private final double score;
    @SerializedName("slug_url") private final String slugUrlRaw;
    @SerializedName("tipo") private final String tipoRaw;
    @SerializedName("url_avatar") private final String urlAvatarRaw;
    @SerializedName("url_imagen") private final String urlImagenRaw;
    @SerializedName("banners") private final List<String> bannersRaw;
    @SerializedName("planes") private final List<CanalPlan> planes;

    public Canal(String aliasRaw, int cantidadSuscripciones, int cantidadSuscripcionesPlanes,
            String descripcionRaw, String fechaCreacionRaw, String fechaPublicadoRaw, int id,
            String nombreRaw, List<String> palabraClaveRaw, int prioridad, boolean publicado,
            double score, String slugUrlRaw, String tipoRaw, String urlAvatarRaw,
            String urlImagenRaw, List<String> bannersRaw, List<CanalPlan> planes) {
        this.aliasRaw = aliasRaw;
        this.cantidadSuscripciones = cantidadSuscripciones;
        this.cantidadSuscripcionesPlanes = cantidadSuscripcionesPlanes;
        this.descripcionRaw = descripcionRaw;
        this.fechaCreacionRaw = fechaCreacionRaw;
        this.fechaPublicadoRaw = fechaPublicadoRaw;
        this.id = id;
        this.nombreRaw = nombreRaw;
        this.palabraClaveRaw = palabraClaveRaw;
        this.prioridad = prioridad;
        this.publicado = publicado;
        this.score = score;
        this.slugUrlRaw = slugUrlRaw;
        this.tipoRaw = tipoRaw;
        this.urlAvatarRaw = urlAvatarRaw;
        this.urlImagenRaw = urlImagenRaw;
        this.bannersRaw = bannersRaw;
        this.planes = planes;
    }

    private static String orEmpty(String value) {
        return value == null ? "" : value;
    }

    private static <E> List<E> filterNotNull(List<E> list) {
        List<E> source = list == null ? Collections.emptyList() : list;
        ArrayList<E> result = new ArrayList<>();
        for (E item : source) {
            if (item != null) {
                result.add(item);
            }
        }
        return result;
    }

    public String getAlias() { return orEmpty(aliasRaw); }
    public List<String> getBanners() { return bannersRaw == null ? Collections.emptyList() : bannersRaw; }
    public int getCantidadSuscripciones() { return cantidadSuscripciones; }
    public int getCantidadSuscripcionesPlanes() { return cantidadSuscripcionesPlanes; }
    public String getDescripcion() { return orEmpty(descripcionRaw); }
    public String getFechaCreacion() { return orEmpty(fechaCreacionRaw); }
    public String getFechaPublicado() { return orEmpty(fechaPublicadoRaw); }
    public int getId() { return id; }
    public String getNombre() { return orEmpty(nombreRaw); }
    public List<String> getPalabraClave() { return filterNotNull(palabraClaveRaw); }
    public List<CanalPlan> getPlanes() { return planes; }
    public List<CanalPlan> getPlanesFiltered() { return filterNotNull(planes); }
    public int getPrioridad() { return prioridad; }
    public boolean getPublicado() { return publicado; }
    public double getScore() { return score; }
    public String getSlugUrl() { return orEmpty(slugUrlRaw); }
    public String getTipo() { return orEmpty(tipoRaw); }
    public String getUrlAvatar() { return orEmpty(urlAvatarRaw); }
    public String getUrlImagen() { return orEmpty(urlImagenRaw); }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Canal canal)) {
            return false;
        }
        return Objects.equals(aliasRaw, canal.aliasRaw)
                && cantidadSuscripciones == canal.cantidadSuscripciones
                && cantidadSuscripcionesPlanes == canal.cantidadSuscripcionesPlanes
                && Objects.equals(descripcionRaw, canal.descripcionRaw)
                && Objects.equals(fechaCreacionRaw, canal.fechaCreacionRaw)
                && Objects.equals(fechaPublicadoRaw, canal.fechaPublicadoRaw)
                && id == canal.id
                && Objects.equals(nombreRaw, canal.nombreRaw)
                && Objects.equals(palabraClaveRaw, canal.palabraClaveRaw)
                && prioridad == canal.prioridad
                && publicado == canal.publicado
                && Double.compare(score, canal.score) == 0
                && Objects.equals(slugUrlRaw, canal.slugUrlRaw)
                && Objects.equals(tipoRaw, canal.tipoRaw)
                && Objects.equals(urlAvatarRaw, canal.urlAvatarRaw)
                && Objects.equals(urlImagenRaw, canal.urlImagenRaw)
                && Objects.equals(bannersRaw, canal.bannersRaw)
                && Objects.equals(planes, canal.planes);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(aliasRaw);
        result = result * 31 + Integer.hashCode(cantidadSuscripciones);
        result = result * 31 + Integer.hashCode(cantidadSuscripcionesPlanes);
        result = result * 31 + Objects.hashCode(descripcionRaw);
        result = result * 31 + Objects.hashCode(fechaCreacionRaw);
        result = result * 31 + Objects.hashCode(fechaPublicadoRaw);
        result = result * 31 + Integer.hashCode(id);
        result = result * 31 + Objects.hashCode(nombreRaw);
        result = result * 31 + Objects.hashCode(palabraClaveRaw);
        result = result * 31 + Integer.hashCode(prioridad);
        result = result * 31 + Boolean.hashCode(publicado);
        result = result * 31 + Double.hashCode(score);
        result = result * 31 + Objects.hashCode(slugUrlRaw);
        result = result * 31 + Objects.hashCode(tipoRaw);
        result = result * 31 + Objects.hashCode(urlAvatarRaw);
        result = result * 31 + Objects.hashCode(urlImagenRaw);
        result = result * 31 + Objects.hashCode(bannersRaw);
        return result * 31 + Objects.hashCode(planes);
    }

    @Override
    public String toString() {
        return "Canal(aliasRaw=" + aliasRaw
                + ", cantidadSuscripciones=" + cantidadSuscripciones
                + ", cantidadSuscripcionesPlanes=" + cantidadSuscripcionesPlanes
                + ", descripcionRaw=" + descripcionRaw
                + ", fechaCreacionRaw=" + fechaCreacionRaw
                + ", fechaPublicadoRaw=" + fechaPublicadoRaw
                + ", id=" + id
                + ", nombreRaw=" + nombreRaw
                + ", palabraClaveRaw=" + palabraClaveRaw
                + ", prioridad=" + prioridad
                + ", publicado=" + publicado
                + ", score=" + score
                + ", slugUrlRaw=" + slugUrlRaw
                + ", tipoRaw=" + tipoRaw
                + ", urlAvatarRaw=" + urlAvatarRaw
                + ", urlImagenRaw=" + urlImagenRaw
                + ", bannersRaw=" + bannersRaw
                + ", planes=" + planes + ")";
    }
}
