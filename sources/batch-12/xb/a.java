package xb;

import android.os.Bundle;

/* JADX INFO: compiled from: RequestExtras.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public static String b = "query_info_type";
    public static String c = "requester_type_5";
    public static String d = "UnityScar";
    public String a;

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString(b, c);
        return bundle;
    }

    public String b() {
        return this.a;
    }

    public a(String str) {
        this.a = d + str;
    }
}
