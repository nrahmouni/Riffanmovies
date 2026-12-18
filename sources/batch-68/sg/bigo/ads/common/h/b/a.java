package sg.bigo.ads.common.h.b;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a {
    public String a;
    public sg.bigo.ads.common.h.a b;
    public d c;
    public float d;
    public int e;
    public String f;

    public a(@NonNull sg.bigo.ads.common.h.a aVar) {
        this.b = aVar;
        this.a = aVar.a;
    }

    public final void a(long j2) {
        this.b.i = j2;
    }

    public final void b(long j2) {
        this.b.g = j2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != a.class) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.b.d.equals(aVar.b.d) && this.b.c.equals(aVar.b.c);
    }

    public String toString() {
        return this.b.toString();
    }
}
