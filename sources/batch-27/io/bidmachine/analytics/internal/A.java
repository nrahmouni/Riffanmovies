package io.bidmachine.analytics.internal;

import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class A extends e {
    public static final a j = new a(null);
    private final String h = "isimp";
    private b i;

    public static final class b implements ImpressionDataListener {
        private final f a;

        public void onImpressionSuccess(ImpressionData impressionData) {
            if (impressionData == null) {
                return;
            }
            try {
                Result.a aVar = Result.Companion;
                JSONObject allData = impressionData.getAllData();
                if (allData == null || allData.length() <= 0) {
                    this.a.a(new q0("isimp", q0.a.c, null, 4, null));
                    return;
                }
                try {
                    this.a.a(s0.a(allData));
                } catch (Throwable th) {
                    this.a.a(new q0("isimp", q0.a.d, s0.a(th)));
                }
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th2) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th2));
            }
        }

        public b(f fVar) {
            this.a = fVar;
        }
    }

    public String a() {
        return this.h;
    }

    public e.b b(Map<String, ? extends Object> map) {
        String string;
        Float fA = a0.a(map.get("revenue"));
        if (fA != null) {
            float fFloatValue = fA.floatValue();
            Object obj = map.get("adNetwork");
            if (obj != null && (string = obj.toString()) != null) {
                return new e.b(0, fFloatValue, string, 1, null);
            }
        }
        return null;
    }

    public void d(Context context) {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(g.a aVar) {
        super.a(aVar);
        this.i = new b(this);
    }

    public e.a c(Map<String, ? extends Object> map) {
        String string;
        String upperCase;
        Object obj = map.get("adFormat");
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return null;
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == -1466654086) {
            if (upperCase.equals("NATIVEAD")) {
                return e.a.e;
            }
            return null;
        }
        if (iHashCode == -1372958932) {
            if (upperCase.equals("INTERSTITIAL")) {
                return e.a.c;
            }
            return null;
        }
        if (iHashCode == 1666382058) {
            if (upperCase.equals("REWARDED_VIDEO")) {
                return e.a.d;
            }
            return null;
        }
        if (iHashCode == 1951953708 && upperCase.equals("BANNER")) {
            return e.a.b;
        }
        return null;
    }

    public void e(Context context) {
        b bVar = this.i;
        if (bVar != null) {
            IronSource.removeImpressionDataListener(bVar);
        }
    }

    public void f(Context context) {
        super.f(context);
        b bVar = this.i;
        if (bVar != null) {
            IronSource.addImpressionDataListener(bVar);
        }
    }
}
