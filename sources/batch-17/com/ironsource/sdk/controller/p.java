package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.n9;
import com.ironsource.xo;
import com.ironsource.yo;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface p {

    public static final class a implements p {
        private b a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, yo yoVar) {
            this(str, yoVar, new k.b(), new k.a());
            wh.p.g(str, "method");
            wh.p.g(yoVar, "openUrlConfigurations");
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0057 */
        public a(String str, yo yoVar, com.ironsource.h hVar, com.ironsource.g gVar) {
            b aVar;
            wh.p.g(str, "method");
            wh.p.g(yoVar, "openUrlConfigurations");
            wh.p.g(hVar, "activityIntentFactory");
            wh.p.g(gVar, "actionIntentFactory");
            int iHashCode = str.hashCode();
            if (iHashCode != -1455867212) {
                if (iHashCode != 109770977) {
                    if (iHashCode == 1224424441 && str.equals("webview")) {
                        aVar = new b.d(yoVar, hVar);
                    } else {
                        aVar = new b.C0006b(str);
                    }
                } else if (str.equals("store")) {
                    aVar = new b.c(yoVar, hVar);
                } else {
                    aVar = new b.C0006b(str);
                }
            } else if (str.equals("external_browser")) {
                aVar = new b.a(yoVar, gVar);
            } else {
                aVar = new b.C0006b(str);
            }
            this.a = aVar;
        }

        @Override // com.ironsource.sdk.controller.p
        public c a(Context context, xo xoVar) {
            wh.p.g(context, "context");
            wh.p.g(xoVar, "openUrl");
            try {
                return this.a.a(context, xoVar);
            } catch (Exception e) {
                n9.d().a(e);
                String message = e.getMessage();
                String message2 = message == null || message.length() == 0 ? "" : e.getMessage();
                wh.p.d(message2);
                return new c.a(message2);
            }
        }
    }

    public interface b {

        public static final class a implements b {
            private final yo a;
            private final com.ironsource.g b;

            public a(yo yoVar, com.ironsource.g gVar) {
                wh.p.g(yoVar, "configurations");
                wh.p.g(gVar, "intentFactory");
                this.a = yoVar;
                this.b = gVar;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, xo xoVar) {
                wh.p.g(context, "context");
                wh.p.g(xoVar, "openUrl");
                if (TextUtils.isEmpty(xoVar.d())) {
                    return new c.a("url is empty");
                }
                Intent intentA = this.b.a();
                intentA.setData(Uri.parse(xoVar.d()));
                String strC = xoVar.c();
                if (!(strC == null || strC.length() == 0)) {
                    intentA = intentA.setPackage(xoVar.c());
                    wh.p.f(intentA, "this.setPackage(openUrl.packageName)");
                }
                if (!(context instanceof Activity)) {
                    intentA = intentA.addFlags(this.a.c());
                }
                wh.p.f(intentA, "intentFactory\n          …ations.flags) else this }");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentA);
                return c.b.a;
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.p$b$b, reason: collision with other inner class name */
        public static final class C0006b implements b {
            private final String a;

            public C0006b(String str) {
                wh.p.g(str, "method");
                this.a = str;
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, xo xoVar) {
                wh.p.g(context, "context");
                wh.p.g(xoVar, "openUrl");
                return new c.a("method " + this.a + " is unsupported");
            }
        }

        public static final class c implements b {
            private final yo a;
            private final com.ironsource.h b;

            public c(yo yoVar, com.ironsource.h hVar) {
                wh.p.g(yoVar, "configurations");
                wh.p.g(hVar, "intentFactory");
                this.a = yoVar;
                this.b = hVar;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, xo xoVar) {
                wh.p.g(context, "context");
                wh.p.g(xoVar, "openUrl");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new OpenUrlActivity.e(this.b).a(this.a.c()).a(xoVar.d()).b(true).c(true).a(context));
                return c.b.a;
            }
        }

        public static final class d implements b {
            private final yo a;
            private final com.ironsource.h b;

            public d(yo yoVar, com.ironsource.h hVar) {
                wh.p.g(yoVar, "configurations");
                wh.p.g(hVar, "intentFactory");
                this.a = yoVar;
                this.b = hVar;
            }

            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
                p0.startActivity(p1);
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, xo xoVar) {
                wh.p.g(context, "context");
                wh.p.g(xoVar, "openUrl");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new OpenUrlActivity.e(this.b).a(this.a.c()).a(xoVar.d()).a(this.a.d()).b(true).a(context));
                return c.b.a;
            }
        }

        c a(Context context, xo xoVar);
    }

    public static abstract class c {

        public static final class a extends c {
            private final String a;

            public a() {
                this(null, 1, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(null);
                wh.p.g(str, "errorMessage");
                this.a = str;
            }

            public /* synthetic */ a(String str, int i, wh.i iVar) {
                this((i & 1) != 0 ? "" : str);
            }

            public static /* synthetic */ a a(a aVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.a;
                }
                return aVar.a(str);
            }

            public final a a(String str) {
                wh.p.g(str, "errorMessage");
                return new a(str);
            }

            public final String a() {
                return this.a;
            }

            public final String b() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && wh.p.b(this.a, ((a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Error(errorMessage=" + this.a + ')';
            }
        }

        public static final class b extends c {
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(wh.i iVar) {
            this();
        }
    }

    c a(Context context, xo xoVar);
}
