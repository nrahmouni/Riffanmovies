package y1;

import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import java.util.List;
import jh.b0;
import org.json.JSONArray;
import wh.p;

/* JADX INFO: compiled from: RemoteServiceParametersHelper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d {
    public static final d a = new d();
    public static final String b = RemoteServiceWrapper.class.getSimpleName();

    public static final Bundle a(RemoteServiceWrapper.EventType eventType, String str, List<AppEvent> list) {
        if (g2.a.d(d.class)) {
            return null;
        }
        try {
            p.g(eventType, "eventType");
            p.g(str, "applicationId");
            p.g(list, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.toString());
            bundle.putString("app_id", str);
            if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS == eventType) {
                JSONArray jSONArrayB = a.b(list, str);
                if (jSONArrayB.length() == 0) {
                    return null;
                }
                bundle.putString("custom_events", jSONArrayB.toString());
            }
            return bundle;
        } catch (Throwable th) {
            g2.a.b(th, d.class);
            return null;
        }
    }

    public final JSONArray b(List<AppEvent> list, String str) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<AppEvent> listD0 = b0.D0(list);
            t1.a.d(listD0);
            boolean zC = c(str);
            for (AppEvent appEvent : listD0) {
                if (appEvent.isChecksumValid()) {
                    if ((!appEvent.isImplicit()) || (appEvent.isImplicit() && zC)) {
                        jSONArray.put(appEvent.getJsonObject());
                    }
                } else {
                    j0 j0Var = j0.a;
                    j0.e0(b, p.p("Event with invalid checksum: ", appEvent));
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final boolean c(String str) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            q qVarN = FetchedAppSettingsManager.n(str, false);
            if (qVarN == null) {
                return false;
            }
            return qVarN.l();
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
