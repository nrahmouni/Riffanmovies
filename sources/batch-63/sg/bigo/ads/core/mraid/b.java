package sg.bigo.ads.core.mraid;

import android.graphics.Rect;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class b {
    public final float a;
    public final Rect b;
    public final List<Rect> c;

    public b(float f, Rect rect, List<Rect> list) {
        this.a = f;
        this.b = rect;
        this.c = list;
    }

    public static JSONArray a(List<Rect> list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Rect> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(a(it.next()));
        }
        return jSONArray;
    }

    public static JSONObject a(Rect rect) {
        if (rect == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", rect.left);
            jSONObject.put("y", rect.top);
            jSONObject.put(UnifiedMediationParams.KEY_WIDTH, rect.width());
            jSONObject.put(UnifiedMediationParams.KEY_HEIGHT, rect.height());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
