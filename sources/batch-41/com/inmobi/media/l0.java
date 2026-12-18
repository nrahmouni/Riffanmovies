package com.inmobi.media;

import android.graphics.Bitmap;
import com.inmobi.adquality.models.AdQualityControl;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l0 implements X9 {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ T1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ La d;

    public l0(n0 n0Var, T1 t1, boolean z, La la) {
        this.a = n0Var;
        this.b = t1;
        this.c = z;
        this.d = la;
    }

    public final void a(Object obj) {
        String beacon;
        Bitmap bitmap = (Bitmap) obj;
        n0 n0Var = this.a;
        T1 t1 = this.b;
        boolean z = this.c;
        La la = this.d;
        n0Var.getClass();
        wh.p.g(t1, "process");
        n0Var.a("Screen shot result received - isReporting - " + z);
        n0Var.f.remove(t1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (bitmap != null && la != null) {
            la.a.b("window.mraidview.broadcastEvent('ScreenshotSuccess')");
        }
        if (z) {
            String str = n0Var.j;
            wh.p.d(byteArray);
            n0Var.a(str, byteArray, true);
        } else {
            AdQualityControl adQualityControl = n0Var.g;
            if (adQualityControl != null && (beacon = adQualityControl.getBeacon()) != null) {
                n0Var.a("saving to file - beacon - ".concat(beacon));
                wh.p.d(byteArray);
                n0Var.a(beacon, byteArray, false);
            }
        }
        n0Var.l.set(false);
    }

    public final void onError(Exception exc) {
        n0 n0Var = this.a;
        T1 t1 = this.b;
        n0Var.getClass();
        wh.p.g(t1, "process");
        n0Var.a(exc, "error in running process - ".concat(t1.getClass().getSimpleName()));
        n0Var.f.remove(t1);
        n0Var.a(true);
    }
}
