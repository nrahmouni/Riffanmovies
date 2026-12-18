package o8;

import am.c;
import jl.d;
import org.fourthline.cling.model.message.UpnpResponse;
import ql.l;

/* JADX INFO: compiled from: ClingPlayControl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public int a = 3;

    /* JADX INFO: renamed from: o8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClingPlayControl.java */
    public class C0012a extends c {
        public final /* synthetic */ p8.a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0012a(l lVar, p8.a aVar) {
            super(lVar);
            this.d = aVar;
        }

        public void d(d dVar, UpnpResponse upnpResponse, String str) {
            if (t8.c.a(this.d)) {
                this.d.b(new q8.d(dVar, upnpResponse, str));
            }
        }

        public void h(d dVar) {
            super.h(dVar);
            if (t8.c.a(this.d)) {
                this.d.a(new q8.d(dVar));
            }
        }
    }

    public void a(int i) {
        if (this.a != i) {
            this.a = i;
        }
    }

    public void b(p8.a aVar) {
        l lVarA = t8.a.a(s8.a.c);
        if (t8.c.b(lVarA)) {
            return;
        }
        hl.b bVarB = t8.a.b();
        if (t8.c.b(bVarB)) {
            return;
        }
        bVarB.d(new C0012a(lVarA, aVar));
    }
}
