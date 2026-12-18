package com.inmobi.media;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d7 extends ContentObserver implements R6 {
    public final String a;
    public final Context b;
    public int c;
    public final /* synthetic */ f7 d;

    public static final void a(d7 d7Var, f7 f7Var, boolean z) {
        wh.p.g(d7Var, "this$0");
        wh.p.g(f7Var, "this$1");
        Context context = d7Var.b;
        if (context != null) {
            Object systemService = context.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume != d7Var.c) {
                        d7Var.c = streamVolume;
                        f5 f5Var = f7Var.b;
                        if (f5Var != null) {
                            ((g5) f5Var).a("MraidMediaProcessor", "volume change detected - " + z);
                        }
                        String str = d7Var.a;
                        f5 f5Var2 = f7Var.b;
                        if (f5Var2 != null) {
                            ((g5) f5Var2).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
                        }
                        Ya ya = f7Var.a;
                        if (ya != null) {
                            ya.a(str, "fireDeviceVolumeChangeEvent(" + streamVolume + ");");
                        }
                    }
                } catch (Exception e) {
                    f5 f5Var3 = f7Var.b;
                    if (f5Var3 != null) {
                        ((g5) f5Var3).a("MraidMediaProcessor", "Unexpected error in volume listener", e);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(f7 f7Var, String str, Context context, Handler handler) {
        super(handler);
        wh.p.g(str, "mJsCallbackNamespace");
        this.d = f7Var;
        this.a = str;
        this.b = context;
        this.c = -1;
    }

    public final void b() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        contextD.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).execute(new z6.r4(this, this.d, z));
    }

    public final void a() {
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        contextD.getContentResolver().unregisterContentObserver(this);
    }
}
