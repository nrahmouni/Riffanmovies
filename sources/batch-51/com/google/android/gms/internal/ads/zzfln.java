package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfln implements WebViewCompat.WebMessageListener {
    public final /* synthetic */ zzflo zza;

    public zzfln(zzflo zzfloVar) {
        this.zza = zzfloVar;
    }

    public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        try {
            JSONObject jSONObject = new JSONObject(webMessageCompat.getData());
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (!string.equals("startSession")) {
                if (!string.equals("finishSession")) {
                    zzfla.zza.booleanValue();
                    return;
                } else {
                    zzflo.zzc(this.zza, string2);
                    return;
                }
            }
            zzflo.zze(this.zza, string2);
        } catch (JSONException e) {
            zzfmw.zza("Error parsing JS message in JavaScriptSessionService.", e);
        }
    }
}
