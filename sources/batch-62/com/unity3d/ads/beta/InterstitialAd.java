package com.unity3d.ads.beta;

import android.app.Activity;
import com.unity3d.ads.core.data.model.AdObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: InterstitialAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class InterstitialAd {
    public static final Companion Companion = new Companion(null);
    private final AdObject adObject;
    private final LoadOptions loadOptions;

    /* JADX INFO: compiled from: InterstitialAd.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void load(LoadOptions loadOptions, LoadListener<InterstitialAd> loadListener) {
            p.g(loadOptions, "options");
            p.g(loadListener, "listener");
        }
    }

    public static final void load(LoadOptions loadOptions, LoadListener<InterstitialAd> loadListener) {
        Companion.load(loadOptions, loadListener);
    }

    public final void show(Activity activity, ShowOptions showOptions, ShowListener<InterstitialAd> showListener) {
        p.g(activity, "activity");
        p.g(showListener, "listener");
    }

    public InterstitialAd(AdObject adObject, LoadOptions loadOptions) {
        p.g(adObject, "adObject");
        p.g(loadOptions, "loadOptions");
        this.adObject = adObject;
        this.loadOptions = loadOptions;
    }
}
