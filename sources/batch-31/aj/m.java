package aj;

import android.content.Context;
import android.text.TextUtils;
import com.yk.e.util.AdLog;
import com.yk.e.util.LocalSaveUtil;

/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m implements b.InterfaceC0001b {
    public final /* synthetic */ Context a;
    public final /* synthetic */ b.InterfaceC0001b b;

    public m(Context context, j.b bVar) {
        this.a = context;
        this.b = bVar;
    }

    @Override // aj.b.InterfaceC0001b
    public final void a(String str) {
        AdLog.i("gpAdid " + str);
        if (TextUtils.isEmpty(str)) {
            str = y.f();
        }
        LocalSaveUtil.put(this.a, "DeviceGPADID", str);
        b.InterfaceC0001b interfaceC0001b = this.b;
        if (interfaceC0001b != null) {
            interfaceC0001b.a(str);
        }
    }
}
