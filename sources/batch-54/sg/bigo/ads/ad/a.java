package sg.bigo.ads.ad;

import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {

    /* JADX INFO: renamed from: sg.bigo.ads.ad.a$a, reason: collision with other inner class name */
    public static class C0022a implements AdBid {
        private final g a;
        private final sg.bigo.ads.api.core.c b;
        private final sg.bigo.ads.core.e.a.a c;
        private boolean d = false;
        private boolean e = false;

        public C0022a(g gVar, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.e.a.a aVar) {
            this.a = gVar;
            this.b = cVar;
            this.c = aVar;
        }

        public final double getPrice() {
            return this.b.ai();
        }

        public final void notifyLoss(Double d, String str, int i) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (d != null) {
                this.c.b("first_price", String.valueOf(d));
            }
            if (str != null) {
                this.c.b("first_bidder", str);
            }
            this.c.b("loss_reason", String.valueOf(i));
            sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.e.a.a.4(this.c, this.a.e));
            sg.bigo.ads.api.core.c cVar = this.b;
            sg.bigo.ads.core.d.b.a(cVar, cVar.aj(), d, str, i);
        }

        public final void notifyWin(Double d, String str) {
            if (this.d) {
                return;
            }
            this.d = true;
            if (d != null) {
                this.c.b("sec_price", String.valueOf(d));
            }
            if (str != null) {
                this.c.b("sec_bidder", str);
            }
            sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.e.a.a.3(this.c, this.a.e));
            sg.bigo.ads.api.core.c cVar = this.b;
            sg.bigo.ads.core.d.b.a(cVar, cVar.aj(), d, str);
            g gVar = this.a;
            sg.bigo.ads.core.b.b.a().a("win", sg.bigo.ads.core.b.a.a("win", gVar.b, gVar.c, gVar.a, Integer.valueOf(this.b.aj()), d == null ? null : String.valueOf(d), str, null));
        }
    }
}
