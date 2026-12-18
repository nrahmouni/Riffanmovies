package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.webkit.WebSettings;
import io.bidmachine.util.DeviceUtils;
import io.bidmachine.util.UiUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: UserAgentManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class UserAgentManager {
    private static final String SYSTEM_HTTP_AGENT;
    private static final String SYSTEM_PROPERTY_HTTP_AGENT = "http.agent";
    private static final AtomicBoolean WEB_USER_AGENT_PROCESSED;
    private static final AtomicBoolean WEB_USER_AGENT_UPDATED;
    private static Context applicationContext;
    private static String generatedUserAgent;
    public static String webUserAgent;
    public static final UserAgentManager INSTANCE = new UserAgentManager();
    private static final long DEFAULT_EXPIRATION_MS = TimeUnit.DAYS.toMillis(14L);

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static final class ApplovinUserAgentSource extends SharedPreferenceUserAgentSource {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplovinUserAgentSource(Context context) {
            super(context, "com.applovin.sdk.shared", "com.applovin.sdk.user_agent");
            wh.p.g(context, "context");
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static final class BidMachineUserAgentSource implements UserAgentSource, Runnable {
        private final Context applicationContext;
        private final long expirationMs;

        public BidMachineUserAgentSource(Context context, long j) {
            wh.p.g(context, "context");
            this.expirationMs = j;
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "context.applicationContext");
            this.applicationContext = applicationContext;
        }

        @Override // io.bidmachine.UserAgentManager.UserAgentSource
        public String get() {
            return o2.getValidUserAgent(this.applicationContext);
        }

        public final long getExpirationMs() {
            return this.expirationMs;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UserAgentManager userAgentManager = UserAgentManager.INSTANCE;
                String defaultUserAgent = WebSettings.getDefaultUserAgent(this.applicationContext);
                if (defaultUserAgent != null) {
                    wh.p.f(defaultUserAgent, "getDefaultUserAgent(applicationContext)");
                    o2.setValidUserAgent(this.applicationContext, defaultUserAgent, calculateExpirationMs());
                } else {
                    defaultUserAgent = null;
                }
                UserAgentManager.webUserAgent = defaultUserAgent;
                ih.s sVar = ih.s.a;
            } catch (Throwable unused) {
            }
        }

        public final long calculateExpirationMs() {
            return System.currentTimeMillis() + this.expirationMs;
        }

        public final void checkAndUpdate() {
            boolean z;
            String str = get();
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                UiUtils.onUiThread(this);
            }
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static final class FacebookUserAgentSource extends SharedPreferenceUserAgentSource {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacebookUserAgentSource(Context context) {
            super(context, "com.facebook.ads.internal.ua", "user_agent");
            wh.p.g(context, "context");
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static final class GeneratedUserAgentSource implements UserAgentSource {
        private final Context applicationContext;

        public GeneratedUserAgentSource(Context context) {
            wh.p.g(context, "context");
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "context.applicationContext");
            this.applicationContext = applicationContext;
        }

        private final void appendChromeToUserAgent(PackageManager packageManager, StringBuilder sb) {
            String[] strArr = {"com.android.chrome", "com.google.android.webview", "com.android.webview"};
            for (int i = 0; i < 3; i++) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(strArr[i], 0);
                    sb.append(" Chrome/");
                    sb.append(packageInfo.versionName);
                    return;
                } catch (Throwable unused) {
                }
            }
        }

        private final String create(Context context) {
            try {
                StringBuilder sb = new StringBuilder("Mozilla/5.0");
                sb.append(" (Linux; Android ");
                sb.append(DeviceUtils.getOsVersion());
                sb.append("; ");
                sb.append(DeviceUtils.getModel());
                sb.append(" Build/");
                sb.append(DeviceUtils.getBuildId());
                sb.append("; wv)");
                sb.append(" AppleWebKit/537.36 (KHTML, like Gecko)");
                sb.append(" Version/4.0");
                PackageManager packageManager = context.getPackageManager();
                wh.p.f(packageManager, "packageManager");
                wh.p.f(sb, "userAgentBuilder");
                appendChromeToUserAgent(packageManager, sb);
                appendMobileToUserAgent(context, packageManager, sb);
                String string = sb.toString();
                wh.p.f(string, "userAgentBuilder.toString()");
                return string;
            } catch (Throwable unused) {
                return "";
            }
        }

        @Override // io.bidmachine.UserAgentManager.UserAgentSource
        public String get() {
            return create(this.applicationContext);
        }

        private final void appendMobileToUserAgent(Context context, PackageManager packageManager, StringBuilder sb) {
            String string;
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                sb.append(" Mobile");
                sb.append(" ");
                int i = applicationInfo.labelRes;
                if (i == 0) {
                    string = applicationInfo.nonLocalizedLabel.toString();
                } else {
                    string = context.getString(i);
                    wh.p.f(string, "{\n                      …                        }");
                }
                sb.append(string);
                sb.append("/");
                sb.append(packageInfo.versionName);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static final class IronSourceUserAgentSource extends SharedPreferenceUserAgentSource {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IronSourceUserAgentSource(Context context) {
            super(context, "Mediation_Shared_Preferences", "browser_user_agent");
            wh.p.g(context, "context");
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public static class SharedPreferenceUserAgentSource implements UserAgentSource {
        private final Context applicationContext;
        private final String field;
        private final String name;
        private SharedPreferences sharedPreferences;

        @Override // io.bidmachine.UserAgentManager.UserAgentSource
        public String get() {
            try {
                if (this.sharedPreferences == null) {
                    this.sharedPreferences = this.applicationContext.getSharedPreferences(this.name, 0);
                }
                SharedPreferences sharedPreferences = this.sharedPreferences;
                if (sharedPreferences != null) {
                    return sharedPreferences.getString(this.field, null);
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        public SharedPreferenceUserAgentSource(Context context, String str, String str2) {
            wh.p.g(context, "context");
            wh.p.g(str, "name");
            wh.p.g(str2, "field");
            this.name = str;
            this.field = str2;
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "context.applicationContext");
            this.applicationContext = applicationContext;
        }
    }

    /* JADX INFO: compiled from: UserAgentManager.kt */
    public interface UserAgentSource {
        String get();
    }

    private UserAgentManager() {
    }

    public static final String getUserAgent() {
        return getUserAgent(applicationContext);
    }

    static {
        String property;
        try {
            property = System.getProperty(SYSTEM_PROPERTY_HTTP_AGENT);
        } catch (Throwable unused) {
            property = null;
        }
        SYSTEM_HTTP_AGENT = property;
        WEB_USER_AGENT_PROCESSED = new AtomicBoolean(false);
        WEB_USER_AGENT_UPDATED = new AtomicBoolean(false);
    }

    public static final void clear() {
        WEB_USER_AGENT_PROCESSED.set(false);
        webUserAgent = null;
        generatedUserAgent = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025 */
    /* JADX WARN: Code duplicated, block: B:32:0x004c */
    public static final String getUserAgent(Context context) {
        boolean z;
        boolean z2;
        if (context == null) {
            context = applicationContext;
        }
        if (webUserAgent == null && context != null) {
            webUserAgent = INSTANCE.findWebUserAgent$bidmachine_android_sdk_bi_3_3_0(context);
        }
        String str = webUserAgent;
        if (str == null) {
            z = false;
        } else {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return webUserAgent;
        }
        if (generatedUserAgent == null && context != null) {
            generatedUserAgent = new GeneratedUserAgentSource(context).get();
        }
        String str2 = generatedUserAgent;
        if (str2 != null) {
            z2 = str2.length() > 0;
        }
        return z2 ? generatedUserAgent : SYSTEM_HTTP_AGENT;
    }

    public static final void initialize(Context context) {
        wh.p.g(context, "context");
        applicationContext = context.getApplicationContext();
        INSTANCE.findWebUserAgent$bidmachine_android_sdk_bi_3_3_0(context);
    }

    public static final void updateWebViewUserAgent() {
        Context context;
        if (WEB_USER_AGENT_UPDATED.compareAndSet(false, true) && (context = applicationContext) != null) {
            try {
                new BidMachineUserAgentSource(context, DEFAULT_EXPIRATION_MS).checkAndUpdate();
                ih.s sVar = ih.s.a;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c */
    /* JADX WARN: Code duplicated, block: B:25:0x0048 */
    /* JADX WARN: Code duplicated, block: B:36:0x0064 */
    public final String findWebUserAgent$bidmachine_android_sdk_bi_3_3_0(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        wh.p.g(context, "context");
        boolean z4 = false;
        if (!WEB_USER_AGENT_PROCESSED.compareAndSet(false, true)) {
            return webUserAgent;
        }
        String str = new BidMachineUserAgentSource(context, DEFAULT_EXPIRATION_MS).get();
        if (str == null) {
            z = false;
        } else {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return str;
        }
        String str2 = new ApplovinUserAgentSource(context).get();
        if (str2 == null) {
            z2 = false;
        } else {
            if (str2.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            return str2;
        }
        String str3 = new IronSourceUserAgentSource(context).get();
        if (str3 == null) {
            z3 = false;
        } else {
            if (str3.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            return str3;
        }
        String str4 = new FacebookUserAgentSource(context).get();
        if (str4 != null) {
            if (str4.length() > 0) {
                z4 = true;
            }
        }
        if (z4) {
            return str4;
        }
        updateWebViewUserAgent();
        return webUserAgent;
    }
}
