package b;

import com.yk.e.activity.RewardWebActivity;
import java.util.TimerTask;

/* JADX INFO: compiled from: RewardWebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class o extends TimerTask {
    public final /* synthetic */ RewardWebActivity a;

    public o(RewardWebActivity rewardWebActivity) {
        this.a = rewardWebActivity;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.iIi1.sendEmptyMessage(1);
    }
}
