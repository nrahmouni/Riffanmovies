package j3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class q0 {
    public static final q0 b = new q0(0);
    public final int a;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && q0.class == obj.getClass() && this.a == ((q0) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public q0(int i) {
        this.a = i;
    }
}
