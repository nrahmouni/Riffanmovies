package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface xd {
    void a(Activity activity);

    void a(md mdVar);

    void a(md mdVar, IronSourceError ironSourceError);

    void a(md mdVar, LevelPlayAdInfo levelPlayAdInfo);

    void b(md mdVar);

    void b(md mdVar, IronSourceError ironSourceError);

    void b(md mdVar, LevelPlayAdInfo levelPlayAdInfo);

    void loadAd();
}
