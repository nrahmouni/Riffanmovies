package com.yk.e;

import android.util.Log;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.yk.e.I丨L, reason: invalid class name */
/* JADX INFO: compiled from: ThirdPartySDK.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IL implements OnInitializationCompleteListener {
    public final /* synthetic */ long IL1Iii;
    public final /* synthetic */ IComCallback ILil;

    public IL(long j, IComCallback iComCallback) {
        this.IL1Iii = j;
        this.ILil = iComCallback;
    }

    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        AdLog.i("Admob SDK is initialized");
        ILil.ILil = true;
        if (ILil.iI丨LLL1 == 0) {
            ILil.iI丨LLL1 = System.currentTimeMillis() - this.IL1Iii;
            ILil.I丨iL.put("admob", Long.valueOf(ILil.iI丨LLL1));
            AdLog.i("admob init time = " + ILil.iI丨LLL1 + "ms");
        }
        IComCallback iComCallback = this.ILil;
        if (iComCallback != null) {
            iComCallback.onSuccess();
        }
        Map adapterStatusMap = initializationStatus.getAdapterStatusMap();
        for (String str : adapterStatusMap.keySet()) {
            AdapterStatus adapterStatus = (AdapterStatus) adapterStatusMap.get(str);
            Log.d(Constant.TAG, String.format(Locale.getDefault(), "Adapter name: %s, Description: %s, Latency: %d", str, adapterStatus.getDescription(), Integer.valueOf(adapterStatus.getLatency())));
        }
    }
}
