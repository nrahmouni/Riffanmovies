package z;

import android.content.Context;
import android.media.AudioManager;
import wh.p;

/* JADX INFO: compiled from: AudioRenderController.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements c {
    public final org.fourthline.cling.model.types.d a;
    public final AudioManager b;
    public org.fourthline.cling.model.types.d c;
    public final v.b d;

    public d(Context context) {
        p.g(context, "context");
        this.a = new org.fourthline.cling.model.types.d(0L);
        Object systemService = context.getSystemService("audio");
        p.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.b = audioManager;
        this.c = new org.fourthline.cling.model.types.d((((long) audioManager.getStreamVolume(3)) * 100) / ((long) audioManager.getStreamMaxVolume(3)));
        this.d = v.b.b.a("AudioRenderController");
    }

    @Override // z.c
    public org.fourthline.cling.model.types.d a(String str) {
        p.g(str, "channelName");
        return new org.fourthline.cling.model.types.d((((long) this.b.getStreamVolume(3)) * 100) / ((long) this.b.getStreamMaxVolume(3)));
    }

    @Override // z.c
    public boolean b(String str) {
        p.g(str, "channelName");
        Long lC = a(str).c();
        return lC != null && lC.longValue() == 0;
    }
}
