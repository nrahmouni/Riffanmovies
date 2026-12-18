package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: InternalAppEventsLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class x {
    public static final a b = new a(null);
    public final o a;

    /* JADX INFO: compiled from: InternalAppEventsLogger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final x a(String str, String str2, AccessToken accessToken) {
            wh.p.g(str, "activityName");
            return new x(str, str2, accessToken);
        }

        public final Executor b() {
            return o.c.h();
        }

        public final AppEventsLogger.FlushBehavior c() {
            return o.c.j();
        }

        public final String d() {
            return o.c.l();
        }

        @RestrictTo({RestrictTo.Scope.GROUP_ID})
        public final void e(Map<String, String> map) {
            wh.p.g(map, "ud");
            a0.g(map);
        }
    }

    public x(o oVar) {
        wh.p.g(oVar, "loggerImpl");
        this.a = oVar;
    }

    public final void a() {
        this.a.j();
    }

    public final void b(Bundle bundle) {
        wh.p.g(bundle, "parameters");
        if (((bundle.getInt("previous") & 2) != 0) || o1.t.p()) {
            this.a.o("fb_sdk_settings_changed", null, bundle);
        }
    }

    public final void e(String str, String str2) {
        this.a.n(str, str2);
    }

    public x(Context context) {
        this(new o(context, null, null));
    }

    public final void c(String str, double d, Bundle bundle) {
        if (o1.t.p()) {
            this.a.k(str, d, bundle);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (o1.t.p()) {
            this.a.l(str, bundle);
        }
    }

    public final void f(String str) {
        if (o1.t.p()) {
            this.a.o(str, null, null);
        }
    }

    public final void g(String str, Bundle bundle) {
        if (o1.t.p()) {
            this.a.o(str, null, bundle);
        }
    }

    public final void h(String str, Double d, Bundle bundle) {
        if (o1.t.p()) {
            this.a.o(str, d, bundle);
        }
    }

    public final void i(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (o1.t.p()) {
            this.a.p(str, bigDecimal, currency, bundle);
        }
    }

    public final void j(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (o1.t.p()) {
            this.a.r(bigDecimal, currency, bundle);
        }
    }

    public x(Context context, String str) {
        this(new o(context, str, null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(String str, String str2, AccessToken accessToken) {
        this(new o(str, str2, accessToken));
        wh.p.g(str, "activityName");
    }
}
