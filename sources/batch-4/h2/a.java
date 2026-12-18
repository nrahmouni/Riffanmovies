package h2;

import androidx.annotation.RestrictTo;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import d2.j;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ErrorReportData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final C0006a d = new C0006a(null);
    public String a;
    public String b;
    public Long c;

    /* JADX INFO: renamed from: h2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ErrorReportData.kt */
    public static final class C0006a {
        public C0006a() {
        }

        public /* synthetic */ C0006a(i iVar) {
            this();
        }
    }

    public a(String str) {
        this.c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l = this.c;
        if (l == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        stringBuffer.append(l.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        p.f(string, "StringBuffer()\n            .append(InstrumentUtility.ERROR_REPORT_PREFIX)\n            .append(timestamp as Long)\n            .append(\".json\")\n            .toString()");
        this.a = string;
    }

    public final void a() {
        j jVar = j.a;
        j.d(this.a);
    }

    public final int b(a aVar) {
        p.g(aVar, f.B);
        Long l = this.c;
        if (l == null) {
            return -1;
        }
        long jLongValue = l.longValue();
        Long l2 = aVar.c;
        if (l2 == null) {
            return 1;
        }
        return p.j(l2.longValue(), jLongValue);
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l = this.c;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            jSONObject.put("error_message", this.b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.b == null || this.c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            j jVar = j.a;
            j.t(this.a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return super.toString();
        }
        String string = jSONObjectC.toString();
        p.f(string, "params.toString()");
        return string;
    }

    public a(File file) {
        p.g(file, "file");
        String name = file.getName();
        p.f(name, "file.name");
        this.a = name;
        JSONObject jSONObjectR = j.r(name, true);
        if (jSONObjectR != null) {
            this.c = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.b = jSONObjectR.optString("error_message", null);
        }
    }
}
