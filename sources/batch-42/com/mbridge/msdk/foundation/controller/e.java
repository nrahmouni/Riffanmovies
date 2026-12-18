package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: compiled from: TCStringManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e implements SharedPreferences.OnSharedPreferenceChangeListener {
    private String a = VersionInfo.MAVEN_GROUP;
    private String b = VersionInfo.MAVEN_GROUP;
    private String c = VersionInfo.MAVEN_GROUP;
    private String d = VersionInfo.MAVEN_GROUP;
    private int e = 0;
    private boolean f = false;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private a l;
    private final SharedPreferences m;

    /* JADX INFO: compiled from: TCStringManager.java */
    public interface a {
        void a();
    }

    private void a() {
        SharedPreferences sharedPreferences = this.m;
        if (sharedPreferences != null) {
            d(sharedPreferences.getString("IABTCF_TCString", VersionInfo.MAVEN_GROUP));
            a(this.m.getInt("IABTCF_gdprApplies", 0));
            c(this.m.getString("IABTCF_PurposeConsents", VersionInfo.MAVEN_GROUP));
            e(this.m.getString("IABTCF_VendorConsents", VersionInfo.MAVEN_GROUP));
            b(this.m.getString("IABTCF_AddtlConsent", VersionInfo.MAVEN_GROUP));
        }
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.g = a(str, 1);
        this.h = a(str, 2);
        this.b = str;
    }

    public void b(String str) {
        this.d = str;
        if (TextUtils.isEmpty(str)) {
            this.j = true;
            return;
        }
        if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.k = false;
            return;
        }
        this.k = true;
        try {
            String[] strArrSplit = str.split("~");
            if (strArrSplit.length > 1) {
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    this.j = false;
                } else {
                    this.j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            }
        } catch (Throwable th) {
            o0.b("TCStringManager", th.getMessage());
        }
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(String str) {
        this.i = a(str, 867);
        this.c = str;
    }

    public e(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                byte b = -1;
                switch (str.hashCode()) {
                    case -2004976699:
                        if (str.equals("IABTCF_PurposeConsents")) {
                            b = 2;
                        }
                        break;
                    case 83641339:
                        if (str.equals("IABTCF_gdprApplies")) {
                            b = 1;
                        }
                        break;
                    case 1218895378:
                        if (str.equals("IABTCF_TCString")) {
                            b = 0;
                        }
                        break;
                    case 1342914771:
                        if (str.equals("IABTCF_AddtlConsent")) {
                            b = 4;
                        }
                        break;
                    case 1450203731:
                        if (str.equals("IABTCF_VendorConsents")) {
                            b = 3;
                        }
                        break;
                }
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    b(sharedPreferences.getString("IABTCF_AddtlConsent", VersionInfo.MAVEN_GROUP));
                                }
                            } else {
                                e(sharedPreferences.getString("IABTCF_VendorConsents", VersionInfo.MAVEN_GROUP));
                            }
                        } else {
                            c(sharedPreferences.getString("IABTCF_PurposeConsents", VersionInfo.MAVEN_GROUP));
                        }
                    } else {
                        a(sharedPreferences.getInt("IABTCF_gdprApplies", 0));
                    }
                } else {
                    d(sharedPreferences.getString("IABTCF_TCString", VersionInfo.MAVEN_GROUP));
                }
                a aVar = this.l;
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Throwable th) {
            o0.b("TCStringManager", th.getMessage());
        }
    }

    public boolean c() {
        if (this.e == 0) {
            a(true);
            return this.f;
        }
        if (MBridgeConstans.VERIFY_ATP_CONSENT) {
            a((this.i || (this.k && this.j)) && this.g && this.h);
        } else {
            a(this.i && this.g && this.h);
        }
        return this.f;
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.l = aVar;
        }
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(boolean z) {
        this.f = z;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[01]+");
    }

    private boolean a(String str, int i) {
        return a(str) && i <= str.length() && i >= 1 && '1' == str.charAt(i - 1);
    }
}
