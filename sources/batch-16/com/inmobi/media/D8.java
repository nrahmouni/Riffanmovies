package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class D8 extends Handler {
    public final WeakReference a;

    public D8(E8 e8) {
        wh.p.g(e8, "controller");
        this.a = new WeakReference(e8);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        L8 l8;
        wh.p.g(message, "msg");
        if (message.what != 2) {
            super.handleMessage(message);
            return;
        }
        E8 e8 = (E8) this.a.get();
        if (e8 != null) {
            L8 l9 = e8.d;
            if (l9 != null) {
                int currentPosition = l9.getCurrentPosition();
                int duration = l9.getDuration();
                if (duration != 0) {
                    e8.h.setProgress((currentPosition * 100) / duration);
                }
            }
            if (e8.e && (l8 = e8.d) != null && l8.isPlaying()) {
                Message messageObtainMessage = obtainMessage(2);
                wh.p.f(messageObtainMessage, "obtainMessage(...)");
                sendMessageDelayed(messageObtainMessage, 200L);
            }
        }
    }
}
