package l3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n {
    public final int a;
    public final float b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.a == nVar.a && Float.compare(nVar.b, this.b) == 0;
    }

    public int hashCode() {
        return ((527 + this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public n(int i, float f) {
        this.a = i;
        this.b = f;
    }
}
