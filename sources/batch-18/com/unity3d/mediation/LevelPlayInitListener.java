package com.unity3d.mediation;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface LevelPlayInitListener {
    void onInitFailed(LevelPlayInitError levelPlayInitError);

    void onInitSuccess(LevelPlayConfiguration levelPlayConfiguration);
}
