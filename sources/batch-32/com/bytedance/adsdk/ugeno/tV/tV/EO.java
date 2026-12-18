package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO extends IlO {
    private float EV;
    private String bWL;
    private int hp;
    private float rp;

    public boolean IlO(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map map = ((IlO) this).Cc;
        if (map != null) {
            this.bWL = TextUtils.isEmpty((CharSequence) map.get("direction")) ? "all" : (String) ((IlO) this).Cc.get("direction");
            this.hp = com.bytedance.adsdk.ugeno.Bc.EO.IlO((String) ((IlO) this).Cc.get("distance"), 0);
        }
        return IlO(((IlO) this).MY, (MotionEvent) objArr[0]);
    }

    public EO(Context context) {
        super(context);
        this.hp = 0;
        this.bWL = "up";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private boolean IlO(com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.tV.EV ev;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.EV = motionEvent.getX();
            this.rp = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.hp == 0 && (ev = ((IlO) this).IlO) != null) {
                ev.IlO(eo, ((IlO) this).vCE, ((IlO) this).EO.MY());
                return true;
            }
            int iMY = com.bytedance.adsdk.ugeno.Bc.lEW.MY(((IlO) this).NV, x - this.EV);
            int iMY2 = com.bytedance.adsdk.ugeno.Bc.lEW.MY(((IlO) this).NV, y - this.rp);
            String str = this.bWL;
            byte b = -1;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals("up")) {
                        b = 0;
                    }
                    break;
                case 96673:
                    if (str.equals("all")) {
                        b = 4;
                    }
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        b = 1;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        b = 2;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        b = 3;
                    }
                    break;
            }
            if (b == 0) {
                iMY = -iMY2;
            } else if (b == 1) {
                iMY = iMY2;
            } else if (b == 2) {
                iMY = -iMY;
            } else if (b != 3) {
                iMY = (int) Math.abs(Math.sqrt(Math.pow(iMY, 2.0d) + Math.pow(iMY2, 2.0d)));
            }
            if (iMY < this.hp) {
                return false;
            }
            com.bytedance.adsdk.ugeno.tV.EV ev2 = ((IlO) this).IlO;
            if (ev2 != null) {
                this.EV = 0.0f;
                this.rp = 0.0f;
                ev2.IlO(eo, ((IlO) this).vCE, ((IlO) this).EO.MY());
                return true;
            }
        }
        return true;
    }
}
