package aj;

import android.util.Log;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: AdmobSdkUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class s implements OnInitializationCompleteListener {
    public final /* synthetic */ long a;
    public final /* synthetic */ IComCallback b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f27c;

    public s(c0 c0Var, long j, IComCallback iComCallback) {
        this.f27c = c0Var;
        this.a = j;
        this.b = iComCallback;
    }

    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        AdLog.i("Admob SDK is initialized");
        if (c0.u(this.f27c) == 0) {
            c0.g(this.f27c, System.currentTimeMillis() - this.a);
            ILil.I丨iL.put("admob", Long.valueOf(c0.u(this.f27c)));
            AdLog.i("admob init time = " + c0.u(this.f27c) + "ms");
        }
        c0.r(this.f27c, this.b);
        Map adapterStatusMap = initializationStatus.getAdapterStatusMap();
        for (String str : adapterStatusMap.keySet()) {
            AdapterStatus adapterStatus = (AdapterStatus) adapterStatusMap.get(str);
            Log.d(Constant.TAG, String.format(Locale.getDefault(), "Adapter name: %s, Description: %s, Latency: %d", str, adapterStatus.getDescription(), Integer.valueOf(adapterStatus.getLatency())));
        }
    }
}
