package com.bytedance.sdk.openadsdk.component.lEW;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO implements com.bytedance.sdk.openadsdk.core.MY.IlO.InterfaceC0019IlO {
    private boolean Cc = false;
    private oeT EO;
    private Context IlO;
    private FrameLayout MY;
    private MY tV;

    public void IlO(FrameLayout frameLayout, oeT oet) {
        this.MY = frameLayout;
        this.EO = oet;
        this.tV = new MY(this.IlO, frameLayout, oet);
    }

    public boolean Bc() {
        MY my = this.tV;
        return my != null && my.hp();
    }

    public boolean Cc() {
        MY my = this.tV;
        return (my == null || my.NV() == null || !this.tV.NV().vCE()) ? false : true;
    }

    public boolean EO() {
        return this.Cc;
    }

    public void EV() {
        MY my = this.tV;
        if (my != null) {
            my.MY();
        }
    }

    public MY MY() {
        return this.tV;
    }

    public void NV() {
        MY my = this.tV;
        if (my == null) {
            return;
        }
        my.EO();
        this.tV = null;
    }

    public long bWL() {
        MY my = this.tV;
        if (my != null) {
            return my.vCE();
        }
        return 0L;
    }

    public long ea() {
        MY my = this.tV;
        if (my != null) {
            return my.lEW() + this.tV.vCE();
        }
        return 0L;
    }

    public long hp() {
        MY my = this.tV;
        if (my != null) {
            return my.Cc();
        }
        return 0L;
    }

    public void rp() {
        MY my = this.tV;
        if (my == null) {
            return;
        }
        this.IlO = null;
        my.EO();
        this.tV = null;
    }

    public boolean tV() {
        MY my = this.tV;
        return (my == null || my.NV() == null || !this.tV.NV().MY()) ? false : true;
    }

    public boolean vCE() {
        MY my = this.tV;
        return (my == null || my.NV() == null || !this.tV.NV().Bc()) ? false : true;
    }

    public EO(Context context) {
        this.IlO = context.getApplicationContext();
    }

    public void DmF() {
        try {
            if (vCE()) {
                EV();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.IlO.InterfaceC0019IlO
    public long getVideoProgress() {
        return hp();
    }

    public void lEW() {
        try {
            if (Cc()) {
                this.tV.IlO();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenVideoManager", new Object[]{"open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage()});
        }
    }

    public boolean IlO() {
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(0).MY(), this.EO);
        myIlO.MY(this.EO.ED());
        myIlO.MY(this.MY.getWidth());
        myIlO.EO(this.MY.getHeight());
        myIlO.EO(this.EO.KT());
        myIlO.IlO(0L);
        myIlO.IlO(true);
        return this.tV.IlO(myIlO);
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO ilO) {
        MY my = this.tV;
        if (my != null) {
            my.IlO(ilO);
        }
    }

    public boolean IlO(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.IlO ilO, oeT oet) {
        IlO(frameLayout, oet);
        IlO(ilO);
        try {
            return IlO();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenVideoManager", new Object[]{"open_ad", "ttAppOpenAd playVideo error: " + th.getMessage()});
            return false;
        }
    }

    public boolean IlO(float f) {
        try {
            MY my = this.tV;
            if (my != null) {
                return my.IlO(f);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenVideoManager", new Object[]{"open_ad", "setPlaybackSpeed error: " + th.getMessage()});
        }
        return false;
    }

    public void IlO(int i) {
        if (this.tV != null) {
            ea.IlO ilO = new ea.IlO();
            ilO.MY(hp());
            ilO.tV(ea());
            ilO.EO(bWL());
            ilO.EO(i);
            ilO.tV(this.tV.Bc());
            ilO.IlO(this.tV.zPa());
            this.tV.IlO(ilO);
        }
    }
}
