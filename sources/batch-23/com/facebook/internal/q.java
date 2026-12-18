package com.facebook.internal;

import android.net.Uri;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppSettings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class q {
    public static final a t = new a(null);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final int d;
    public final EnumSet<SmartLoginOption> e;
    public final Map<String, Map<String, b>> f;
    public final boolean g;
    public final j h;
    public final String i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final JSONArray m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final String r;
    public final String s;

    /* JADX INFO: compiled from: FetchedAppSettings.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: FetchedAppSettings.kt */
    public static final class b {
        public static final a e = new a(null);
        public final String a;
        public final String b;
        public final Uri c;
        public final int[] d;

        /* JADX INFO: compiled from: FetchedAppSettings.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }

            public final b a(JSONObject jSONObject) {
                wh.p.g(jSONObject, "dialogConfigJSON");
                String strOptString = jSONObject.optString("name");
                if (j0.X(strOptString)) {
                    return null;
                }
                wh.p.f(strOptString, "dialogNameWithFeature");
                List listK0 = fi.b0.K0(strOptString, new String[]{"|"}, false, 0, 6, null);
                if (listK0.size() != 2) {
                    return null;
                }
                String str = (String) jh.b0.W(listK0);
                String str2 = (String) jh.b0.h0(listK0);
                if (j0.X(str) || j0.X(str2)) {
                    return null;
                }
                String strOptString2 = jSONObject.optString("url");
                return new b(str, str2, j0.X(strOptString2) ? null : Uri.parse(strOptString2), b(jSONObject.optJSONArray("versions")), null);
            }

            public final int[] b(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                int i = 0;
                if (length <= 0) {
                    return iArr;
                }
                while (true) {
                    int i2 = i + 1;
                    int i3 = -1;
                    int iOptInt = jSONArray.optInt(i, -1);
                    if (iOptInt == -1) {
                        String strOptString = jSONArray.optString(i);
                        if (!j0.X(strOptString)) {
                            try {
                                wh.p.f(strOptString, "versionString");
                                i3 = Integer.parseInt(strOptString);
                            } catch (NumberFormatException e) {
                                j0.d0("FacebookSDK", e);
                            }
                            iOptInt = i3;
                        }
                    }
                    iArr[i] = iOptInt;
                    if (i2 >= length) {
                        return iArr;
                    }
                    i = i2;
                }
            }
        }

        public b(String str, String str2, Uri uri, int[] iArr) {
            this.a = str;
            this.b = str2;
            this.c = uri;
            this.d = iArr;
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, wh.i iVar) {
            this(str, str2, uri, iArr);
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(boolean z, String str, boolean z2, int i, EnumSet<SmartLoginOption> enumSet, Map<String, ? extends Map<String, b>> map, boolean z3, j jVar, String str2, String str3, boolean z4, boolean z5, JSONArray jSONArray, String str4, boolean z6, boolean z7, String str5, String str6, String str7) {
        wh.p.g(str, "nuxContent");
        wh.p.g(enumSet, "smartLoginOptions");
        wh.p.g(map, "dialogConfigurations");
        wh.p.g(jVar, "errorClassification");
        wh.p.g(str2, "smartLoginBookmarkIconURL");
        wh.p.g(str3, "smartLoginMenuIconURL");
        wh.p.g(str4, "sdkUpdateMessage");
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = i;
        this.e = enumSet;
        this.f = map;
        this.g = z3;
        this.h = jVar;
        this.i = str2;
        this.j = str3;
        this.k = z4;
        this.l = z5;
        this.m = jSONArray;
        this.n = str4;
        this.o = z6;
        this.p = z7;
        this.q = str5;
        this.r = str6;
        this.s = str7;
    }

    public final boolean a() {
        return this.g;
    }

    public final boolean b() {
        return this.l;
    }

    public final j c() {
        return this.h;
    }

    public final JSONArray d() {
        return this.m;
    }

    public final boolean e() {
        return this.k;
    }

    public final String f() {
        return this.q;
    }

    public final String g() {
        return this.s;
    }

    public final String h() {
        return this.n;
    }

    public final int i() {
        return this.d;
    }

    public final EnumSet<SmartLoginOption> j() {
        return this.e;
    }

    public final String k() {
        return this.r;
    }

    public final boolean l() {
        return this.a;
    }
}
