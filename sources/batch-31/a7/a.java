package a7;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ SdkInitializationListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f13d;

    public /* synthetic */ a(Context context, SdkInitializationListener sdkInitializationListener, String str, JSONObject jSONObject) {
        this.a = context;
        this.b = sdkInitializationListener;
        this.f12c = str;
        this.f13d = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InMobiSdk.a(this.a, this.b, this.f12c, this.f13d);
    }
}
