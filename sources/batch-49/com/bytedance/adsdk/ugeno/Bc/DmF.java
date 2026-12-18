package com.bytedance.adsdk.ugeno.Bc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF extends Handler {
    private final WeakReference<IlO> IlO;

    public interface IlO {
        void IlO(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        IlO ilO = this.IlO.get();
        if (ilO == null || message == null) {
            return;
        }
        ilO.IlO(message);
    }

    public DmF(Looper looper, IlO ilO) {
        super(looper);
        this.IlO = new WeakReference<>(ilO);
    }
}
