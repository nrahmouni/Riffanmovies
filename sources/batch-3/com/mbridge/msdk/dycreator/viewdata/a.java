package com.mbridge.msdk.dycreator.viewdata;

import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: compiled from: MBRewardData.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements com.mbridge.msdk.dycreator.viewdata.base.a {
    private DyOption a;
    private CampaignEx b;

    public CampaignEx getBindData() {
        return this.b;
    }

    public DyOption getEffectData() {
        return this.a;
    }

    public a(DyOption dyOption) {
        this.a = dyOption;
        this.b = dyOption.getCampaignEx();
    }
}
