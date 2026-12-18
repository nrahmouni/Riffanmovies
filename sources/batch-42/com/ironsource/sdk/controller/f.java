package com.ironsource.sdk.controller;

import com.ironsource.og;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface f {

    public static final class a {
        public static final C0008a c = new C0008a(null);
        private final String a;
        private final JSONObject b;

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$a$a, reason: collision with other inner class name */
        public static final class C0008a {
            private C0008a() {
            }

            public /* synthetic */ C0008a(wh.i iVar) {
                this();
            }

            public final a a(String str) throws JSONException {
                wh.p.g(str, "jsonStr");
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
                String string = jSONObjectJsonObjectInit.getString(b.b);
                JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject(b.d);
                wh.p.f(string, og.d);
                return new a(string, jSONObjectOptJSONObject);
            }
        }

        public a(String str, JSONObject jSONObject) {
            wh.p.g(str, b.b);
            this.a = str;
            this.b = jSONObject;
        }

        public static /* synthetic */ a a(a aVar, String str, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                jSONObject = aVar.b;
            }
            return aVar.a(str, jSONObject);
        }

        public static final a a(String str) throws JSONException {
            return c.a(str);
        }

        public final a a(String str, JSONObject jSONObject) {
            wh.p.g(str, b.b);
            return new a(str, jSONObject);
        }

        public final String a() {
            return this.a;
        }

        public final JSONObject b() {
            return this.b;
        }

        public final String c() {
            return this.a;
        }

        public final JSONObject d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return wh.p.b(this.a, aVar.a) && wh.p.b(this.b, aVar.b);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            JSONObject jSONObject = this.b;
            return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public String toString() {
            return "CallbackToNative(msgId=" + this.a + ", params=" + this.b + ')';
        }
    }

    public static final class b {
        public static final b a = new b();
        public static final String b = "msgId";
        public static final String c = "adId";
        public static final String d = "params";
        public static final String e = "success";
        public static final String f = "reason";
        public static final String g = "command";

        private b() {
        }
    }

    public static final class c {
        private final String a;
        private final String b;
        private final JSONObject c;
        private String d;

        public c(String str, String str2, JSONObject jSONObject) {
            wh.p.g(str, b.c);
            wh.p.g(str2, b.g);
            wh.p.g(jSONObject, b.d);
            this.a = str;
            this.b = str2;
            this.c = jSONObject;
            String string = UUID.randomUUID().toString();
            wh.p.f(string, "randomUUID().toString()");
            this.d = string;
        }

        public static /* synthetic */ c a(c cVar, String str, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.a;
            }
            if ((i & 2) != 0) {
                str2 = cVar.b;
            }
            if ((i & 4) != 0) {
                jSONObject = cVar.c;
            }
            return cVar.a(str, str2, jSONObject);
        }

        public final c a(String str, String str2, JSONObject jSONObject) {
            wh.p.g(str, b.c);
            wh.p.g(str2, b.g);
            wh.p.g(jSONObject, b.d);
            return new c(str, str2, jSONObject);
        }

        public final String a() {
            return this.a;
        }

        public final void a(String str) {
            wh.p.g(str, "<set-?>");
            this.d = str;
        }

        public final String b() {
            return this.b;
        }

        public final JSONObject c() {
            return this.c;
        }

        public final String d() {
            return this.a;
        }

        public final String e() {
            return this.b;
        }

        public boolean equals(Object obj) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            return wh.p.b(this.d, cVar.d) && wh.p.b(this.a, cVar.a) && wh.p.b(this.b, cVar.b) && wh.p.b(this.c.toString(), cVar.c.toString());
        }

        public final String f() {
            return this.d;
        }

        public final JSONObject g() {
            return this.c;
        }

        public final String h() {
            String string = IronSourceVideoBridge.jsonObjectInit().put(b.b, this.d).put(b.c, this.a).put(b.d, this.c).toString();
            wh.p.f(string, "JSONObject()\n          .…ms)\n          .toString()");
            return string;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public String toString() {
            return "MessageToController(adId=" + this.a + ", command=" + this.b + ", params=" + this.c + ')';
        }
    }
}
