package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N9 extends Ic {
    public final h d;
    public final x0 e;
    public InMobiAdRequestStatus f;
    public final f5 g;
    public final WeakReference h;

    public final /* bridge */ /* synthetic */ void a(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N9(Q0 q0, h hVar, x0 x0Var, InMobiAdRequestStatus inMobiAdRequestStatus, f5 f5Var) {
        super(q0, (byte) 1);
        wh.p.g(q0, "adUnit");
        wh.p.g(hVar, "ad");
        wh.p.g(x0Var, "adSet");
        wh.p.g(inMobiAdRequestStatus, "status");
        this.d = hVar;
        this.e = x0Var;
        this.f = inMobiAdRequestStatus;
        this.g = f5Var;
        this.h = new WeakReference(q0);
    }

    public final void a(boolean z) {
        f5 f5Var = this.g;
        if (f5Var != null) {
            ((g5) f5Var).c("ParseAdResponseWorker", "onComplete result - " + z);
        }
        Q0 q0 = (Q0) this.h.get();
        if (q0 != null) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((g5) f5Var2).c("ParseAdResponseWorker", "updating vitals in logger");
            }
            q0.a(z, this.f);
            return;
        }
        f5 f5Var3 = this.g;
        if (f5Var3 != null) {
            ((g5) f5Var3).b("ParseAdResponseWorker", "onComplete - adunit is null");
        }
    }

    public final void c() {
        super.c();
        this.f = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(false);
    }

    public final void a() {
        f5 f5Var = this.g;
        if (f5Var != null) {
            ((g5) f5Var).c("ParseAdResponseWorker", "execute task");
        }
        Q0 q0 = (Q0) this.h.get();
        if (q0 == null) {
            f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("ParseAdResponseWorker", "adUnit is null. fail.");
            }
            b(Boolean.FALSE);
            return;
        }
        if (this.e.n()) {
            f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((g5) f5Var3).c("ParseAdResponseWorker", "parsing for ad pods");
            }
            LinkedList linkedListF = this.e.f();
            h hVar = (h) linkedListF.getFirst();
            wh.p.d(hVar);
            if (q0.a(hVar, 0, true)) {
                f5 f5Var4 = this.g;
                if (f5Var4 != null) {
                    ((g5) f5Var4).c("ParseAdResponseWorker", "parse success for ad index 0");
                }
                ListIterator listIterator = linkedListF.listIterator(1);
                wh.p.f(listIterator, "listIterator(...)");
                while (listIterator.hasNext()) {
                    h hVar2 = (h) listIterator.next();
                    if (!q0.a(hVar2, linkedListF.indexOf(hVar2), false)) {
                        f5 f5Var5 = this.g;
                        if (f5Var5 != null) {
                            ((g5) f5Var5).b("ParseAdResponseWorker", "parseAdResponse fail for index - " + linkedListF.indexOf(hVar2));
                        }
                        listIterator.remove();
                    } else {
                        f5 f5Var6 = this.g;
                        if (f5Var6 != null) {
                            ((g5) f5Var6).c("ParseAdResponseWorker", "parseAdResponse success for index - " + linkedListF.indexOf(hVar2));
                        }
                    }
                }
                b(Boolean.TRUE);
                return;
            }
            f5 f5Var7 = this.g;
            if (f5Var7 != null) {
                ((g5) f5Var7).b("ParseAdResponseWorker", "didParseAdResponseAndExtractData failed");
            }
            b(Boolean.FALSE);
            return;
        }
        f5 f5Var8 = this.g;
        if (f5Var8 != null) {
            ((g5) f5Var8).c("ParseAdResponseWorker", "parsing for single ad");
        }
        b(Boolean.valueOf(q0.a(this.d, 0, true)));
    }
}
