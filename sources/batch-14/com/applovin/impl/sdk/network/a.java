package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f229c;
    private Map d;
    private final JSONObject e;
    private String f;
    private final Object g;
    private final int h;
    private int i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final i4.a p;
    private final boolean q;
    private final boolean r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0011a {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f231c;
        public Map e;
        public JSONObject f;
        public Object g;
        public int i;
        public int j;
        public boolean k;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public i4.a q;
        public int h = 1;
        public boolean l = true;
        public Map d = new HashMap();

        public C0011a a(Map map) {
            this.e = map;
            return this;
        }

        public C0011a b(String str) {
            this.f230b = str;
            return this;
        }

        public C0011a c(String str) {
            this.a = str;
            return this;
        }

        public C0011a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public C0011a b(Map map) {
            this.d = map;
            return this;
        }

        public C0011a c(int i) {
            this.i = i;
            return this;
        }

        public C0011a d(boolean z) {
            this.l = z;
            return this;
        }

        public C0011a e(boolean z) {
            this.m = z;
            return this;
        }

        public C0011a f(boolean z) {
            this.o = z;
            return this;
        }

        public C0011a(k kVar) {
            this.i = ((Integer) kVar.a(l4.L2)).intValue();
            this.j = ((Integer) kVar.a(l4.K2)).intValue();
            this.m = ((Boolean) kVar.a(l4.h3)).booleanValue();
            this.n = ((Boolean) kVar.a(l4.L4)).booleanValue();
            this.q = i4.a.a(((Integer) kVar.a(l4.M4)).intValue());
            this.p = ((Boolean) kVar.a(l4.k5)).booleanValue();
        }

        public C0011a a(String str) {
            this.f231c = str;
            return this;
        }

        public C0011a b(int i) {
            this.j = i;
            return this;
        }

        public C0011a c(boolean z) {
            this.k = z;
            return this;
        }

        public C0011a a(Object obj) {
            this.g = obj;
            return this;
        }

        public C0011a b(boolean z) {
            this.p = z;
            return this;
        }

        public C0011a a(int i) {
            this.h = i;
            return this;
        }

        public C0011a a(boolean z) {
            this.n = z;
            return this;
        }

        public C0011a a(i4.a aVar) {
            this.q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.f228b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        Map map = this.f229c;
        if (map == null ? aVar.f229c != null : !map.equals(aVar.f229c)) {
            return false;
        }
        Map map2 = this.d;
        if (map2 == null ? aVar.d != null : !map2.equals(aVar.d)) {
            return false;
        }
        String str2 = this.f;
        if (str2 == null ? aVar.f != null : !str2.equals(aVar.f)) {
            return false;
        }
        String str3 = this.f228b;
        if (str3 == null ? aVar.f228b != null : !str3.equals(aVar.f228b)) {
            return false;
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null ? aVar.e != null : !jSONObject.equals(aVar.e)) {
            return false;
        }
        Object obj2 = this.g;
        if (obj2 == null ? aVar.g == null : obj2.equals(aVar.g)) {
            return this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.m == aVar.m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r;
        }
        return false;
    }

    public String a() {
        return this.f;
    }

    public JSONObject b() {
        return this.e;
    }

    public int c() {
        return this.h - this.i;
    }

    public Object d() {
        return this.g;
    }

    public i4.a e() {
        return this.p;
    }

    public String f() {
        return this.a;
    }

    public Map g() {
        return this.d;
    }

    public String h() {
        return this.f228b;
    }

    public Map i() {
        return this.f229c;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.j;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.l;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.a + ", backupEndpoint=" + this.f + ", httpMethod=" + this.f228b + ", httpHeaders=" + this.d + ", body=" + this.e + ", emptyResponse=" + this.g + ", initialRetryAttempts=" + this.h + ", retryAttemptsLeft=" + this.i + ", timeoutMillis=" + this.j + ", retryDelayMillis=" + this.k + ", exponentialRetries=" + this.l + ", retryOnAllErrors=" + this.m + ", retryOnNoConnection=" + this.n + ", encodingEnabled=" + this.o + ", encodingType=" + this.p + ", trackConnectionSpeed=" + this.q + ", gzipBodyEncoding=" + this.r + '}';
    }

    public a(C0011a c0011a) {
        this.a = c0011a.f230b;
        this.f228b = c0011a.a;
        this.f229c = c0011a.d;
        this.d = c0011a.e;
        this.e = c0011a.f;
        this.f = c0011a.f231c;
        this.g = c0011a.g;
        int i = c0011a.h;
        this.h = i;
        this.i = i;
        this.j = c0011a.i;
        this.k = c0011a.j;
        this.l = c0011a.k;
        this.m = c0011a.l;
        this.n = c0011a.m;
        this.o = c0011a.n;
        this.p = c0011a.q;
        this.q = c0011a.o;
        this.r = c0011a.p;
    }

    public void a(int i) {
        this.i = i;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4 = super.hashCode() * 31;
        String str = this.a;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode4 + iHashCode) * 31;
        String str2 = this.f;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.f228b;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Object obj = this.g;
        if (obj != null) {
            iHashCode5 = obj.hashCode();
        }
        int iB = ((((((((((((((((((((((i3 + iHashCode5) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.p.b()) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
        Map map = this.f229c;
        if (map != null) {
            iB = (iB * 31) + map.hashCode();
        }
        Map map2 = this.d;
        if (map2 != null) {
            iB = (iB * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            char[] charArray = jSONObject.toString().toCharArray();
            Arrays.sort(charArray);
            return (iB * 31) + new String(charArray).hashCode();
        }
        return iB;
    }

    public static C0011a a(k kVar) {
        return new C0011a(kVar);
    }
}
