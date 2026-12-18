package b;

import android.view.View;
import com.yk.e.activity.RewardWebActivity;

/* JADX INFO: compiled from: RewardWebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class n implements View.OnClickListener {
    public final /* synthetic */ RewardWebActivity a;

    public n(RewardWebActivity rewardWebActivity) {
        this.a = rewardWebActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RewardWebActivity rewardWebActivity = this.a;
        rewardWebActivity.Ll丨1.onAdClose();
        rewardWebActivity.finish();
    }
}
