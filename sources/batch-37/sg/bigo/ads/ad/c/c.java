package sg.bigo.ads.ad.c;

import sg.bigo.ads.api.core.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    public int a;
    public int b;
    public int c;

    public c(g gVar) {
        this.a = 2;
        this.b = 0;
        this.c = 1;
        if (gVar == null) {
            return;
        }
        this.a = gVar.a.ao();
        this.b = gVar.a.ap();
        this.c = gVar.a.aq();
    }
}
