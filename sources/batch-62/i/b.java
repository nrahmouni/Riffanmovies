package i;

import android.view.View;
import com.yk.e.I1I;

/* JADX INFO: compiled from: AdCacheData.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements Comparable<b> {
    public double a = -1.0d;
    public j.a b;
    public j.g c;
    public View d;

    public final double a() {
        return this.a;
    }

    public final j.a b() {
        return this.b;
    }

    public final View c() {
        return this.d;
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        return Double.compare(bVar.a, this.a);
    }

    public final j.g d() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("AdCacheData{revenue=");
        sbIL1Iii.append(this.a);
        sbIL1Iii.append(", adLoader=");
        sbIL1Iii.append(this.b);
        sbIL1Iii.append(", sliceLoader=");
        sbIL1Iii.append(this.c);
        sbIL1Iii.append(", view=");
        sbIL1Iii.append(this.d);
        sbIL1Iii.append('}');
        return sbIL1Iii.toString();
    }
}
