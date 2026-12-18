package sg.bigo.ads.a;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import sg.bigo.ads.api.AdTag;
import sg.bigo.ads.common.n.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class b implements sg.bigo.ads.a.a.a.a {
    private static final b c = new b();
    public final sg.bigo.ads.a.a.a a = new sg.bigo.ads.a.a.a();
    private final int d = 300000;
    private final int e = 200;
    public final Set<String> b = new LinkedHashSet();
    private final HashMap<String, Long> f = new HashMap<>();
    private int g = 0;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f51j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f52k = false;

    /* JADX INFO: renamed from: sg.bigo.ads.a.b$1, reason: invalid class name */
    public class AnonymousClass1 extends CustomTabsCallback {
        public final /* synthetic */ a.c a;

        public AnonymousClass1(a.c cVar) {
            this.a = cVar;
        }

        public final void onNavigationEvent(int i, Bundle bundle) {
            super.onNavigationEvent(i, bundle);
            if (this.a == null) {
                return;
            }
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Receive custom tab event: " + b.a(i));
            if (i == 5) {
                this.a.a();
                return;
            }
            if (i == 1) {
                this.a.b();
                return;
            }
            if (i == 3) {
                this.a.d();
                return;
            }
            if (i == 4) {
                this.a.c();
                return;
            }
            if (i == 2) {
                this.a.e();
            } else if (i == 6) {
                this.a.f();
                b.this.a.d = null;
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.a.b$2, reason: invalid class name */
    public class AnonymousClass2 implements sg.bigo.ads.a.a.a.b {
        public final /* synthetic */ a.b a;
        public final /* synthetic */ String b;

        public AnonymousClass2(a.b bVar, String str) {
            this.a = bVar;
            this.b = str;
        }

        public final void a(Context context, sg.bigo.ads.a.a.b.a aVar) {
            a.b bVar = this.a;
            if (bVar != null) {
                bVar.a(context, this.b, 2, aVar == null ? kf.b.ANONYMOUS_REGION_ID : aVar.b);
            }
        }

        public final void a(sg.bigo.ads.a.a.b.a aVar) {
            a.b bVar = this.a;
            if (bVar == null || aVar == null) {
                return;
            }
            bVar.a(aVar.e, aVar.d, aVar.c);
        }
    }

    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "Navigation Started";
            case 2:
                return "Navigation Finished";
            case 3:
                return "Navigation Failed";
            case 4:
                return "Navigation Aborted";
            case AdTag.MEDIA_VIEW /* 5 */:
                return "Tab Shown";
            case AdTag.DESCRIPTION /* 6 */:
                return "Tab Hidden";
            default:
                return "Unknown Event";
        }
    }

    public static b a() {
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void e() {
        if (!this.i) {
            this.f52k = false;
            return;
        }
        if (!this.f52k) {
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The task of preload start.");
        }
        String str = null;
        try {
            Iterator<String> it = this.b.iterator();
            if (!it.hasNext()) {
                sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The task of preload stop.");
                this.f52k = false;
                return;
            }
            this.f52k = true;
            final String next = it.next();
            try {
                this.b.remove(next);
            } catch (Exception unused) {
                str = next;
                next = str;
            }
            if (TextUtils.isEmpty(next)) {
                return;
            }
            d.a(1, new Runnable() { // from class: sg.bigo.ads.a.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    CustomTabsSession customTabsSessionA;
                    Long l = (Long) b.this.f.get(next);
                    if (l == null || SystemClock.elapsedRealtime() - l.longValue() > 300000) {
                        Uri uri = Uri.parse(next);
                        sg.bigo.ads.a.a.a aVar = b.this.a;
                        boolean zMayLaunchUrl = (aVar.a == null || (customTabsSessionA = aVar.a()) == null) ? false : customTabsSessionA.mayLaunchUrl(uri, null, null);
                        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Preload url state: " + zMayLaunchUrl + ", url: " + next);
                        if (!zMayLaunchUrl) {
                            sg.bigo.ads.core.d.b.a(3002, 10115, String.valueOf(next));
                        }
                        b.this.f.put(next, Long.valueOf(SystemClock.elapsedRealtime()));
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The url that wait for preload has been preloaded before: " + next);
                    }
                    d.a(2, new Runnable() { // from class: sg.bigo.ads.a.b.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.e();
                        }
                    }, 200L);
                }
            });
        } catch (Exception unused2) {
        }
    }

    public final boolean a(Context context) {
        String str;
        if (!this.f51j) {
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome service is unavailable.");
            return false;
        }
        boolean zBindCustomTabsService = true;
        if (this.i) {
            str = "Chrome service connected";
        } else {
            if (!this.h) {
                this.h = true;
                sg.bigo.ads.a.a.a aVar = this.a;
                aVar.c = this;
                if (aVar.a == null) {
                    sg.bigo.ads.a.a.b.a aVarA = sg.bigo.ads.a.a.b.a(context);
                    if (aVarA == null || !aVarA.a) {
                        zBindCustomTabsService = false;
                    } else {
                        sg.bigo.ads.a.a.c cVar = new sg.bigo.ads.a.a.c(aVar);
                        aVar.b = cVar;
                        zBindCustomTabsService = CustomTabsClient.bindCustomTabsService(context, aVarA.e, cVar);
                    }
                }
                if (!zBindCustomTabsService) {
                    this.h = false;
                    int i = this.g;
                    this.g = i + 1;
                    if (i < 3) {
                        this.f51j = false;
                    }
                }
                return zBindCustomTabsService;
            }
            str = "Chrome service connect trying.";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", str);
        return true;
    }

    @MainThread
    public final void b() {
        if (this.f52k) {
            return;
        }
        e();
    }

    public final void c() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service connected.");
        this.i = true;
        this.h = false;
        b();
    }

    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service disconnected.");
        this.i = false;
        this.h = false;
    }
}
