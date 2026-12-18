package com.mbridge.msdk.splash.request;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;

/* JADX INFO: compiled from: SplashLoadResponseHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class b extends d {
    private int d;

    public abstract void a(CampaignUnit campaignUnit, int i);

    public void a(List<Frame> list) {
    }

    public void a(List<g> list, CampaignUnit campaignUnit) {
        a(campaignUnit, this.d);
    }

    public abstract void b(int i, String str);

    public void a(int i, String str) {
        b(i, str);
    }

    public b(int i) {
        this.d = i;
    }
}
