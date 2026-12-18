package a5;

import androidx.annotation.Nullable;
import e5.h0;
import j3.q0;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e {
    public final int a;
    public final q0[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f10c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11d;

    public boolean a(@Nullable e eVar) {
        if (eVar == null || eVar.f10c.a != this.f10c.a) {
            return false;
        }
        for (int i = 0; i < this.f10c.a; i++) {
            if (!b(eVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(@Nullable e eVar, int i) {
        return eVar != null && h0.c(this.b[i], eVar.b[i]) && h0.c(this.f10c.a(i), eVar.f10c.a(i));
    }

    public boolean c(int i) {
        return this.b[i] != null;
    }

    public e(q0[] q0VarArr, com.google.android.exoplayer2.trackselection.c[] cVarArr, Object obj) {
        this.b = q0VarArr;
        this.f10c = new c(cVarArr);
        this.f11d = obj;
        this.a = q0VarArr.length;
    }
}
