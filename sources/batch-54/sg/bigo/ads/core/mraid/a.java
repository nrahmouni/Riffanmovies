package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class a extends ContentObserver {
    private float a;
    private final Context b;
    private final InterfaceC0037a c;

    /* JADX INFO: renamed from: sg.bigo.ads.core.mraid.a$a, reason: collision with other inner class name */
    public interface InterfaceC0037a {
        void a(float f);
    }

    public a(Handler handler, Context context, InterfaceC0037a interfaceC0037a) {
        super(handler);
        this.a = -1.0f;
        this.b = context.getApplicationContext();
        this.c = interfaceC0037a;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        AudioManager audioManager = (AudioManager) this.b.getSystemService("audio");
        float streamVolume = audioManager != null ? 100.0f * (audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)) : 100.0f;
        if (streamVolume != this.a) {
            this.a = streamVolume;
            sg.bigo.ads.common.t.a.a(0, 3, "AudioVolumeContentObserver", String.format("Volume change, current value: %s", Float.valueOf(streamVolume)));
            InterfaceC0037a interfaceC0037a = this.c;
            if (interfaceC0037a != null) {
                interfaceC0037a.a(this.a);
            }
        }
    }
}
