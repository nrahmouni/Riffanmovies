package yc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.utils.Logger;
import com.yk.e.I1I;
import com.yk.e.activity.MainInterstitialActivity;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.object.SendLoader;
import com.yk.e.pl.OktVideoView;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.pl.PreloadManager;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c0 extends u {
    public Activity B;
    public MainInterstitialAdCallBack C;
    public int D = 0;
    public AdPlayer E;
    public View F;
    public OktVideoView G;

    /* JADX INFO: compiled from: MainInterstitial.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainInterstitialAdCallBack mainInterstitialAdCallBack = c0.this.C;
            if (mainInterstitialAdCallBack != null) {
                mainInterstitialAdCallBack.onAdClick();
            }
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void K() {
        if (this.C == null) {
            h("adCallBack 为空！");
            return;
        }
        p(aj.l.w(((j.d) this).i.webPrice));
        this.C.onAdLoaded();
        MainPreloadService.IL1Iii(this.B);
    }

    @Override // yc.u
    @SuppressLint({"JavascriptInterface"})
    public final void L(Activity activity, j.p.a aVar) {
        this.B = activity;
        this.C = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
                return;
            }
            if (TextUtils.isEmpty(((j.d) this).i.videoUrl)) {
                new PreloadDownloadHandler().start(activity, ((j.d) this).i.imgUrl, String.valueOf(System.currentTimeMillis()), new b(this, activity));
            } else {
                PreloadManager.getInstance(activity.getApplicationContext()).addPlayLoadTask(((j.d) this).i.videoUrl, (int) System.currentTimeMillis(), false, new x(this, activity));
                new Handler().postDelayed(new s(this), 60000L);
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainInterstitial loadAd error, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.e(sbIL1Iii.toString(), e);
            v(e);
        }
    }

    @Override // yc.u
    public final void N() {
        SendLoader sendLoader;
        try {
            Activity activity = this.B;
            if (activity != null && !activity.isFinishing()) {
                boolean z = true;
                if (TextUtils.isEmpty(((j.d) this).i.videoUrl)) {
                    sendLoader = new SendLoader(((j.d) this).i, ((j.d) this).e, 1, this.C);
                } else {
                    sendLoader = new SendLoader(((j.d) this).i, ((j.d) this).e, 1, this.C);
                    sendLoader.setAdPlayer(this.E);
                    sendLoader.setOktVideoView(this.G);
                    sendLoader.setRootView(this.F);
                }
                Constant.interstitialVideoAdMap.put(((j.d) this).i.adID, sendLoader);
                Intent intent = new Intent();
                intent.setClass(this.B, MainInterstitialActivity.class);
                intent.putExtra("adID", ((j.d) this).i.adID);
                intent.putExtra("adType", ((j.d) this).h);
                if (((j.d) this).i.forceClick != 1) {
                    z = false;
                }
                intent.putExtra("forceClick", z);
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.B, intent);
                w(new a());
                return;
            }
            m("Ad activity is finish!");
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    public static void Q(c0 c0Var, Activity activity) {
        c0Var.getClass();
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_interstitial_view"), (ViewGroup) null);
        c0Var.F = viewInflate;
        c0Var.G = (OktVideoView) viewInflate.findViewById(IDUtil.getViewID(activity, "player"));
        AdPlayer adPlayer = new AdPlayer();
        c0Var.E = adPlayer;
        adPlayer.init(activity.getApplicationContext(), c0Var.G, ((j.d) c0Var).i.videoUrl);
        c0Var.E.setIPreparedCallback(new t(c0Var));
        c0Var.E.play(activity.getApplicationContext(), ((j.d) c0Var).i.videoUrl, !"1".equals(((j.d) c0Var).i.playable));
        if (c0Var.A) {
            c0Var.E.hasVoice();
        } else {
            c0Var.E.noVoice();
        }
    }
}
