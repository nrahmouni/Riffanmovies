package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.GI;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.Ke;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0311jy implements GX {
    public static String[] A03 = {"MPtFkEiIPrQJk6C68eapJqoHhp6zbLCW", "P1eCuU1JvuL46IL3Xh4EOSVLMCcJCOjT", "W4WpROs4sm5j6Tf0ztR0Y16lEj4WGQ", "4wLB1kD6U2fJ8LvWKaQYimBngFnzynrL", "j1g6H1G7HHWswscQmxGermXRDRDROF5f", "vYNShvJ8K3s57yIlGqGLfJHMZKUSU02I", "LyEFdcIU17ooQUQ0BZMXWJLXZvdofmIX", "P7XGal"};
    public static final Gb A04 = new Gb() { // from class: com.facebook.ads.redexgen.X.jz
        public final GX[] A5F() {
            return C0311jy.A00();
        }

        public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
            return Ga.A01(this, uri, map);
        }
    };
    public boolean A00;
    public final C0310jx A02 = new C0310jx();
    public final 4J A01 = new 4J(16384);

    public static /* synthetic */ GX[] A00() {
        return new GX[]{new C0311jy()};
    }

    public final void AA4(GY gy) {
        this.A02.A5U(gy, new Ke(0, 1));
        gy.A6G();
        gy.AIN(new lI(-9223372036854775807L));
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        int i = lNVar.read(this.A01.A0l(), 0, 16384);
        if (i == -1) {
            return -1;
        }
        this.A01.A0f(0);
        this.A01.A0e(i);
        if (!this.A00) {
            this.A02.AG6(0L, 4);
            this.A00 = true;
        }
        this.A02.A52(this.A01);
        return 0;
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        this.A00 = false;
        this.A02.AIL();
    }

    public final boolean AJL(lN lNVar) throws IOException {
        4J r4 = new 4J(10);
        int length = 0;
        while (true) {
            byte[] bArrA0l = r4.A0l();
            if (A03[3].charAt(10) != 'f') {
                throw new RuntimeException();
            }
            A03[3] = "dKI30oOFAvfBQiacazr45UFgS6k9aj5a";
            lNVar.AG9(bArrA0l, 0, 10);
            r4.A0f(0);
            if (r4.A0K() != 4801587) {
                lNVar.AI1();
                lNVar.A3z(length);
                int i = length;
                int syncBytes = 0;
                while (true) {
                    lNVar.AG9(r4.A0l(), 0, 7);
                    r4.A0f(0);
                    int headerPosition = r4.A0M();
                    if (headerPosition != 44096 && headerPosition != 44097) {
                        syncBytes = 0;
                        lNVar.AI1();
                        i++;
                        if (i - length >= 8192) {
                            return false;
                        }
                        lNVar.A3z(i);
                    } else {
                        syncBytes++;
                        if (syncBytes >= 4) {
                            return true;
                        }
                        int headerPosition2 = GI.A02(r4.A0l(), headerPosition);
                        if (headerPosition2 == -1) {
                            return false;
                        }
                        lNVar.A3z(headerPosition2 - 7);
                    }
                }
            } else {
                r4.A0g(3);
                int iA0H = r4.A0H();
                length += iA0H + 10;
                lNVar.A3z(iA0H);
            }
        }
    }
}
