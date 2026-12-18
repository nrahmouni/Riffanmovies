package sg.bigo.ads.api.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.api.core.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<T extends Ad, U extends sg.bigo.ads.api.core.c> implements Ad, d<T> {

    @NonNull
    public final sg.bigo.ads.api.b Q;

    @NonNull
    public sg.bigo.ads.common.v.a R;
    public a T;
    public int N = 0;
    public int O = 0;
    public int P = 0;
    public int S = sg.bigo.ads.common.v.a.a;
    public int U = 0;
    public final p V = new p();

    /* JADX INFO: renamed from: sg.bigo.ads.api.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0011a {
        void a(sg.bigo.ads.api.core.d dVar);

        void b();
    }

    public a(@NonNull sg.bigo.ads.api.b bVar) {
        this.Q = bVar;
    }

    public final a I() {
        return this.T;
    }

    @Nullable
    public final q J() {
        sg.bigo.ads.api.core.c cVarF = f();
        if (cVarF != null) {
            return cVarF.Y();
        }
        return null;
    }

    public final int K() {
        return this.S;
    }

    @NonNull
    public final sg.bigo.ads.api.b L() {
        return this.Q;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Ad ad) {
        if (ad == null) {
            return 1;
        }
        return g() >= (ad instanceof a ? ((a) ad).g() : 0.0d) ? 1 : -1;
    }

    public void a(int i) {
        this.O = i;
    }

    public abstract void a(int i, int i2, String str);

    public void a(String str, String str2, int i) {
    }

    public void a(boolean z, boolean z2) {
        int i;
        if (z2) {
            i = 1;
        } else {
            i = !z ? 2 : 3;
        }
        this.N = i;
    }

    public abstract void b();

    public void b(int i) {
        this.P = i;
    }

    public int b_() {
        int i = this.U + 1;
        this.U = i;
        return i;
    }

    public abstract void c();

    public void c(int i) {
        this.S = i;
    }

    public p c_() {
        return this.V;
    }

    public abstract String d();

    public abstract long e();

    @NonNull
    public abstract U f();

    public double g() {
        AdBid bid = getBid();
        return bid != null ? bid.getPrice() : (sg.bigo.ads.common.j.a.a(d(), e()) * 1.0d) / 1.0E8d;
    }
}
