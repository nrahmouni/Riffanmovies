package com.facebook.internal.instrument;

import android.os.Build;
import androidx.annotation.RestrictTo;
import com.facebook.internal.j0;
import d2.j;
import fi.y;
import java.io.File;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: InstrumentData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class InstrumentData {
    public static final b h = new b(null);
    public String a;
    public Type b;
    public JSONArray c;
    public String d;
    public String e;
    public String f;
    public Long g;

    /* JADX INFO: compiled from: InstrumentData.kt */
    public enum Type {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        /* JADX INFO: compiled from: InstrumentData.kt */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Type.valuesCustom().length];
                iArr[Type.Analysis.ordinal()] = 1;
                iArr[Type.AnrReport.ordinal()] = 2;
                iArr[Type.CrashReport.ordinal()] = 3;
                iArr[Type.CrashShield.ordinal()] = 4;
                iArr[Type.ThreadCheck.ordinal()] = 5;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Type[] valuesCustom() {
            Type[] typeArrValuesCustom = values();
            return (Type[]) Arrays.copyOf(typeArrValuesCustom, typeArrValuesCustom.length);
        }

        public final String getLogPrefix() {
            int i = a.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "analysis_log_";
            }
            if (i == 2) {
                return "anr_log_";
            }
            if (i == 3) {
                return "crash_log_";
            }
            if (i != 4) {
                return i != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i = a.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "Analysis";
            }
            if (i == 2) {
                return "AnrReport";
            }
            if (i == 3) {
                return "CrashReport";
            }
            if (i != 4) {
                return i != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    /* JADX INFO: compiled from: InstrumentData.kt */
    public static final class a {
        public static final a a = new a();

        public static final InstrumentData a(String str, String str2) {
            return new InstrumentData(str, str2, (i) null);
        }

        public static final InstrumentData b(Throwable th, Type type) {
            p.g(type, "t");
            return new InstrumentData(th, type, (i) null);
        }

        public static final InstrumentData c(JSONArray jSONArray) {
            p.g(jSONArray, "features");
            return new InstrumentData(jSONArray, (i) null);
        }

        public static final InstrumentData d(File file) {
            p.g(file, "file");
            return new InstrumentData(file, (i) null);
        }
    }

    /* JADX INFO: compiled from: InstrumentData.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Type getType(String str) {
            if (y.O(str, "crash_log_", false, 2, null)) {
                return Type.CrashReport;
            }
            if (y.O(str, "shield_log_", false, 2, null)) {
                return Type.CrashShield;
            }
            if (y.O(str, "thread_check_log_", false, 2, null)) {
                return Type.ThreadCheck;
            }
            if (y.O(str, "analysis_log_", false, 2, null)) {
                return Type.Analysis;
            }
            return y.O(str, "anr_log_", false, 2, null) ? Type.AnrReport : Type.Unknown;
        }
    }

    /* JADX INFO: compiled from: InstrumentData.kt */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.valuesCustom().length];
            iArr[Type.Analysis.ordinal()] = 1;
            iArr[Type.AnrReport.ordinal()] = 2;
            iArr[Type.CrashReport.ordinal()] = 3;
            iArr[Type.CrashShield.ordinal()] = 4;
            iArr[Type.ThreadCheck.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ InstrumentData(File file, i iVar) {
        this(file);
    }

    public /* synthetic */ InstrumentData(String str, String str2, i iVar) {
        this(str, str2);
    }

    public /* synthetic */ InstrumentData(Throwable th, Type type, i iVar) {
        this(th, type);
    }

    public InstrumentData(JSONArray jSONArray) {
        this.b = Type.Analysis;
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        p.f(string, "StringBuffer()\n            .append(InstrumentUtility.ANALYSIS_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.a = string;
    }

    public /* synthetic */ InstrumentData(JSONArray jSONArray, i iVar) {
        this(jSONArray);
    }

    public final void a() {
        j jVar = j.a;
        j.d(this.a);
    }

    public final int b(InstrumentData instrumentData) {
        p.g(instrumentData, "data");
        Long l = this.g;
        if (l == null) {
            return -1;
        }
        long jLongValue = l.longValue();
        Long l2 = instrumentData.g;
        if (l2 == null) {
            return 1;
        }
        return p.j(l2.longValue(), jLongValue);
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.c;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l = this.g;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.d;
            if (str != null) {
                jSONObject.put("app_version", str);
            }
            Long l = this.g;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            String str2 = this.e;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.f;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            Type type = this.b;
            if (type != null) {
                jSONObject.put("type", type);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final JSONObject e() {
        Type type = this.b;
        int i = type == null ? -1 : c.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return c();
        }
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            return d();
        }
        return null;
    }

    public final boolean f() {
        Type type = this.b;
        int i = type == null ? -1 : c.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if ((i != 3 && i != 4 && i != 5) || this.f == null || this.g == null) {
                    return false;
                }
            } else if (this.f == null || this.e == null || this.g == null) {
                return false;
            }
        } else if (this.c == null || this.g == null) {
            return false;
        }
        return true;
    }

    public final void g() {
        if (!f()) {
            return;
        }
        j jVar = j.a;
        j.t(this.a, toString());
    }

    public String toString() {
        JSONObject jSONObjectE = e();
        if (jSONObjectE == null) {
            String string = new JSONObject().toString();
            p.f(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObjectE.toString();
        p.f(string2, "params.toString()");
        return string2;
    }

    public InstrumentData(Throwable th, Type type) {
        this.b = type;
        this.d = j0.v();
        this.e = j.e(th);
        this.f = j.h(th);
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(type.getLogPrefix());
        stringBuffer.append(String.valueOf(this.g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        p.f(string, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
        this.a = string;
    }

    public InstrumentData(String str, String str2) {
        this.b = Type.AnrReport;
        this.d = j0.v();
        this.e = str;
        this.f = str2;
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        p.f(string, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.a = string;
    }

    public InstrumentData(File file) {
        String name = file.getName();
        p.f(name, "file.name");
        this.a = name;
        this.b = h.getType(name);
        j jVar = j.a;
        JSONObject jSONObjectR = j.r(this.a, true);
        if (jSONObjectR != null) {
            this.g = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.d = jSONObjectR.optString("app_version", null);
            this.e = jSONObjectR.optString("reason", null);
            this.f = jSONObjectR.optString("callstack", null);
            this.c = jSONObjectR.optJSONArray("feature_names");
        }
    }
}
