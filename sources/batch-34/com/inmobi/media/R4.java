package com.inmobi.media;

import android.view.OrientationEventListener;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.HashSet;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class R4 extends OrientationEventListener {
    public static final /* synthetic */ di.k[] d = {wh.s.f(new MutablePropertyReference1Impl(R4.class, "currentOrientation", "getCurrentOrientation()Lcom/inmobi/ads/rendering/orientation/Orientation;", 0))};
    public final InMobiAdActivity a;
    public final HashSet b;
    public final Q4 c;

    public final void a(K9 k9) {
        wh.p.g(k9, "orientationProperties");
        try {
            if (k9.a) {
                this.a.setRequestedOrientation(13);
            } else {
                String str = k9.b;
                if (wh.p.b(str, com.ironsource.a9.h.C)) {
                    this.a.setRequestedOrientation(6);
                } else if (wh.p.b(str, com.ironsource.a9.h.D)) {
                    this.a.setRequestedOrientation(7);
                } else {
                    this.a.setRequestedOrientation(13);
                }
            }
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R4(InMobiAdActivity inMobiAdActivity) {
        super(inMobiAdActivity);
        wh.p.g(inMobiAdActivity, "activity");
        this.a = inMobiAdActivity;
        this.b = new HashSet();
        zh.a aVar = zh.a.a;
        this.c = new Q4(J9.a(N3.g()), this);
    }

    public final void b() {
        int i = this.a.getResources().getConfiguration().orientation;
        byte bG = N3.g();
        int i2 = 2;
        if (bG == 1 || bG == 2 || (bG != 3 && bG != 4)) {
            i2 = 1;
        }
        if (i == i2) {
            this.c.setValue(this, d[0], J9.a(N3.g()));
        }
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        b();
    }

    public final void a() {
        if (this.b.isEmpty()) {
            disable();
        } else {
            enable();
        }
    }
}
