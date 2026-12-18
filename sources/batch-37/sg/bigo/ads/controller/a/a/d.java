package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.a.j;
import sg.bigo.ads.common.l;
import sg.bigo.ads.common.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d implements sg.bigo.ads.common.f, l {
    public int a = 3;
    public int b = 2;
    public int c = 12;
    public int d = 3;
    public int e = 3;
    public int f = 10;
    public int g = 5;
    private sg.bigo.ads.api.a.h h;

    public d(sg.bigo.ads.api.a.h hVar) {
        this.h = hVar;
    }

    private boolean a(int i) {
        sg.bigo.ads.api.a.h hVar = this.h;
        j jVarN = hVar != null ? hVar.n() : null;
        if (jVarN != null) {
            return jVarN.a(i);
        }
        return false;
    }

    public final int a() {
        return this.a;
    }

    public final void a(@NonNull Parcel parcel) {
        synchronized (this) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }
    }

    public final void b(@NonNull Parcel parcel) {
        this.a = n.a(parcel, 3);
        this.b = n.a(parcel, 2);
        this.c = n.a(parcel, 12);
        this.d = n.a(parcel, 3);
        this.e = n.a(parcel, 3);
        this.f = n.a(parcel, 10);
        this.g = n.a(parcel, 5);
    }

    public final boolean b() {
        return a(13);
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return a(13);
    }

    public final int e() {
        return this.c;
    }

    public final boolean f() {
        return a(10);
    }

    public final int g() {
        return this.d;
    }

    public final boolean h() {
        return a(11);
    }

    public final int i() {
        return this.e;
    }

    public final boolean j() {
        return a(12);
    }

    public final int k() {
        return this.f;
    }

    public final boolean l() {
        return a(11);
    }

    public final int m() {
        return this.g;
    }

    public final boolean n() {
        return a(12);
    }

    public final boolean o() {
        return a(18);
    }

    public final boolean p() {
        return a(13);
    }

    @NonNull
    public final String toString() {
        return super.toString();
    }
}
