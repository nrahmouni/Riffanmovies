package aj;

import android.app.Activity;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import com.yk.e.I1I;
import com.yk.e.MainSDK;
import com.yk.e.activity.WebActivity;
import com.yk.e.object.MainParams;
import com.yk.e.object.SendLoader;
import com.yk.e.util.AdLog;
import com.yk.e.util.Constant;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.DownloadManager;
import com.yk.e.util.StringUtil;
import java.util.Locale;

/* JADX INFO: compiled from: AdUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h {
    public static h b;
    public long a = 0L;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void b(Activity activity, int i, MainParams mainParams, String str) {
        c(activity, i, mainParams, str, false);
    }

    public static h a() {
        if (b == null) {
            b = new h();
        }
        return b;
    }

    public static void d(Activity activity, MainParams mainParams, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) WebActivity.class);
        Constant.appDetailAdMap.put(mainParams.adID, new SendLoader(mainParams, str2));
        intent.putExtra("adID", mainParams.adID);
        intent.putExtra("url", str);
        intent.setFlags(268435456);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
    }

    public final void c(Activity activity, int i, MainParams mainParams, String str, boolean z) {
        if (mainParams == null) {
            AdLog.i("点击事件无效，mainParams为空！");
            return;
        }
        if (System.currentTimeMillis() - this.a < 1500) {
            AdLog.i("频繁点击，请稍候！");
            return;
        }
        this.a = System.currentTimeMillis();
        try {
            int i2 = mainParams.type;
            if (i2 == 0) {
                d(activity, mainParams, mainParams.clickUrl, str);
                return;
            }
            if (i2 == 1) {
                if (z) {
                    new DownloadManager().start(activity, mainParams.webUrl);
                    return;
                } else {
                    new DownloadManager().page(activity, mainParams, str);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            boolean zGotoProtocol = false;
            if (!mainParams.isUserWebUrl) {
                zGotoProtocol = StringUtil.gotoProtocol(activity, mainParams.clickUrl);
            }
            if (zGotoProtocol) {
                i.d dVar = new i.d();
                dVar.a = str;
                dVar.b = i;
                dVar.c = mainParams.adID;
                dVar.f = 7;
                MainSDK.getInstance().statAd(dVar);
                return;
            }
            if (!".apk".equals(l.p(mainParams.webUrl).toLowerCase(Locale.ROOT))) {
                CoreUtils.openBrowser(activity, mainParams.webUrl);
            } else if (z) {
                new DownloadManager().start(activity, mainParams.webUrl);
            } else {
                new DownloadManager().get(activity, mainParams, str, mainParams.webUrl);
            }
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("mainAdClick error, msg = "), e);
        }
    }
}
