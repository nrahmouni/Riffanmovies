package aj;

import android.content.Context;
import android.text.TextUtils;
import com.yk.e.inf.IComCallback;
import com.yk.e.net.NetRequest;
import com.yk.e.util.Constant;

/* JADX INFO: compiled from: SDKUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 implements NetRequest.NetCallBack {
    public final /* synthetic */ Context a;
    public final /* synthetic */ IComCallback b;

    public g0(Context context, l.b bVar) {
        this.a = context;
        this.b = bVar;
    }

    public final void execute(String str) {
        if (!TextUtils.isEmpty(str) && !"HostException".equals(str)) {
            e0.d(this.a).f(this.a, Constant.commonApi);
            IComCallback iComCallback = this.b;
            if (iComCallback != null) {
                iComCallback.onSuccess();
                return;
            }
            return;
        }
        IComCallback iComCallback2 = this.b;
        if (iComCallback2 != null) {
            iComCallback2.onFailed(-1, "send collectLog failed, net error");
        }
    }
}
