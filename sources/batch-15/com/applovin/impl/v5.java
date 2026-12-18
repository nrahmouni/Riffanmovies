package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class v5 extends w4 {
    private final AppLovinAdLoadListener g;
    private final a h;

    public static final class a extends f7 {
        public void a(c8 c8Var) {
            if (c8Var == null) {
                throw new IllegalArgumentException("No aggregated vast response specified");
            }
            ((f7) this).b.add(c8Var);
        }

        public a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
            super(jSONObject, jSONObject2, kVar);
        }
    }

    public static final class b extends v5 {
        private final String i;

        @Override // java.lang.Runnable
        public void run() {
            c8 c8VarB = b(this.i);
            if (c8VarB != null) {
                a(c8VarB);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Unable to process XML: " + this.i);
            }
            c(this.i);
            a(g7.f);
        }

        public b(String str, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            this.i = str;
        }
    }

    public static v5 a(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new c(new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    public static final class c extends v5 {
        private final JSONObject i;

        public c(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            this.i = f7Var.b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.i, "xml", null);
            if (StringUtils.isValidString(string)) {
                if (string.length() < ((Integer) ((w4) this).a.a(l4.q4)).intValue()) {
                    c8 c8VarB = b(string);
                    if (c8VarB != null) {
                        a(c8VarB);
                        return;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        ((w4) this).c.b(((w4) this).b, "Unable to process XML: " + string);
                    }
                    c(string);
                    a(g7.f);
                    return;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "VAST response is over max length");
                }
                a(g7.f);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "No VAST response received.");
            }
            a(g7.j);
        }
    }

    public static final class d extends v5 {
        private final c8 i;

        public d(c8 c8Var, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            if (c8Var != null) {
                if (f7Var != null) {
                    if (appLovinAdLoadListener != null) {
                        this.i = c8Var;
                        return;
                    }
                    throw new IllegalArgumentException("No callback specified.");
                }
                throw new IllegalArgumentException("No context specified.");
            }
            throw new IllegalArgumentException("No response specified.");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Processing VAST Wrapper response...");
            }
            a(this.i);
        }
    }

    public v5(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskProcessVastResponse", kVar);
        if (f7Var == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.g = appLovinAdLoadListener;
        this.h = (a) f7Var;
    }

    public c8 b(String str) {
        try {
            return d8.a(str, ((w4) this).a);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Failed to process VAST response", th);
            }
            a(g7.f);
            ((w4) this).a.E().a(((w4) this).b, th);
            return null;
        }
    }

    public void c(String str) {
        if (str == null) {
            return;
        }
        Iterator it = StringUtils.getRegexMatches(StringUtils.match(str, (String) ((w4) this).a.a(l4.J4)), 1).iterator();
        while (it.hasNext()) {
            c8 c8VarB = b("<VAST>" + ((String) it.next()) + "</VAST>");
            if (c8VarB != null) {
                this.h.a(c8VarB);
            }
        }
    }

    public static v5 a(String str, JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new b(str, new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    public static v5 a(c8 c8Var, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new d(c8Var, f7Var, appLovinAdLoadListener, kVar);
    }

    public void a(c8 c8Var) {
        int iD = this.h.d();
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Finished parsing XML at depth " + iD);
        }
        this.h.a(c8Var);
        if (n7.b(c8Var)) {
            int iIntValue = ((Integer) ((w4) this).a.a(l4.r4)).intValue();
            if (iD < iIntValue) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.a(((w4) this).b, "VAST response is wrapper. Resolving...");
                }
                ((w4) this).a.q0().a(new d6(this.h, this.g, ((w4) this).a));
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Reached beyond max wrapper depth of " + iIntValue);
            }
            a(g7.i);
            return;
        }
        if (n7.a(c8Var)) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "VAST response is inline. Rendering ad...");
            }
            ((w4) this).a.q0().a(new y5(this.h, this.g, ((w4) this).a));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "VAST response is an error");
        }
        a(g7.j);
    }

    public void a(g7 g7Var) {
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.b(((w4) this).b, "Failed to process VAST response due to VAST error code " + g7Var);
        }
        n7.a(this.h, this.g, g7Var, -6, ((w4) this).a);
    }
}
