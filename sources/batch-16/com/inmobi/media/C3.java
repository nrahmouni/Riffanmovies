package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class C3 extends Lambda implements vh.a {
    public static final C3 a = new C3();

    public C3() {
        super(0);
    }

    public final Object invoke() {
        Object systemService;
        int streamVolume;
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
            streamVolume = audioManager.getStreamVolume(3);
        } else {
            streamVolume = 15;
        }
        return Integer.valueOf(streamVolume);
    }
}
