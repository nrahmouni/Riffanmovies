package com.facebook.ads.redexgen.exocustom;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.2s;
import com.facebook.ads.redexgen.X.4j;
import com.facebook.ads.redexgen.X.5g;
import com.facebook.ads.redexgen.X.5j;
import com.facebook.ads.redexgen.X.7J;
import com.facebook.ads.redexgen.X.8D;
import com.facebook.ads.redexgen.X.9V;
import com.facebook.ads.redexgen.X.B3;
import com.facebook.ads.redexgen.X.Dq;
import com.facebook.ads.redexgen.X.Fo;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class nI implements Fo, 8D, Dq, B3, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01 = {"mdkndyL3N", "34XFwDl9WvKoMHQUixXhMeiNQCyC6vNP", "5uafIaN5", "lxzaK8fg5Pf0nzPouXyzPKk1aT8cB3T1", "DTIJ", "0UAV", "B5vkeIjqEzHsmqRbylQSobdgrKqNmXUo", "pkzfV8UoB1KOSL3E8gfET47OMeTC19My"};
    public final /* synthetic */ 9V A00;

    public final /* synthetic */ void ACT(or orVar, 5j r2) {
    }

    public final /* synthetic */ void ACU(long j) {
    }

    public final /* synthetic */ void ACV(Exception exc) {
    }

    public final /* synthetic */ void ACr(int i, long j) {
    }

    public final /* synthetic */ void AFF(boolean z) {
    }

    public final /* synthetic */ void AFl(or orVar, 5j r2) {
    }

    public nI(9V r1) {
        this.A00 = r1;
    }

    public /* synthetic */ nI(9V r1, 7J r2) {
        this(r1);
    }

    public final void ACP(String str, long j, long j2) {
        Iterator it = 9V.A0C(this.A00).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[1].charAt(3) != 'F') {
                throw new RuntimeException();
            }
            A01[3] = "1hpUDXdDopjYnxDN8fIPsNGSxN8OzRvU";
            if (zHasNext) {
                ((8D) it.next()).ACP(str, j, j2);
            } else {
                return;
            }
        }
    }

    public final void ACQ(5g r3) {
        Iterator it = 9V.A0C(this.A00).iterator();
        while (it.hasNext()) {
            ((8D) it.next()).ACQ(r3);
        }
        9V.A03(this.A00, null);
        9V.A05(this.A00, null);
        9V.A00(this.A00, 0);
    }

    public final void ACR(5g r3) {
        9V.A05(this.A00, r3);
        Iterator it = 9V.A0C(this.A00).iterator();
        while (it.hasNext()) {
            ((8D) it.next()).ACR(r3);
        }
    }

    public final void ACS(or orVar) {
        9V.A03(this.A00, orVar);
        Iterator it = 9V.A0C(this.A00).iterator();
        while (it.hasNext()) {
            ((8D) it.next()).ACS(orVar);
        }
    }

    public final void ACY(int i, long j, long j2) {
        Iterator it = 9V.A0C(this.A00).iterator();
        while (it.hasNext()) {
            ((8D) it.next()).ACY(i, j, j2);
        }
    }

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Required until we deprecate and move ComponentListener to ExoPlayerImpl.")
    public final void ACv(o0 o0Var) {
        Iterator it = 9V.A09(this.A00).iterator();
        while (it.hasNext()) {
            ((2s) it.next()).ACv(o0Var);
        }
    }

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Required until we deprecate and move ComponentListener to ExoPlayerImpl.")
    public final void ACw(List<o2> list) {
        Iterator it = 9V.A09(this.A00).iterator();
        while (it.hasNext()) {
            ((2s) it.next()).ACw(list);
        }
    }

    public final void AD7(int i, long j) {
        Iterator it = 9V.A0A(this.A00).iterator();
        while (it.hasNext()) {
            ((Fo) it.next()).AD7(i, j);
        }
    }

    public final void AEE(Metadata metadata, long j) {
        Iterator it = 9V.A08(this.A00).iterator();
        while (it.hasNext()) {
            ((B3) it.next()).AEE(metadata, j);
        }
    }

    public final void AEx(Object obj, long j) {
        if (9V.A01(this.A00) == obj) {
            Iterator it = 9V.A0B(this.A00).iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        Iterator it2 = 9V.A0A(this.A00).iterator();
        while (it2.hasNext()) {
            ((Fo) it2.next()).AEx(obj, j);
        }
    }

    public final void AFd(String str, long j, long j2) {
        Iterator it = 9V.A0A(this.A00).iterator();
        while (it.hasNext()) {
            ((Fo) it.next()).AFd(str, j, j2);
        }
    }

    public final void AFe(5g r3) {
        Iterator it = 9V.A0A(this.A00).iterator();
        while (it.hasNext()) {
            ((Fo) it.next()).AFe(r3);
        }
        9V.A02(this.A00, null);
        9V.A04(this.A00, null);
    }

    public final void AFf(5g r6) {
        9V.A04(this.A00, r6);
        Iterator it = 9V.A0A(this.A00).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[0].length() != 9) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "MKCckBbCZrSSu6G06Z7NkbaNocq2WvpN";
            strArr[6] = "V8qjKHPFdvtphjyj0wrcUTYdTARdRgua";
            if (zHasNext) {
                ((Fo) it.next()).AFf(r6);
            } else {
                return;
            }
        }
    }

    public final void AFk(or orVar) {
        9V.A02(this.A00, orVar);
        Iterator it = 9V.A0A(this.A00).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[1].charAt(3) != 'F') {
                throw new RuntimeException();
            }
            A01[3] = "2z1T7IcDfmpzuxqypnwVKmOXmU8bKGPo";
            if (zHasNext) {
                ((Fo) it.next()).AFk(orVar);
            } else {
                return;
            }
        }
    }

    public final void AFr(o4 o4Var) {
        Iterator it = 9V.A0B(this.A00).iterator();
        while (it.hasNext()) {
            ((4j) it.next()).AFq(o4Var.A03, o4Var.A01, o4Var.A02, o4Var.A00);
        }
        for (Fo fo : 9V.A0A(this.A00)) {
            String[] strArr = A01;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[1] = "q7eFcMKXm9CoB0iVpo1HKrbod3G9GfaY";
            fo.AFr(o4Var);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        9V.A0G(this.A00, new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        9V.A0G(this.A00, null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        9V.A0G(this.A00, surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        9V.A0G(this.A00, null, false);
    }
}
