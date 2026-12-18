package io.bidmachine.analytics.internal;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class H extends i {
    public static final a j = new a(null);
    private final J g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final I f158h;
    private final String i;

    public H(J j2, I i) {
        this.g = j2;
        this.f158h = i;
        this.i = "alog";
    }

    public Object a(ReaderConfig.Rule rule, mh.c<? super String> cVar) {
        return this.f158h.a(rule);
    }

    public void d(Context context) {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public /* synthetic */ H(J j2, I i, int i2, wh.i iVar) {
        this(j2, (i2 & 2) != 0 ? new I(j2, null, 2, null) : i);
    }

    public String a() {
        return this.i;
    }

    public void f(Context context) {
        this.f158h.b();
        super.f(context);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(i.a aVar) {
        super.a(aVar);
        this.f158h.a(aVar);
    }

    public void e(Context context) {
        super.e(context);
        this.f158h.a();
    }
}
