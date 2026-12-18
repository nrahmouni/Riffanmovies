package com.facebook.ads.redexgen.exocustom;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.redexgen.X.3E;
import com.facebook.ads.redexgen.X.D8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.do, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class Cdo implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ 3E A00;

    public Cdo(3E r1) {
        this.A00 = r1;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        new Handler(Looper.getMainLooper()).post(new D8(this, i));
    }
}
