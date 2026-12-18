package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.NativeAd;
import com.facebook.ads.redexgen.X.5G;
import com.facebook.ads.redexgen.X.Qc;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0207fm implements InterfaceC0101bi {
    public static String[] A03 = {"nDiRY7f5TVWQOdU6I2mqi9PFa0bJ0VdN", "dUUtDl8unUO3GnPy3lwgtNvfo3F9XuVE", "auWwlwtRUPVHuGctx8NQwZ9fHxwXm1Rl", "TBzFY5XPxTfovmrmdBuO6vWMd6W8Cva2", "LKANgRtOSZEoLNHfrBEFH87LShAEPYie", "UCBlHB7WfBTqWuynAgT0g", "VPae1XPQy5IfYkfssFJoJg5Ye50RabOh", "Wz70ndlImsTWQI2daID25L24SXF8SnWJ"};
    public final /* synthetic */ NativeAd A00;
    public final /* synthetic */ C0202fh A01;
    public final /* synthetic */ Qc A02;

    public C0207fm(C0202fh c0202fh, Qc qc, NativeAd nativeAd) {
        this.A01 = c0202fh;
        this.A02 = qc;
        this.A00 = nativeAd;
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AAe() {
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AD8(5G r5) {
        new Handler(Looper.getMainLooper()).postDelayed(new C0208fn(this, r5), 1L);
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void ADO() {
        if (this.A01.A0A != null) {
            5G r3 = this.A01.A0A;
            String[] strArr = A03;
            if (strArr[4].charAt(31) == strArr[0].charAt(31)) {
                throw new RuntimeException();
            }
            A03[1] = "TOeEN4NbTJF6yCcoA7wHZFJASn52oXHD";
            r3.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AFS(View view, MotionEvent motionEvent) {
        this.A02.A1A().A06(this.A01.A07, motionEvent, view, view);
        if (motionEvent.getAction() == 1 && !this.A01.A0J(this.A00) && this.A02.A13() != null) {
            this.A02.A13().onClick(view);
        }
    }
}
