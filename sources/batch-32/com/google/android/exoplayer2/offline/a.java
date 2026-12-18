package com.google.android.exoplayer2.offline;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.scheduler.Requirements;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: DownloadManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public static final Requirements l = new Requirements(1);
    public final Context a;
    public final h4.a.c b;
    public final CopyOnWriteArraySet<InterfaceC0019a> c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public List<f4.a> j;
    public h4.a k;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DownloadManager.java */
    public interface InterfaceC0019a {
        default void a(a aVar, Requirements requirements, int i) {
        }

        default void b(a aVar, boolean z) {
        }
    }

    public void k() {
        o(true);
    }

    public void n() {
        o(false);
    }

    public void a(DownloadRequest downloadRequest, int i) {
        this.d++;
        throw null;
    }

    public void b(InterfaceC0019a interfaceC0019a) {
        this.c.add(interfaceC0019a);
    }

    public List<f4.a> c() {
        return this.j;
    }

    public boolean d() {
        return this.g;
    }

    public Requirements e() {
        return this.k.f();
    }

    public boolean f() {
        return this.e == 0 && this.d == 0;
    }

    public boolean g() {
        return this.f;
    }

    public boolean h() {
        return this.i;
    }

    public final void i() {
        Iterator<InterfaceC0019a> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b(this, this.i);
        }
    }

    public void l() {
        this.d++;
        throw null;
    }

    public void m(String str) {
        this.d++;
        throw null;
    }

    public final void o(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        this.d++;
        throw null;
    }

    public void p(Requirements requirements) {
        if (requirements.equals(this.k.f())) {
            return;
        }
        this.k.j();
        h4.a aVar = new h4.a(this.a, this.b, requirements);
        this.k = aVar;
        j(this.k, aVar.i());
    }

    public void q(@Nullable String str, int i) {
        this.d++;
        throw null;
    }

    public final boolean r() {
        boolean z;
        if (!this.g && this.h != 0) {
            int i = 0;
            while (true) {
                if (i >= this.j.size()) {
                    z = false;
                    break;
                }
                if (this.j.get(i).a == 0) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = this.i != z;
        this.i = z;
        return z2;
    }

    public final void j(h4.a aVar, int i) {
        Requirements requirementsF = aVar.f();
        if (this.h == i) {
            boolean zR = r();
            Iterator<InterfaceC0019a> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a(this, requirementsF, i);
            }
            if (zR) {
                i();
                return;
            }
            return;
        }
        this.h = i;
        this.d++;
        throw null;
    }
}
