package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.5G;
import com.facebook.ads.redexgen.X.7L;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iZ implements InterfaceC0101bi {
    public final /* synthetic */ 7L A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=5; index=5
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AAe() {
        String strA00 = 7L.A02(this.A00).A23().A00();
        if (TextUtils.isEmpty(strA00)) {
            return;
        }
        WN.A0O(new WN(), 7L.A03(this.A00), WQ.A00(strA00), this.A00.A7G());
    }

    public iZ(7L r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AD8(5G r5) {
        new Handler(Looper.getMainLooper()).postDelayed(new C0265ib(this, r5), 1L);
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void ADO() {
    }

    @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0101bi
    public final void AFS(View view, MotionEvent motionEvent) {
    }
}
