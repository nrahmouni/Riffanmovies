package f4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import f4.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: FilteringManifestParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e<T extends d<T>> implements com.google.android.exoplayer2.upstream.e.a<T> {
    public final com.google.android.exoplayer2.upstream.e.a<? extends T> a;

    @Nullable
    public final List<StreamKey> b;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = (T) this.a.parse(uri, inputStream);
        List<StreamKey> list = this.b;
        return (list == null || list.isEmpty()) ? t : (T) t.copy(this.b);
    }

    public e(com.google.android.exoplayer2.upstream.e.a<? extends T> aVar, @Nullable List<StreamKey> list) {
        this.a = aVar;
        this.b = list;
    }
}
