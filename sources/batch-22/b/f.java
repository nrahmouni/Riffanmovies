package b;

import android.view.View;
import com.yk.e.activity.BaseVideoActivity;
import com.yk.e.activity.RewardVideoActivity;
import com.yk.e.util.AdPlayer;

/* JADX INFO: compiled from: BaseVideoActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f implements View.OnClickListener {
    public final /* synthetic */ BaseVideoActivity a;

    public f(RewardVideoActivity rewardVideoActivity) {
        this.a = rewardVideoActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseVideoActivity.ILil(this.a);
        this.a.showDetail(true);
        AdPlayer adPlayer = this.a.baseAdPlayer;
        if (adPlayer != null) {
            adPlayer.stop();
        }
    }
}
