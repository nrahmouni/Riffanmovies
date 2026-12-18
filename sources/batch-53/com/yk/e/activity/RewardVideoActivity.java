package com.yk.e.activity;

import aj.h;
import android.os.Bundle;
import android.view.View;
import com.yk.e.callBack.MainVideoAdCallBack;
import com.yk.e.object.SendLoader;
import com.yk.e.pl.OktVideoView;
import com.yk.e.util.AdLog;
import com.yk.e.util.AdPlayer;
import com.yk.e.util.Constant;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class RewardVideoActivity extends BaseVideoActivity {
    public final void IL1Iii() {
        h.a().c(this, 3, ((BaseVideoActivity) this).丨lL, ((BaseVideoActivity) this).ILil.adPlcID, true);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView("main_activity_reward_video");
        try {
            String stringExtra = getIntent().getStringExtra("adID");
            ((BaseVideoActivity) this).iIlLiL = stringExtra;
            SendLoader sendLoader = (SendLoader) Constant.rewardVideoAdMap.get(stringExtra);
            ((BaseVideoActivity) this).ILil = sendLoader;
            if (sendLoader == null) {
                finish();
                AdLog.e("mainSendLoader is empty, adID" + ((BaseVideoActivity) this).iIlLiL);
                return;
            }
            Constant.rewardVideoAdMap.remove(((BaseVideoActivity) this).iIlLiL);
            SendLoader sendLoader2 = ((BaseVideoActivity) this).ILil;
            ((BaseVideoActivity) this).丨lL = sendLoader2.mainParams;
            ((BaseVideoActivity) this).I1I = (MainVideoAdCallBack) sendLoader2.mainAdCallBack;
            OktVideoView oktVideoView = sendLoader2.getOktVideoView();
            AdPlayer adPlayer = ((BaseVideoActivity) this).ILil.getAdPlayer();
            View rootView = ((BaseVideoActivity) this).ILil.getRootView();
            int i = ((BaseVideoActivity) this).ILil.orientation;
            ((BaseVideoActivity) this).I11L = i;
            if (i == 1) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(0);
            }
            IL1Iii(adPlayer, rootView, oktVideoView);
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
    }
}
