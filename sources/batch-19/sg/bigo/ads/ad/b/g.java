package sg.bigo.ads.ad.b;

import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g<T extends Ad> {

    @NonNull
    public T a;

    @NonNull
    public Context b;

    @NonNull
    public sg.bigo.ads.core.a.a c;
    public p d;

    @NonNull
    public sg.bigo.ads.api.b.d.a<T> e;
    public final sg.bigo.ads.core.g.c f;
    public sg.bigo.ads.core.player.b.a g;
    public sg.bigo.ads.core.player.b.d h;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.b.g$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int a;

        public AnonymousClass1(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.a;
            if (i != 0) {
                g gVar = g.this;
                gVar.e.a(gVar.a, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, i, "Invalid VPAID media files.");
                return;
            }
            g.this.g = new sg.bigo.ads.core.player.b.a() { // from class: sg.bigo.ads.ad.b.g.1.1
                public final void a() {
                }

                public final void a(int i2) {
                    g gVar2 = g.this;
                    if (gVar2.d == null) {
                        gVar2.e.a(gVar2.a, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, 10075, "VPAID video config is empty.");
                    } else {
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.g.1.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                sg.bigo.ads.api.c.b bVarB = sg.bigo.ads.api.c.b.b(g.this.c.x());
                                bVarB.c = false;
                                g gVar3 = g.this;
                                p pVar = gVar3.d;
                                int i3 = pVar.x;
                                int i4 = pVar.w;
                                g gVar4 = g.this;
                                gVar3.h = new sg.bigo.ads.core.player.b.d(gVar4.b, i3, i4, bVarB, gVar4.c);
                                g gVar5 = g.this;
                                gVar5.h.setOnEventListener(gVar5.f);
                            }
                        });
                    }
                }

                public final void a(String str, sg.bigo.ads.common.h.a aVar) {
                }

                public final void b(int i2) {
                    g gVar2 = g.this;
                    gVar2.e.a(gVar2.a, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, i2, "Failed to download VPAID.");
                }
            };
            sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
            g gVar2 = g.this;
            bVarA.a(gVar2.b, gVar2.c, gVar2.g);
        }
    }

    public g(@NonNull Context context, sg.bigo.ads.core.g.c cVar, @NonNull sg.bigo.ads.core.a.a aVar, p pVar, @NonNull sg.bigo.ads.api.b.d.a<T> aVar2, @NonNull T t) {
        this.b = context;
        this.f = cVar;
        this.c = aVar;
        this.d = pVar;
        this.e = aVar2;
        this.a = t;
    }

    public final boolean a() {
        return this.c.at() == 1;
    }
}
