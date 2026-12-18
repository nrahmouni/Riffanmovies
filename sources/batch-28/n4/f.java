package n4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.d0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsExtractorFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface f {
    public static final f a = new c();

    a a(@Nullable o3.g gVar, Uri uri, Format format, @Nullable List<Format> list, d0 d0Var, Map<String, List<String>> map, o3.h hVar) throws InterruptedException, IOException;

    /* JADX INFO: compiled from: HlsExtractorFactory.java */
    public static final class a {
        public final o3.g a;
        public final boolean b;
        public final boolean c;

        public a(o3.g gVar, boolean z, boolean z2) {
            this.a = gVar;
            this.b = z;
            this.c = z2;
        }
    }
}
