package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class lEW extends IlO implements com.bytedance.adsdk.ugeno.Bc.DmF.IlO {
    private int EV;
    private int bWL;
    private Handler hp;
    private int rp;

    public boolean IlO(Object... objArr) {
        Map map = ((IlO) this).Cc;
        if (map != null) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) map.get("loop"), 0);
            this.EV = iIlO;
            if (iIlO <= 0) {
                this.bWL = -1;
            } else {
                this.bWL = iIlO;
            }
            this.rp = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("duration"), 0);
        }
        this.hp.sendEmptyMessageDelayed(1001, this.rp);
        return true;
    }

    public lEW(Context context) {
        super(context);
        this.rp = 0;
        this.hp = new com.bytedance.adsdk.ugeno.Bc.DmF(Looper.getMainLooper(), this);
        this.bWL = 0;
    }

    public void IlO(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.bWL);
        ((IlO) this).IlO.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
        int i3 = this.bWL + (-1);
        this.bWL = i3;
        if (i3 < 0 && (i2 = this.rp) != 0) {
            this.hp.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.rp) != 0) {
            this.hp.sendEmptyMessageDelayed(1001, i);
        } else {
            this.hp.removeMessages(1001);
        }
    }
}
