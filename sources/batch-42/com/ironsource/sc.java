package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class sc extends Handler {
    private final ConcurrentHashMap<String, to> a;

    public sc(Looper looper) {
        super(looper);
        this.a = new ConcurrentHashMap<>();
    }

    private boolean a(int i) {
        return i == 1016 || i == 1015;
    }

    public void a(String str, to toVar) {
        if (str == null || toVar == null) {
            return;
        }
        this.a.put(str, toVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            rh rhVar = (rh) message.obj;
            String path = rhVar.getPath();
            to toVar = this.a.get(path);
            if (toVar == null) {
                return;
            }
            if (a(message.what)) {
                toVar.a(rhVar);
            } else {
                int i = message.what;
                toVar.a(rhVar, new jh(i, rv.a(i)));
            }
            this.a.remove(path);
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
