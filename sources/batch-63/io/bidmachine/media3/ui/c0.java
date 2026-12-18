package io.bidmachine.media3.ui;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c0 implements Handler.Callback {
    public final /* synthetic */ PlayerNotificationManager a;

    public /* synthetic */ c0(PlayerNotificationManager playerNotificationManager) {
        this.a = playerNotificationManager;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return PlayerNotificationManager.a(this.a, message);
    }
}
