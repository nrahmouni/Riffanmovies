package aj;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.MobileAds;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.yk.e.I1I;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AdmobSdkUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 {
    public static volatile c0 j;
    public long a = 0L;
    public ConcurrentLinkedQueue<Runnable> b = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f0c = false;
    public boolean d = false;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public IComCallback f = null;
    public WeakReference<Activity> g = null;
    public boolean h = false;
    public b i = new b();

    /* JADX INFO: compiled from: AdmobSdkUtils.java */
    public class a implements Runnable {
        public final /* synthetic */ IComCallback a;
        public final /* synthetic */ Context b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c0 f1c;

        public a(Context context, IComCallback iComCallback, c0 c0Var) {
            this.f1c = c0Var;
            this.a = iComCallback;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1c.f0c = true;
            this.f1c.d = false;
            if (this.f1c.h) {
                AdLog.i("doInitSdk");
                c0.m(this.b, this.a, this.f1c);
                return;
            }
            this.f1c.f = this.a;
            if (this.f1c.g != null) {
                AdLog.i("doInitUmp");
                this.f1c.h = true;
                c0 c0Var = this.f1c;
                c0Var.k((Activity) c0Var.g.get(), this.f1c.f);
            }
        }
    }

    /* JADX INFO: compiled from: AdmobSdkUtils.java */
    public class b extends f {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NonNull Activity activity) {
            c0.this.g = new WeakReference<>(activity);
            c0 c0Var = c0.this;
            if (!c0Var.f0c || c0Var.h) {
                return;
            }
            c0Var.h = true;
            c0Var.k(c0Var.g.get(), c0.this.f);
        }
    }

    public static void r(c0 c0Var, IComCallback iComCallback) {
        c0Var.p(true, "", iComCallback);
    }

    public final synchronized void l(Context context, IComCallback iComCallback) {
        try {
            AdLog.i("Admob initSdk");
            this.b.offer(new a(context, iComCallback, this));
            if (!this.f0c) {
                this.b.poll().run();
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("init admob sdk failed, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.ad(sbIL1Iii.toString());
            AdLog.e(e.getMessage(), e);
            iComCallback.onFailed(-1, e.getMessage());
        }
    }

    public final void n(ConsentInformation consentInformation, Activity activity, IComCallback iComCallback, FormError formError) {
        if (formError != null) {
            AdLog.w(String.format("%s: %s", Integer.valueOf(formError.getErrorCode()), formError.getMessage()));
        }
        if (consentInformation.canRequestAds()) {
            if (!this.e.getAndSet(true)) {
                MobileAds.initialize(activity, new s(this, System.currentTimeMillis(), iComCallback));
            } else {
                AdLog.i("Admob utils has success");
                p(true, "", iComCallback);
            }
        }
    }

    public final void o(IComCallback iComCallback, FormError formError) {
        String str = String.format("%s: %s", Integer.valueOf(formError.getErrorCode()), formError.getMessage());
        AdLog.w(str);
        p(false, str, iComCallback);
    }

    public final void p(boolean z, String str, IComCallback iComCallback) {
        boolean zIsEmpty;
        if (iComCallback != null) {
            try {
                if (!z) {
                    iComCallback.onFailed(-1, str);
                } else if (!this.d) {
                    this.d = true;
                    iComCallback.onSuccess();
                }
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                iComCallback.onFailed(-1, e.getMessage());
                if (zIsEmpty) {
                    return;
                }
            } finally {
                this.f0c = false;
                if (!this.b.isEmpty()) {
                    this.b.poll().run();
                }
            }
        }
        this.f0c = false;
        if (this.b.isEmpty()) {
        }
    }

    public static c0 e() {
        if (j == null) {
            synchronized (c0.class) {
                if (j == null) {
                    j = new c0();
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Activity activity, ConsentInformation consentInformation, IComCallback iComCallback) {
        UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity, new b0(this, consentInformation, activity, iComCallback));
    }

    public static void m(Context context, IComCallback iComCallback, c0 c0Var) {
        if (!c0Var.e.getAndSet(true)) {
            MobileAds.initialize(context, new s(c0Var, System.currentTimeMillis(), iComCallback));
        } else {
            AdLog.i("Admob utils has success");
            c0Var.p(true, "", iComCallback);
        }
    }

    public final void k(Activity activity, IComCallback iComCallback) {
        try {
            ConsentRequestParameters consentRequestParametersBuild = new ConsentRequestParameters.Builder().build();
            ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
            consentInformation.requestConsentInfoUpdate(activity, consentRequestParametersBuild, new z(this, activity, consentInformation, iComCallback), new a0(this, iComCallback));
            if (consentInformation.canRequestAds()) {
                if (this.e.getAndSet(true)) {
                    AdLog.i("Admob utils has success");
                    p(true, "", iComCallback);
                } else {
                    MobileAds.initialize(activity, new s(this, System.currentTimeMillis(), iComCallback));
                }
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            if (iComCallback != null) {
                iComCallback.onFailed(-1, e.getMessage());
            }
        }
    }
}
