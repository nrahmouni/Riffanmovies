package com.ironsource;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class ut implements Runnable {
    private final Handler a;
    private final ab b;

    public ut(ab abVar, Handler handler) {
        this.b = abVar;
        this.a = handler;
    }

    public Message a() {
        return new Message();
    }

    public vc a(ab abVar, String str, long j) {
        return new vc(abVar, str, j);
    }

    public String a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int iB;
        rh rhVar = new rh(this.b.b().getParent(), this.b.b().getName());
        Message messageA = a();
        messageA.obj = rhVar;
        String strA = a(rhVar.getParent());
        if (strA == null) {
            iB = 1020;
        } else {
            bb bbVarCall = a(new ab(rhVar, this.b.e(), this.b.a(), this.b.c(), this.b.f(), this.b.d()), strA, 3L).call();
            iB = bbVarCall.b() == 200 ? 1016 : bbVarCall.b();
        }
        messageA.what = iB;
        this.a.sendMessage(messageA);
    }
}
