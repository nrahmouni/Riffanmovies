package com.unity3d.ads.adplayer;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements OnApplyWindowInsetsListener {
    public final /* synthetic */ AndroidWebViewContainer a;

    public /* synthetic */ b(AndroidWebViewContainer androidWebViewContainer) {
        this.a = androidWebViewContainer;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return AndroidWebViewContainer.b(this.a, view, windowInsetsCompat);
    }
}
