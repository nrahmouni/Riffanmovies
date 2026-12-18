package b;

import com.yk.e.activity.BaseVideoActivity;
import com.yk.e.activity.RewardVideoActivity;
import com.yk.e.object.AdSdkStateCode;
import com.yk.e.pl.BaseAdPlayer;

/* JADX INFO: compiled from: BaseVideoActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class p implements BaseAdPlayer.IPlayerCallback {
    public final /* synthetic */ BaseVideoActivity a;

    public final void onStartPlay() {
    }

    public p(RewardVideoActivity rewardVideoActivity) {
        this.a = rewardVideoActivity;
    }

    public final void onPlayComplete() {
        this.a.ILil();
    }

    public final void onPlayFailed(String str) {
        this.a.finish();
        BaseVideoActivity baseVideoActivity = this.a;
        baseVideoActivity.I1I.onAdFail(AdSdkStateCode.MAIN_RENDER_FAILED, baseVideoActivity.IL1Iii("main_ad_render_fail"));
    }
}
