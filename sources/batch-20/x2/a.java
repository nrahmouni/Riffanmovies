package x2;

import android.content.Context;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialWithCodeListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: MintegralFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface a {
    void a(NewInterstitialWithCodeListener newInterstitialWithCodeListener);

    void b(int i);

    void c(Context context, String str, String str2);

    void d(String str);

    void e();

    void setExtraInfo(JSONObject jSONObject);
}
