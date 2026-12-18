package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class T0 {
    public final String a;
    public String b;
    public Boolean c;

    public final String a() {
        return this.b;
    }

    public final void a(String str) {
        this.b = str;
    }

    public final String b() {
        return this.a;
    }

    public final Boolean c() {
        return this.c;
    }

    public T0() {
        String simpleName = T0.class.getSimpleName();
        this.a = simpleName;
        wh.p.d(simpleName);
    }

    @VisibleForTesting(otherwise = MBridgeBaitClickView.ANIMATION_TYPE_DOUBLE_CLICK)
    public final void a(boolean z) {
        wh.p.d(this.a);
        this.c = Boolean.valueOf(z);
    }
}
