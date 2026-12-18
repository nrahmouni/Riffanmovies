package com.inmobi.media;

import android.os.Message;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l2 implements q2 {
    public final /* synthetic */ m2 a;

    @Override // com.inmobi.media.q2
    public final void a(i2 i2Var) {
        wh.p.g(i2Var, "click");
        m2 m2Var = this.a;
        m2Var.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = i2Var;
        m2Var.sendMessage(messageObtain);
    }

    public l2(m2 m2Var) {
        this.a = m2Var;
    }

    @Override // com.inmobi.media.q2
    public final void a(i2 i2Var, c4 c4Var) {
        wh.p.g(i2Var, "click");
        wh.p.g(c4Var, "errorCode");
        f5 f5Var = this.a.a;
        if (f5Var != null) {
            String strF = u2.f();
            StringBuilder sbA = j6.a(strF, "access$getTAG$p(...)", "Pinging click (");
            sbA.append(i2Var.b);
            sbA.append(") via WebView failed ...");
            ((g5) f5Var).b(strF, sbA.toString());
        }
        u2.c(u2.a, i2Var);
        this.a.b(i2Var);
    }
}
