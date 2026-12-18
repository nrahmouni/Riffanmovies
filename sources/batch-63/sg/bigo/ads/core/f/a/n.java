package sg.bigo.ads.core.f.a;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class n {
    private boolean a;
    public final String b;
    public boolean c;
    public boolean d;

    public n(@NonNull String str) {
        this.d = false;
        this.a = true;
        this.b = str;
    }

    public n(@NonNull String str, byte b) {
        this(str);
        this.d = true;
    }

    public String toString() {
        return "{\"Content\":\"" + this.b + "\"}";
    }
}
