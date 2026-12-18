package i9;

import com.mgs.carparking.model.HOMECONTENTSEARCHLISTVIEWMODEL;
import me.goldze.mvvmhabit.http.BaseResponse;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class j0 implements lg.o {
    public final /* synthetic */ HOMECONTENTSEARCHLISTVIEWMODEL a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ j0(HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel, boolean z, String str) {
        this.a = homecontentsearchlistviewmodel;
        this.b = z;
        this.c = str;
    }

    public final Object apply(Object obj) {
        return HOMECONTENTSEARCHLISTVIEWMODEL.p(this.a, this.b, this.c, (BaseResponse) obj);
    }
}
