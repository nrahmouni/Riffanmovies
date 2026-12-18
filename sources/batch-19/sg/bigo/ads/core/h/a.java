package sg.bigo.ads.core.h;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends sg.bigo.ads.common.h.d {
    private static final a g = new a();
    public String e;
    public AtomicBoolean f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: sg.bigo.ads.core.h.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ Context a;

        public AnonymousClass1(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.f.set(true);
            a.a(a.this, this.a);
        }
    }

    private a() {
    }

    public static /* synthetic */ void a(a aVar, Context context) {
        if (aVar.e(context)) {
            String strD = aVar.d(context);
            ((sg.bigo.ads.common.h.d) aVar).a = strD;
            if (!TextUtils.isEmpty(strD)) {
                sg.bigo.ads.common.t.a.a("BannerJsManager", "Fetch banner js from file successfully.");
                ((sg.bigo.ads.common.h.d) aVar).b = true;
            }
        }
        aVar.b(context);
    }

    public static a f() {
        return g;
    }

    public final String a() {
        return "BannerJsManager";
    }

    public final String a(Context context) {
        return o.h(context);
    }

    public final void a(String str) {
        sg.bigo.ads.common.x.a.c(str);
    }

    public final boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.equals(str, str2)) ? false : true;
    }

    public final String b() {
        return "banner_insert_js.js";
    }

    public final boolean b(String str) {
        return true;
    }

    public final String c() {
        return null;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return sg.bigo.ads.common.x.a.h();
    }
}
