package cu.picta.beta.presentation.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Kotlin {@code object} that loads the promoted items list. The list is a
 * lazy delegate: it fetches https://www.picta.cu/ads.json and falls back to
 * the bundled {@link #JSON} when the response is not successful or any
 * exception is thrown. Obfuscated types: fb2 = Gson (embedded 2.13.1),
 * xz2 = kotlin.Lazy, d26 = SynchronizedLazyImpl (from {@code lazy {}}),
 * a34 = OkHttpClient.Builder, k05 = RealCall.
 */
public final class AdsObject {
    public static final int $stable;
    public static final String JSON = "\n  [\n    { id:'41663', type: 'external', title: 'ToDus', desciption: 'Cliente de mensajería colaborativa: ToDus', link_title: 'Descarga la aplicación', url_imagen: \"https://www.picta.cu/imagen/img_KmMRAdp.jpeg\", slug_url: \"https://apklis.cu/application/cu.todus.android\", url: 'https://www.picta.cu/videos/2c65a0549c9243a5b378bede6e116195/manifest.mpd', m3u8: 'https://www.picta.cu/videos/2c65a0549c9243a5b378bede6e116195/master.m3u8'},\n    { id:'41664', type: 'external', title: 'Apklis', desciption: 'Un acercamiento a la tienda cubana de aplicaciones para dispositivos con sistema Android.', link_title: 'Descarga la aplicación', url_imagen: \"https://www.picta.cu/imagen/img_35WOzRd.jpeg\", slug_url: \"https://apklis.cu/application/cu.uci.android.apklis\", url: 'https://www.picta.cu/videos/ece0601b894d4bdba15258639971de26/manifest.mpd', m3u8: 'https://www.picta.cu/videos/ece0601b894d4bdba15258639971de26/master.m3u8'},\n    { id:'52590', type: 'picta-movie', title: 'Corazón Blanco', url_imagen: \"https://www.picta.cu/imagen/img_QbOGEL4.jpeg\", slug_url: \"corazon-blanco-m8mvkjmnb4rwidja\", url: 'https://videos.picta.cu/videos/cf6e3b7ddc9c4c918e01627679240b37/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/cf6e3b7ddc9c4c918e01627679240b37/master.m3u8'},\n    { id:'54723', type: 'external', title: 'Feria del Libro 2026', desciption: 'Feria Internacional del Libro de La Habana 2026', link_title: 'Compra tu entrada', url_imagen: \"https://www.picta.cu/imagen/thumbnail_1769828000047.jpg\", slug_url: \"https://eventos.z17.cu/events/feria-del-libro?mtm_campaign=Feria%20del%20libro%202026&mtm_kwd=feria%2Clibro%2Cfilhcuba\", url: 'https://videos.picta.cu/videos/3263514b0cae43978a451a58c98060f3/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/3263514b0cae43978a451a58c98060f3/master.m3u8'},\n    { id:'42293', type: 'picta-serie', title: 'Rompiendo el silencio', url_imagen: \"https://www.picta.cu/imagen/img_QtAJPVB.jpeg\", slug_url: \"Rompiendo el silencio\", url: 'https://videos.picta.cu/videos/a7f2ac7bba5042c58e4557daa80c4c02/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/a7f2ac7bba5042c58e4557daa80c4c02/master.m3u8'},\n    { id:'42165', type: 'picta-serie', title: 'UNO', url_imagen: \"https://www.picta.cu/imagen/img_i7DQPZM.jpeg\", slug_url: \"UNO\", url: 'https://videos.picta.cu/videos/ece7296b5dc34434a870176ddb161ca5/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/ece7296b5dc34434a870176ddb161ca5/master.m3u8'}\n  ]\n";

    private static final Lazy<List<ADSItem>> adsList;
    private static final OkHttpClient client;
    private static final Request request;
    public static final AdsObject INSTANCE = new AdsObject();
    private static final Gson gson = new Gson();
    private static final Type listType = new TypeToken<List<ADSItem>>() {}.getType();

    /** Kotlin data class (obfuscated {@code a}); the name comes from its toString. */
    public record ADSItem(
            @SerializedName("desciption") String desciption,
            @SerializedName("id") String id,
            @SerializedName("link_title") String linkTitle,
            @SerializedName("m3u8") String m3u8,
            @SerializedName("slug_url") String slugUrl,
            @SerializedName("title") String title,
            @SerializedName("type") String type,
            @SerializedName("url") String url,
            @SerializedName("url_imagen") String urlImagen) {
        public ADSItem {
            Objects.requireNonNull(id);
            Objects.requireNonNull(m3u8);
            Objects.requireNonNull(slugUrl);
            Objects.requireNonNull(title);
            Objects.requireNonNull(type);
            Objects.requireNonNull(url);
            Objects.requireNonNull(urlImagen);
        }
    }

    static {
        // a34.a()..d(): callTimeout, connectTimeout, readTimeout, writeTimeout,
        // inferred from the order of OkHttpClient's timeout fields.
        client = new OkHttpClient.Builder()
                .callTimeout(60L, TimeUnit.SECONDS)
                .connectTimeout(30L, TimeUnit.SECONDS)
                .readTimeout(60L, TimeUnit.SECONDS)
                .writeTimeout(30L, TimeUnit.SECONDS)
                .build();
        request = new Request.Builder()
                .url("https://www.picta.cu/ads.json")
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .build();
        adsList = LazyKt.lazy(AdsObject::adsList_delegate$lambda$0);
        $stable = 8;
    }

    private AdsObject() {
    }

    private static List<ADSItem> adsList_delegate$lambda$0() {
        try {
            Response response = client.newCall(request).execute();
            return response.isSuccessful()
                    ? gson.fromJson(response.body().string(), listType)
                    : gson.fromJson(JSON, listType);
        } catch (Exception unused) {
            return gson.fromJson(JSON, listType);
        }
    }

    public List<ADSItem> getAdsList() {
        return Objects.requireNonNull(adsList.getValue());
    }

    public OkHttpClient getClient() {
        return client;
    }

    public Gson getGson() {
        return gson;
    }

    public Type getListType() {
        return listType;
    }

    public Request getRequest() {
        return request;
    }
}
