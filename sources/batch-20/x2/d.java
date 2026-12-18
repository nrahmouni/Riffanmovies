package x2;

import android.content.Context;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ MintegralMediationAdapter a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ InitializationCompleteCallback d;

    public /* synthetic */ d(MintegralMediationAdapter mintegralMediationAdapter, Map map, Context context, InitializationCompleteCallback initializationCompleteCallback) {
        this.a = mintegralMediationAdapter;
        this.b = map;
        this.c = context;
        this.d = initializationCompleteCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MintegralMediationAdapter.a(this.a, this.b, this.c, this.d);
    }
}
