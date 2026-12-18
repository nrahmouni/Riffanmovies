package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.e;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import java.util.Map;

/* JADX INFO: compiled from: CommonParamsTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Runnable f53b = new Runnable() { // from class: com.apm.insight.j.b.1
        @Override // java.lang.Runnable
        public final void run() {
            m.a().a().removeCallbacks(this);
            m.a().a(new b(m.a().a(), e.g()));
        }
    };
    private Context a;

    public b(Handler handler, Context context) {
        super(handler, 30000L);
        this.a = context;
    }

    public static void c() {
        m.a().a(f53b, 100L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map commonParams;
        try {
            commonParams = e.a().c().getCommonParams();
        } catch (Throwable unused) {
            commonParams = null;
        }
        try {
            if (commonParams != null && com.apm.insight.nativecrash.b.a(commonParams)) {
                a(b());
            } else {
                o.a().a(commonParams, com.apm.insight.entity.b.b());
            }
        } catch (Throwable unused2) {
        }
    }
}
