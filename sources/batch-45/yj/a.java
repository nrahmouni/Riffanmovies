package yj;

import ak.k;
import ak.r;
import android.content.Context;

/* JADX INFO: compiled from: AccountManagerProviderImp.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements zj.a {
    public Context a;
    public boolean b = false;

    public a(Context context) {
        this.a = context;
    }

    @Override // zj.a
    public boolean a() {
        return k.h(r.a()).a("key_vip_online_audit", false);
    }
}
