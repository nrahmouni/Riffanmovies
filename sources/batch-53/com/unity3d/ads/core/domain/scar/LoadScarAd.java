package com.unity3d.ads.core.domain.scar;

import com.unity3d.ads.core.data.manager.ScarManager;
import ih.s;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: LoadScarAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class LoadScarAd {
    private final ScarManager scarManager;

    public LoadScarAd(ScarManager scarManager) {
        p.g(scarManager, "scarManager");
        this.scarManager = scarManager;
    }

    public final Object invoke(String str, String str2, String str3, String str4, String str5, int i, c<? super s> cVar) {
        if (p.b(str, "banner")) {
            return s.a;
        }
        Object objLoadAd = this.scarManager.loadAd(str, str2, str4, str3, str5, i, cVar);
        return objLoadAd == a.f() ? objLoadAd : s.a;
    }
}
