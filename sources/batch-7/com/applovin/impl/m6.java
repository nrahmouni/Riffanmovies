package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m6 implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final com.applovin.impl.sdk.k a;
    private final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f66c;
    private Integer d;
    private Integer e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    public Boolean a(int i) {
        return p6.a(i, this.g);
    }

    public boolean b() {
        return p6.a(this.g);
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return k6.a(this.f66c);
    }

    private Integer a(String str) {
        if (this.b.contains(str)) {
            Integer num = (Integer) o4.a(str, null, Integer.class, this.b, false);
            if (num != null) {
                return num;
            }
            Long l = (Long) o4.a(str, null, Long.class, this.b, false);
            if (l != null && l.longValue() >= -2147483648L && l.longValue() <= 2147483647L) {
                return Integer.valueOf(l.intValue());
            }
            String str2 = (String) o4.a(str, null, String.class, this.b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "String value (" + str2 + ") for " + str + " is not numeric - storing value as null");
                }
            }
        }
        return null;
    }

    private Integer h() {
        String strA = n4.u.a();
        if (this.b.contains(strA)) {
            Integer num = (Integer) o4.a(strA, null, Integer.class, this.b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "Integer value (" + num + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l = (Long) o4.a(strA, null, Long.class, this.b, false);
            if (l != null) {
                if (l.longValue() == 1 || l.longValue() == 0) {
                    return Integer.valueOf(l.intValue());
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "Long value (" + l + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) o4.a(strA, null, Boolean.class, this.b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) o4.a(strA, null, String.class, this.b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().b("TcfManager", "String value (" + str + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    public Boolean b(int i) {
        String str = this.i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i - 1));
    }

    public Boolean c(int i) {
        String str = this.j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i - 1));
    }

    public Boolean d(int i) {
        String str = this.h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i - 1));
    }

    public Integer e() {
        return this.f66c;
    }

    public Integer f() {
        return this.d;
    }

    public Integer g() {
        return this.e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.f66c) + a("CMP SDK Version", this.d) + a(n4.u.a(), this.e) + a(n4.v.a(), this.f) + a(n4.w.a(), this.g);
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
            return;
        }
        if (str.equals(n4.s.a())) {
            this.f66c = a(str);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f66c);
            }
            this.a.R0();
            return;
        }
        if (str.equals(n4.t.a())) {
            this.d = a(str);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.d);
                return;
            }
            return;
        }
        if (str.equals(n4.u.a())) {
            this.e = h();
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.e);
                return;
            }
            return;
        }
        if (str.equals(n4.v.a())) {
            this.f = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f);
            }
            this.a.R0();
            return;
        }
        if (str.equals(n4.w.a())) {
            this.g = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.g);
            }
            b(this.g);
            return;
        }
        if (str.equals(n4.x.a())) {
            this.h = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.h);
                return;
            }
            return;
        }
        if (str.equals(n4.y.a())) {
            String str2 = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str2);
                return;
            }
            return;
        }
        if (str.equals(n4.z.a())) {
            this.i = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.i);
                return;
            }
            return;
        }
        if (str.equals(n4.A.a())) {
            String str3 = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str3);
                return;
            }
            return;
        }
        if (str.equals(n4.B.a())) {
            this.j = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.j);
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) o4.a(str, null, String.class, sharedPreferences);
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str4);
            }
        }
    }

    public m6(com.applovin.impl.sdk.k kVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.o());
        this.b = defaultSharedPreferences;
        this.a = kVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f66c = a(n4.s.a());
        this.d = a(n4.t.a());
        this.e = h();
        this.f = (String) o4.a(n4.v, null, defaultSharedPreferences, false);
        this.g = (String) o4.a(n4.w, null, defaultSharedPreferences, false);
        this.h = (String) o4.a(n4.x, null, defaultSharedPreferences, false);
        this.i = (String) o4.a(n4.z, null, defaultSharedPreferences, false);
        this.j = (String) o4.a(n4.B, null, defaultSharedPreferences, false);
        b(this.g);
    }

    private void b(String str) {
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("TcfManager", "Attempting to update consent from Additional Consent string: " + str);
        }
        Boolean boolA = p6.a(1301, str);
        if (boolA != null) {
            if (boolA.booleanValue()) {
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                l0.b(true, com.applovin.impl.sdk.k.o());
            } else {
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                l0.b(false, com.applovin.impl.sdk.k.o());
            }
            this.a.R0();
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    private void a() {
        this.f66c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    private String a(String str, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(str);
        sb.append(" - ");
        sb.append(obj != null ? obj.toString() : "No value set");
        return sb.toString();
    }
}
