package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class cb extends Handler {
    private static final String b = "DownloadHandler";
    public to a;

    public cb(Looper looper) {
        super(looper);
    }

    public void a() {
        this.a = null;
    }

    public void a(to toVar) {
        if (toVar == null) {
            throw new IllegalArgumentException();
        }
        this.a = toVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        to toVar = this.a;
        if (toVar == null) {
            Logger.i(b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i = message.what;
            if (i == 1016) {
                toVar.a((rh) message.obj);
            } else {
                this.a.a((rh) message.obj, new jh(i, rv.a(i)));
            }
        } catch (Throwable th) {
            n9.d().a(th);
            Logger.i(b, "handleMessage | Got exception: " + th.getMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
