package com.yk.e.activity;

import android.view.View;
import com.yk.e.util.AdPlayer;

/* JADX INFO: compiled from: BaseVideoActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class IL1Iii implements View.OnClickListener {
    public final /* synthetic */ BaseVideoActivity IL1Iii;

    public IL1Iii(RewardVideoActivity rewardVideoActivity) {
        this.IL1Iii = rewardVideoActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseVideoActivity baseVideoActivity = this.IL1Iii;
        boolean z = !baseVideoActivity.I丨L;
        baseVideoActivity.I丨L = z;
        if (z) {
            baseVideoActivity.丨il.setImageResource(baseVideoActivity.getDrawable("main_ico_voice"));
            AdPlayer adPlayer = this.IL1Iii.baseAdPlayer;
            if (adPlayer != null) {
                adPlayer.hasVoice();
                return;
            }
            return;
        }
        baseVideoActivity.丨il.setImageResource(baseVideoActivity.getDrawable("main_ico_no_voice"));
        AdPlayer adPlayer2 = this.IL1Iii.baseAdPlayer;
        if (adPlayer2 != null) {
            adPlayer2.noVoice();
        }
    }
}
