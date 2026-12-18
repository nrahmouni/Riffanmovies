package com.wangxiong.sdk.view;

import android.app.Activity;
import com.wangxiong.sdk.callBack.RewardVideoAdCallBack;
import com.yk.e.view.MainRewardVideoLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class RewardVideoLoader extends MainRewardVideoLoader {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    public RewardVideoLoader(Activity activity, String str, RewardVideoAdCallBack rewardVideoAdCallBack) {
        super(activity, str, rewardVideoAdCallBack);
    }

    @Override // com.yk.e.view.MainRewardVideoLoader
    public void loadAd() {
        super.loadAd();
    }

    @Override // com.yk.e.view.MainRewardVideoLoader
    public void setExtraMsg(String str) {
        super.setExtraMsg(str);
    }

    @Override // com.yk.e.view.MainRewardVideoLoader
    public void setOrientation(int i2) {
        super.setOrientation(i2);
    }

    @Override // com.yk.e.view.MainRewardVideoLoader
    public void setUserID(String str) {
        super.setUserID(str);
    }

    @Override // com.yk.e.view.MainRewardVideoLoader
    public void showAd() {
        super.showAd();
    }
}
