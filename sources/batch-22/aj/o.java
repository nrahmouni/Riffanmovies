package aj;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinTermsAndPrivacyPolicyFlowSettings;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.UsLocalSaveHelper;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: ApplovinSdkUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class o {
    public static volatile o d;
    public ConcurrentLinkedQueue<Runnable> a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2b = false;
    public long c = 0L;

    /* JADX INFO: compiled from: ApplovinSdkUtil.java */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f3b;
        public final /* synthetic */ IComCallback c;

        /* JADX INFO: renamed from: aj.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ApplovinSdkUtil.java */
        public class C0000a implements AppLovinSdk.SdkInitializationListener {
            public final /* synthetic */ long a;

            public C0000a(long j) {
                this.a = j;
            }

            public final void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                AdLog.i("Applovin SDK is initialized");
                if (o.this.c == 0) {
                    o.this.c = System.currentTimeMillis() - this.a;
                    ILil.I丨iL.put("applovin", Long.valueOf(o.this.c));
                    AdLog.i("applovin init time = " + o.this.c + "ms");
                }
                a.this.a();
            }
        }

        public final void a() {
            try {
                IComCallback iComCallback = this.c;
                if (iComCallback != null) {
                    iComCallback.onSuccess();
                }
            } catch (Exception e) {
                AdLog.e(e.getMessage(), e);
                this.c.onFailed(-1, e.getMessage());
            } finally {
                o.this.f2b = false;
                if (!o.this.a.isEmpty()) {
                    ((Runnable) o.this.a.poll()).run();
                }
            }
        }

        public a(Context context, String str, IComCallback iComCallback) {
            this.a = context;
            this.f3b = str;
            this.c = iComCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o.this.f2b = true;
            if (AppLovinSdk.getInstance(this.a).isInitialized()) {
                AdLog.i("Applovin has success");
                a();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AppLovinSdk.getInstance(this.a).getSettings().setVerboseLogging(Constant.debugFlag);
            AppLovinSdk.getInstance(this.a).getSettings().setCreativeDebuggerEnabled(true);
            if (d0.a().c("max_user_geography")) {
                o.b(o.this, this.a).setDebugUserGeography(AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR);
            }
            if (d0.a().c("max_mediation_debug")) {
                AppLovinSdk.getInstance(this.a).showMediationDebugger();
            }
            AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfigurationBuild = AppLovinSdkInitializationConfiguration.builder(this.f3b, this.a).setMediationProvider(AppLovinMediationProvider.MAX).build();
            if (UsLocalSaveHelper.getInstance().isStartCmp()) {
                AdLog.i("start cmp for max");
                AppLovinSdkSettings settings = AppLovinSdk.getInstance(this.a).getSettings();
                settings.getTermsAndPrivacyPolicyFlowSettings().setEnabled(true);
                settings.getTermsAndPrivacyPolicyFlowSettings().setPrivacyPolicyUri(Uri.parse(Constant.privacyPolicyUri));
            }
            AppLovinSdk.getInstance(this.a).initialize(appLovinSdkInitializationConfigurationBuild, new C0000a(jCurrentTimeMillis));
        }
    }

    public final synchronized void e(Context context, IComCallback iComCallback) {
        try {
            AdLog.i("Applovin initSdk");
            String strO = l.o(context);
            if (TextUtils.isEmpty(strO)) {
                iComCallback.onFailed(-1, "Max sdk init failed, sdk key is empty");
                return;
            }
            this.a.offer(new a(context, strO, iComCallback));
            if (!this.f2b) {
                this.a.poll().run();
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("init max sdk failed, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.ad(sbIL1Iii.toString());
            AdLog.e(e.getMessage(), e);
            iComCallback.onFailed(-1, e.getMessage());
        }
    }

    public static AppLovinTermsAndPrivacyPolicyFlowSettings b(o oVar, Context context) {
        oVar.getClass();
        return AppLovinSdk.getInstance(context).getSettings().getTermsAndPrivacyPolicyFlowSettings();
    }
}
