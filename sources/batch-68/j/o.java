package j;

import com.yk.e.object.MainParams;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: BaseMainAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class o implements aj.l.c {
    public final /* synthetic */ f a;

    public o(f fVar) {
        this.a = fVar;
    }

    public final void a(boolean z) {
        Constant.clickUrlHashMap.put(this.a.i.clickUrl, Boolean.valueOf(z));
        f.u(this.a, "checkClickUrl 是否使用备用地址：" + z);
        f fVar = this.a;
        MainParams mainParams = fVar.i;
        mainParams.realClickUlr = z ? mainParams.webUrl : mainParams.clickUrl;
        mainParams.isUserWebUrl = z;
        fVar.F();
    }
}
