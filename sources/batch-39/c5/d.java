package c5;

import androidx.annotation.Nullable;
import e5.h0;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class d implements f {
    public final boolean a;
    public final ArrayList<q> b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14c;

    @Nullable
    public h d;

    public final void e(h hVar) {
        for (int i = 0; i < this.f14c; i++) {
            this.b.get(i).a(this, hVar, this.a);
        }
    }

    @Override // c5.f
    public final void a(q qVar) {
        if (this.b.contains(qVar)) {
            return;
        }
        this.b.add(qVar);
        this.f14c++;
    }

    public final void c(int i) {
        h hVar = (h) h0.i(this.d);
        for (int i2 = 0; i2 < this.f14c; i2++) {
            this.b.get(i2).d(this, hVar, this.a, i);
        }
    }

    public final void d() {
        h hVar = (h) h0.i(this.d);
        for (int i = 0; i < this.f14c; i++) {
            this.b.get(i).e(this, hVar, this.a);
        }
        this.d = null;
    }

    public final void f(h hVar) {
        this.d = hVar;
        for (int i = 0; i < this.f14c; i++) {
            this.b.get(i).b(this, hVar, this.a);
        }
    }

    public d(boolean z) {
        this.a = z;
    }
}
