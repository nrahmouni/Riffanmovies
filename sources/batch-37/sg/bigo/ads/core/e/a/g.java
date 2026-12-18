package sg.bigo.ads.core.e.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;
import sg.bigo.ads.api.core.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class g {
    private static final String b = "g";

    @NonNull
    private final Map<String, String> c;
    private final r d;
    private final String e;
    private final String f;
    private final String g;
    private int i;
    private final int[] h = {0, 30000, 300000};
    public int a = 0;

    private g(@NonNull Map<String, String> map, r rVar, int i, String str, String str2, String str3) {
        this.c = map;
        this.d = rVar;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.i = i;
    }

    public static g a(@NonNull Map<String, String> map, r rVar, int i, String str, String str2, String str3) {
        return new g(map, rVar, i, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Context context) {
        sg.bigo.ads.common.t.a.a(0, 3, b, "Vast tracker request start, action: " + this.e + ", url: " + b(this.f));
        sg.bigo.ads.core.e.b.a(context, 0, this.e, new sg.bigo.ads.common.u.b.d(this.f), this.g, this.i, false, this.a, this.c, new sg.bigo.ads.core.e.b.a() { // from class: sg.bigo.ads.core.e.a.g.2
            public final void a() {
                sg.bigo.ads.common.t.a.a(0, 3, g.b, "Vast tracker request error, action: " + g.this.e + ", url: " + g.b(g.this.f));
                g.b(g.this, context);
            }

            public final boolean a(int i) {
                return g.this.d != null && g.this.d.a(i);
            }

            public final void b() {
                sg.bigo.ads.common.t.a.a(0, 3, g.b, "Vast tracker request success, action: " + g.this.e + ", url: " + g.b(g.this.f));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        if (str == null || str.length() < 40) {
            return str;
        }
        return str.substring(0, 20) + "..." + str.substring(str.length() - 10);
    }

    public static /* synthetic */ void b(g gVar, Context context) {
        if (TextUtils.equals("va_show", gVar.e) || TextUtils.equals("va_cli", gVar.e) || TextUtils.equals("va_cpn_imp", gVar.e) || TextUtils.equals("va_cpn_cli", gVar.e)) {
            int i = gVar.a + 1;
            gVar.a = i;
            gVar.a(context, i);
        }
    }

    public final void a(final Context context, int i) {
        if (i >= 3) {
            sg.bigo.ads.common.t.a.a(0, 3, b, "Vast tracker retry time exceed, action: " + this.e + ", url: " + b(this.f));
            return;
        }
        int[] iArr = this.h;
        int i2 = iArr[i % iArr.length];
        if (i2 <= 0) {
            a(context);
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, b, "Vast tracker retry after " + i2 + " ms, action: " + this.e + ", url: " + b(this.f));
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.g.1
            @Override // java.lang.Runnable
            public final void run() {
                g.this.a(context);
            }
        }, (long) i2);
    }
}
