package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.util.Arrays;

/* JADX INFO: compiled from: AppEventsLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AppEventsLogger {
    public static final a b = new a(null);
    public static final String c = AppEventsLogger.class.getCanonicalName();
    public final o a;

    /* JADX INFO: compiled from: AppEventsLogger.kt */
    public enum FlushBehavior {
        AUTO,
        EXPLICIT_ONLY;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static FlushBehavior[] valuesCustom() {
            FlushBehavior[] flushBehaviorArrValuesCustom = values();
            return (FlushBehavior[]) Arrays.copyOf(flushBehaviorArrValuesCustom, flushBehaviorArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: AppEventsLogger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final void a(Application application) {
            wh.p.g(application, "application");
            o.c.f(application, null);
        }

        public final void b(Application application, String str) {
            wh.p.g(application, "application");
            o.c.f(application, str);
        }

        public final String c(Context context) {
            wh.p.g(context, "context");
            return o.c.i(context);
        }

        public final FlushBehavior d() {
            return o.c.j();
        }

        public final void f(Context context, String str) {
            wh.p.g(context, "context");
            o.c.m(context, str);
        }

        public final AppEventsLogger g(Context context) {
            wh.p.g(context, "context");
            return new AppEventsLogger(context, null, null, null);
        }

        public final void h() {
            o.c.s();
        }

        public final String e() {
            return b.b();
        }
    }

    public AppEventsLogger(Context context, String str, AccessToken accessToken) {
        this.a = new o(context, str, accessToken);
    }

    public /* synthetic */ AppEventsLogger(Context context, String str, AccessToken accessToken, wh.i iVar) {
        this(context, str, accessToken);
    }

    public static final void a(Application application) {
        b.a(application);
    }

    public final void b() {
        this.a.j();
    }

    public final void c(String str, Bundle bundle) {
        this.a.l(str, bundle);
    }
}
