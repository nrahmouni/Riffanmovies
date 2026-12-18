package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class D3 extends Lambda implements vh.a {
    public static final D3 a = new D3();

    public D3() {
        super(0);
    }

    public final Object invoke() {
        Object systemService;
        int streamMaxVolume;
        Context contextD = Kb.d();
        AudioManager audioManager = null;
        if (contextD != null) {
            systemService = contextD.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        }
        if (audioManager != null) {
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
        } else {
            streamMaxVolume = 15;
        }
        return Integer.valueOf(streamMaxVolume);
    }
}
