package sg.bigo.ads.core.f.a;

import androidx.annotation.NonNull;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i {

    @NonNull
    public final Node a;

    public i(@NonNull Node node) {
        this.a = node;
    }

    public final String a() {
        return sg.bigo.ads.core.f.a.e(this.a, "type");
    }

    public final String b() {
        return sg.bigo.ads.core.f.a.b(this.a);
    }

    public final int c() {
        return sg.bigo.ads.core.f.a.d(this.a, "fileSize").intValue();
    }

    public final int d() {
        return sg.bigo.ads.core.f.a.d(this.a, "bitrate").intValue();
    }

    public final String e() {
        return sg.bigo.ads.core.f.a.e(this.a, "md5");
    }
}
