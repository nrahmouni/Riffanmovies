package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ve implements re {
    private final JSONObject a;

    public static final class a {
        public static final boolean b = false;
        public static final int d = 24;
        public static final a a = new a();
        private static final int c = we.SendEvent.b();

        private a() {
        }

        public final int a() {
            return c;
        }
    }

    public ve(JSONObject jSONObject) {
        this.a = jSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObject;
    }

    public long a() {
        return ((long) this.a.optInt("timeout", 24)) * 1000;
    }

    public we b() {
        return we.b.a(this.a.optInt("strategy", a.a.a()));
    }

    public boolean c() {
        return this.a.optBoolean("enable", false);
    }
}
