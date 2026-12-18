package c;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.utils.Logger;
import com.yk.e.I1I;
import com.yk.e.activity.RewardVideoActivity;
import com.yk.e.activity.RewardWebActivity;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.object.SendLoader;
import com.yk.e.pl.OktVideoView;
import com.yk.e.pl.PreloadManager;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.Constant;
import com.yk.e.util.IDUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class v extends s {
    public MainRewardVideoAdCallBack A;
    public Activity B;
    public int C;
    public boolean D = false;
    public boolean E = false;
    public AdPlayer F;
    public View G;
    public OktVideoView H;
    public String I;

    /* JADX INFO: compiled from: MainRewardVideo.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MainRewardVideoAdCallBack mainRewardVideoAdCallBack = v.this.A;
            if (mainRewardVideoAdCallBack != null) {
                mainRewardVideoAdCallBack.onAdClick();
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

    @Override // j.f
    public final boolean C() {
        return false;
    }

    @Override // j.f
    public final void K() {
        p(aj.l.w(((j.d) this).i.webPrice));
        MainRewardVideoAdCallBack mainRewardVideoAdCallBack = this.A;
        if (mainRewardVideoAdCallBack != null) {
            mainRewardVideoAdCallBack.onAdVideoCache();
        }
        System.currentTimeMillis();
        MainPreloadService.IL1Iii(this.B);
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.B = activity;
        this.C = i;
        this.A = aVar;
        this.I = a();
        try {
            if (StringUtil.isAppInstalled(this.B, ((j.d) this).i.packageName)) {
                x();
            } else if (TextUtils.isEmpty(((j.d) this).i.videoUrl)) {
                MainRewardVideoAdCallBack mainRewardVideoAdCallBack = this.A;
                if (mainRewardVideoAdCallBack != null) {
                    mainRewardVideoAdCallBack.onAdVideoCache();
                }
            } else {
                PreloadManager.getInstance(this.B.getApplicationContext()).addPlayLoadTask(((j.d) this).i.videoUrl, (int) System.currentTimeMillis(), false, new q(this));
                new Handler().postDelayed(new r(this), 60000L);
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainRewardView loadAd error, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.e(sbIL1Iii.toString(), e);
            v(e);
        }
    }

    @Override // c.s
    public final void M() {
        try {
            Class cls = !TextUtils.isEmpty(((j.d) this).i.videoUrl) ? RewardVideoActivity.class : RewardWebActivity.class;
            SendLoader sendLoader = new SendLoader(((j.d) this).i, ((j.d) this).e, this.C, this.A);
            sendLoader.setAdPlayer(this.F);
            sendLoader.setOktVideoView(this.H);
            sendLoader.setRootView(this.G);
            Constant.rewardVideoAdMap.put(((j.d) this).i.adID, sendLoader);
            Intent intent = new Intent(this.B, (Class<?>) cls);
            intent.putExtra("adID", ((j.d) this).i.adID);
            intent.putExtra("videoWebUrl", this.I);
            intent.setFlags(268435456);
            AdLog.d("put mainParams.adID " + ((j.d) this).i.adID);
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.B, intent);
            w(new a());
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            v(e);
        }
    }

    public static void O(v vVar, Activity activity) {
        vVar.getClass();
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_reward_view"), (ViewGroup) null);
        vVar.G = viewInflate;
        vVar.H = (OktVideoView) viewInflate.findViewById(IDUtil.getViewID(activity, "player"));
        AdPlayer adPlayer = new AdPlayer();
        vVar.F = adPlayer;
        adPlayer.init(vVar.B.getApplicationContext(), vVar.H, ((j.d) vVar).i.videoUrl);
        vVar.F.setIPreparedCallback(new b(vVar));
        vVar.F.play(vVar.B.getApplicationContext(), ((j.d) vVar).i.videoUrl, false);
        vVar.F.hasVoice();
    }
}
