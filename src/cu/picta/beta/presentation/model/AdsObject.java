package cu.picta.beta.presentation.model;

import androidx.media3.common.MediaItem;
import defpackage.a34;
import defpackage.d26;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.fb2;
import defpackage.k05;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import defpackage.u5;
import defpackage.xz2;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcu/picta/beta/presentation/model/AdsObject;", MediaItem.DEFAULT_MEDIA_ID, "<init>", "()V", MediaItem.DEFAULT_MEDIA_ID, "JSON", "Ljava/lang/String;", "Lfb2;", "gson", "Lfb2;", "getGson", "()Lfb2;", "Ljava/lang/reflect/Type;", "listType", "Ljava/lang/reflect/Type;", "getListType", "()Ljava/lang/reflect/Type;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "Lokhttp3/Request;", "request", "Lokhttp3/Request;", "getRequest", "()Lokhttp3/Request;", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/presentation/model/AdsObject$a;", "adsList$delegate", "Lxz2;", "getAdsList", "()Ljava/util/List;", "adsList", "a", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdsObject {
    public static final int $stable;
    public static final String JSON = "\n  [\n    { id:'41663', type: 'external', title: 'ToDus', desciption: 'Cliente de mensajería colaborativa: ToDus', link_title: 'Descarga la aplicación', url_imagen: \"https://www.picta.cu/imagen/img_KmMRAdp.jpeg\", slug_url: \"https://apklis.cu/application/cu.todus.android\", url: 'https://www.picta.cu/videos/2c65a0549c9243a5b378bede6e116195/manifest.mpd', m3u8: 'https://www.picta.cu/videos/2c65a0549c9243a5b378bede6e116195/master.m3u8'},\n    { id:'41664', type: 'external', title: 'Apklis', desciption: 'Un acercamiento a la tienda cubana de aplicaciones para dispositivos con sistema Android.', link_title: 'Descarga la aplicación', url_imagen: \"https://www.picta.cu/imagen/img_35WOzRd.jpeg\", slug_url: \"https://apklis.cu/application/cu.uci.android.apklis\", url: 'https://www.picta.cu/videos/ece0601b894d4bdba15258639971de26/manifest.mpd', m3u8: 'https://www.picta.cu/videos/ece0601b894d4bdba15258639971de26/master.m3u8'},\n    { id:'52590', type: 'picta-movie', title: 'Corazón Blanco', url_imagen: \"https://www.picta.cu/imagen/img_QbOGEL4.jpeg\", slug_url: \"corazon-blanco-m8mvkjmnb4rwidja\", url: 'https://videos.picta.cu/videos/cf6e3b7ddc9c4c918e01627679240b37/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/cf6e3b7ddc9c4c918e01627679240b37/master.m3u8'},\n    { id:'54723', type: 'external', title: 'Feria del Libro 2026', desciption: 'Feria Internacional del Libro de La Habana 2026', link_title: 'Compra tu entrada', url_imagen: \"https://www.picta.cu/imagen/thumbnail_1769828000047.jpg\", slug_url: \"https://eventos.z17.cu/events/feria-del-libro?mtm_campaign=Feria%20del%20libro%202026&mtm_kwd=feria%2Clibro%2Cfilhcuba\", url: 'https://videos.picta.cu/videos/3263514b0cae43978a451a58c98060f3/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/3263514b0cae43978a451a58c98060f3/master.m3u8'},\n    { id:'42293', type: 'picta-serie', title: 'Rompiendo el silencio', url_imagen: \"https://www.picta.cu/imagen/img_QtAJPVB.jpeg\", slug_url: \"Rompiendo el silencio\", url: 'https://videos.picta.cu/videos/a7f2ac7bba5042c58e4557daa80c4c02/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/a7f2ac7bba5042c58e4557daa80c4c02/master.m3u8'},\n    { id:'42165', type: 'picta-serie', title: 'UNO', url_imagen: \"https://www.picta.cu/imagen/img_i7DQPZM.jpeg\", slug_url: \"UNO\", url: 'https://videos.picta.cu/videos/ece7296b5dc34434a870176ddb161ca5/manifest.mpd', m3u8: 'https://videos.picta.cu/videos/ece7296b5dc34434a870176ddb161ca5/master.m3u8'}\n  ]\n";

    /* JADX INFO: renamed from: adsList$delegate, reason: from kotlin metadata */
    private static final xz2 adsList;
    private static final OkHttpClient client;
    private static final Request request;
    public static final AdsObject INSTANCE = new AdsObject();
    private static final fb2 gson = new fb2();
    private static final Type listType = new AdsObject$listType$1().getType();

    /* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcu/picta/beta/presentation/model/AdsObject$a;", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "desciption", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "id", "b", "linkTitle", "c", "m3u8", "d", "slugUrl", "e", "title", "f", "type", "g", "url", "h", "urlImagen", "getUrlImagen", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class a {

        @dj5("desciption")
        private final String desciption;

        @dj5("id")
        private final String id;

        @dj5("link_title")
        private final String linkTitle;

        @dj5("m3u8")
        private final String m3u8;

        @dj5("slug_url")
        private final String slugUrl;

        @dj5("title")
        private final String title;

        @dj5("type")
        private final String type;

        @dj5("url")
        private final String url;

        @dj5("url_imagen")
        private final String urlImagen;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDesciption() {
            return this.desciption;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLinkTitle() {
            return this.linkTitle;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getM3u8() {
            return this.m3u8;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSlugUrl() {
            return this.slugUrl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return qs2.H(this.desciption, aVar.desciption) && qs2.H(this.id, aVar.id) && qs2.H(this.linkTitle, aVar.linkTitle) && qs2.H(this.m3u8, aVar.m3u8) && qs2.H(this.slugUrl, aVar.slugUrl) && qs2.H(this.title, aVar.title) && qs2.H(this.type, aVar.type) && qs2.H(this.url, aVar.url) && qs2.H(this.urlImagen, aVar.urlImagen);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final int hashCode() {
            String str = this.desciption;
            int iK = sn3.k(this.id, (str == null ? 0 : str.hashCode()) * 31, 31);
            String str2 = this.linkTitle;
            return this.urlImagen.hashCode() + sn3.k(this.url, sn3.k(this.type, sn3.k(this.title, sn3.k(this.slugUrl, sn3.k(this.m3u8, (iK + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            String str = this.desciption;
            String str2 = this.id;
            String str3 = this.linkTitle;
            String str4 = this.m3u8;
            String str5 = this.slugUrl;
            String str6 = this.title;
            String str7 = this.type;
            String str8 = this.url;
            String str9 = this.urlImagen;
            StringBuilder sbO = mk3.o("ADSItem(desciption=", str, ", id=", str2, ", linkTitle=");
            dt0.x(sbO, str3, ", m3u8=", str4, ", slugUrl=");
            dt0.x(sbO, str5, ", title=", str6, ", type=");
            dt0.x(sbO, str7, ", url=", str8, ", urlImagen=");
            return mk3.l(sbO, str9, ")");
        }
    }

    static {
        a34 a34Var = new a34();
        a34Var.a();
        a34Var.b(30L);
        a34Var.c(60L);
        a34Var.d(30L);
        client = new OkHttpClient(a34Var);
        request = new Request.Builder().url("https://www.picta.cu/ads.json").addHeader("Content-Type", "application/json").addHeader("Accept", "application/json").build();
        adsList = new d26(new u5(2));
        $stable = 8;
    }

    private AdsObject() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List adsList_delegate$lambda$0() {
        try {
            Response responseG = ((k05) client.newCall(request)).g();
            return responseG.A ? (List) gson.e(responseG.getBody().f(), listType) : (List) gson.e(JSON, listType);
        } catch (Exception unused) {
            return (List) gson.e(JSON, listType);
        }
    }

    public final List<a> getAdsList() {
        Object value = adsList.getValue();
        value.getClass();
        return (List) value;
    }

    public final OkHttpClient getClient() {
        return client;
    }

    public final fb2 getGson() {
        return gson;
    }

    public final Type getListType() {
        return listType;
    }

    public final Request getRequest() {
        return request;
    }
}
