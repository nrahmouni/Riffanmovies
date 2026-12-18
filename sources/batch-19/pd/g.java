package pd;

import android.net.Uri;
import io.bidmachine.iab.mraid.MraidLog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g {
    public String a(String str) {
        try {
            return new Uri.Builder().scheme("calendar").authority("mraid").appendQueryParameter("eventJson", str).build().toString();
        } catch (Exception e) {
            MraidLog.e("MraidNativeFeatureUrlFactory", e);
            return null;
        }
    }

    public String b(String str) {
        try {
            return new Uri.Builder().scheme("storePicture").authority("mraid").appendQueryParameter("url", str).build().toString();
        } catch (Exception e) {
            MraidLog.e("MraidNativeFeatureUrlFactory", e);
            return null;
        }
    }
}
