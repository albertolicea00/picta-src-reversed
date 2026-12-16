package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0003JF\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcu/picta/beta/data/remote/model/ApiResponse;", "T", MediaItem.DEFAULT_MEDIA_ID, "count", MediaItem.DEFAULT_MEDIA_ID, "next", "previus", "results", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getCount", "()I", "getNext", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrevius", "getResults", "()Ljava/util/List;", "hasPrevious", MediaItem.DEFAULT_MEDIA_ID, "hasNext", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcu/picta/beta/data/remote/model/ApiResponse;", "equals", "other", "hashCode", "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ApiResponse<T> {
    public static final int $stable = 8;
    private final int count;
    private final Integer next;
    private final Integer previus;
    private final List<T> results;

    /* JADX WARN: Multi-variable type inference failed */
    public ApiResponse(int i, Integer num, Integer num2, List<? extends T> list) {
        list.getClass();
        this.count = i;
        this.next = num;
        this.previus = num2;
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, int i, Integer num, Integer num2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = apiResponse.count;
        }
        if ((i2 & 2) != 0) {
            num = apiResponse.next;
        }
        if ((i2 & 4) != 0) {
            num2 = apiResponse.previus;
        }
        if ((i2 & 8) != 0) {
            list = apiResponse.results;
        }
        return apiResponse.copy(i, num, num2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPrevius() {
        return this.previus;
    }

    public final List<T> component4() {
        return this.results;
    }

    public final ApiResponse<T> copy(int count, Integer next, Integer previus, List<? extends T> results) {
        results.getClass();
        return new ApiResponse<>(count, next, previus, results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiResponse)) {
            return false;
        }
        ApiResponse apiResponse = (ApiResponse) other;
        return this.count == apiResponse.count && qs2.H(this.next, apiResponse.next) && qs2.H(this.previus, apiResponse.previus) && qs2.H(this.results, apiResponse.results);
    }

    public final int getCount() {
        return this.count;
    }

    public final Integer getNext() {
        return this.next;
    }

    public final Integer getPrevius() {
        return this.previus;
    }

    public final List<T> getResults() {
        return this.results;
    }

    public final boolean hasNext() {
        return this.next != null;
    }

    public final boolean hasPrevious() {
        return this.previus != null;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.count) * 31;
        Integer num = this.next;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.previus;
        return this.results.hashCode() + ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "ApiResponse(count=" + this.count + ", next=" + this.next + ", previus=" + this.previus + ", results=" + this.results + ")";
    }
}
