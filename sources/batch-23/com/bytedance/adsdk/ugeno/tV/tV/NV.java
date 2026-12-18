package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class NV extends IlO implements com.bytedance.adsdk.ugeno.Bc.DmF.IlO {
    private int EV;
    private Handler rp;

    public boolean IlO(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.EV = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("delay"), 500);
        return IlO(((IlO) this).MY, motionEvent);
    }

    public NV(Context context) {
        super(context);
        this.EV = 500;
        this.rp = new com.bytedance.adsdk.ugeno.Bc.DmF(Looper.getMainLooper(), this);
    }

    private boolean IlO(com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.rp.sendEmptyMessageDelayed(1101, this.EV);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.rp.removeMessages(1101);
        return false;
    }

    public void IlO(Message message) {
        if (message.what != 1101) {
            return;
        }
        com.bytedance.adsdk.ugeno.tV.EV ev = ((IlO) this).IlO;
        if (ev != null) {
            ev.IlO(((IlO) this).MY, ((IlO) this).vCE, ((IlO) this).EO.MY());
        }
        Handler handler = this.rp;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
