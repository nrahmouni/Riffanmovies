package com.facebook.video.heroplayer.exocustom;

import android.media.Spatializer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class E2 implements Spatializer.OnSpatializerStateChangedListener {
    public final /* synthetic */ E3 A00;
    public final /* synthetic */ AnonymousClass92 A01;

    public E2(E3 e3, AnonymousClass92 anonymousClass92) {
        this.A00 = e3;
        this.A01 = anonymousClass92;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        this.A01.A0L();
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        this.A01.A0L();
    }
}
