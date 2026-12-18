package ha;

import android.content.Context;
import c5.f;
import com.google.android.exoplayer2.upstream.c;
import q.b;

/* JADX INFO: compiled from: Data2Source.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a implements b {
    public Context a;

    public f.a a() {
        return new c(this.a.getPackageName(), null, 8000, 8000, true);
    }

    public a(Context context) {
        this.a = context;
    }
}
