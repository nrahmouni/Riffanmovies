package c7;

import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IronSourceNativeAdAdapter f99a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ NativeAdSmashListener c;
    public final /* synthetic */ String d;

    public /* synthetic */ a(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        this.f99a = ironSourceNativeAdAdapter;
        this.b = jSONObject;
        this.c = nativeAdSmashListener;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceNativeAdAdapter.a(this.f99a, this.b, this.c, this.d);
    }
}
