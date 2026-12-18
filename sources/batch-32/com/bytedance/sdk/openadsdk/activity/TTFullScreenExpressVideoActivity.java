package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.IlO.cl;
import com.bytedance.sdk.openadsdk.component.reward.MY.DmF;
import com.bytedance.sdk.openadsdk.component.reward.view.lEW;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.dY;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    public boolean AXM() {
        return true;
    }

    public void Bc() {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        oeT();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038 */
    public boolean IlO(long j, boolean z) {
        lEW lew = ((TTBaseVideoActivity) this).MY.tl;
        Bc bc = (lew == null || lew.IlO() == null) ? new Bc() : ((TTBaseVideoActivity) this).MY.tl.IlO().getAdShowTime();
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = ((TTBaseVideoActivity) this).EO;
        if (my == null || !(my instanceof DmF)) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = ((TTBaseVideoActivity) this).MY;
            ilO.vAh.IlO(ilO.tl.MY(), bc);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = ((TTBaseVideoActivity) this).MY;
            if (ilO2.Dxv) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO3 = ((TTBaseVideoActivity) this).MY;
                ilO3.vAh.IlO(ilO3.tl.MY(), bc);
            } else {
                ilO2.vAh.IlO(((DmF) my).oc(), bc);
            }
        }
        HashMap map = new HashMap();
        lEW lew2 = ((TTBaseVideoActivity) this).MY.tl;
        if (lew2 != null) {
            map.put("dynamic_show_type", Integer.valueOf(lew2.DmF()));
            JSONObject jSONObjectIlO = ((TTBaseVideoActivity) this).MY.tl.IlO(null);
            if (jSONObjectIlO != null) {
                Iterator<String> itKeys = jSONObjectIlO.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectIlO.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        ((TTBaseVideoActivity) this).MY.vAh.IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1
            public boolean IlO;

            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).tV.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.cL();
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.IlO(j2, j2);
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.MY(true);
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY.vAh() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY;
                    if (ilO4.EO) {
                        ilO4.kBB.EO().tV();
                        ea.MY();
                    }
                }
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY.vAh() == 21 && !((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY.NV()) {
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY.MY(true);
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.DM.cl();
                }
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO5 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY;
                if (ilO5.EO) {
                    if (ilO5.MY.FNH()) {
                        if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.DmF() == 1) {
                            ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.YA.EO();
                            return;
                        }
                        return;
                    } else {
                        TTFullScreenExpressVideoActivity.this.IlO(false, 5);
                        if (oeT.Cc(((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY)) {
                            return;
                        }
                        ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.IlO("skip", true);
                        return;
                    }
                }
                if (oeT.Cc(ilO5.MY)) {
                    TTFullScreenExpressVideoActivity.this.finish();
                    return;
                }
                lEW lew3 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl;
                if (lew3 == null || lew3.IlO() == null) {
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.IlO().setTime("0", 0, 0, false);
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.lEW()) {
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.YA.IlO("0", "X");
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.YA.Cc(true);
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.YA.EO();
                }
            }

            public void MY(long j2, int i) {
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).tV.removeMessages(300);
                es esVar = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.DM.ea;
                if (esVar != null) {
                    esVar.NV();
                }
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.vCE()) {
                    TTFullScreenExpressVideoActivity.this.cl();
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.cL();
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.IlO(true);
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                if (!((TTBaseVideoActivity) tTFullScreenExpressVideoActivity).MY.EO) {
                    tTFullScreenExpressVideoActivity.finish();
                    return;
                }
                tTFullScreenExpressVideoActivity.IlO(false, 3);
                cl clVar = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh;
                clVar.IlO(1 ^ (clVar.nvX() ? 1 : 0), 2);
            }

            public void IlO() {
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).tV.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.cL();
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                if (((TTBaseVideoActivity) tTFullScreenExpressVideoActivity).MY.EO) {
                    tTFullScreenExpressVideoActivity.IlO(false, 6);
                } else {
                    tTFullScreenExpressVideoActivity.finish();
                }
                cl clVar = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh;
                clVar.IlO(!clVar.nvX() ? 1 : 0, !((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.nvX() ? 1 : 0);
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.cL();
            }

            public void IlO(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO4 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY;
                if (!ilO4.KC && ilO4.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.xF();
                }
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.NV.get()) {
                    return;
                }
                ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).tV.removeMessages(300);
                if (j2 != ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.rp()) {
                    TTFullScreenExpressVideoActivity.this.cL();
                }
                if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.vCE()) {
                    ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.IlO(j2, j3);
                    TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                    long j4 = j2 / 1000;
                    ((TTBaseVideoActivity) tTFullScreenExpressVideoActivity).vCE = (int) (((TTBaseVideoActivity) tTFullScreenExpressVideoActivity).MY.vAh.YA() - j4);
                    int i = (int) j4;
                    if ((((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.xF.get() || ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.EV.get()) && ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.vCE()) {
                        ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.xF();
                    }
                    if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.vAh.tV()) {
                        dY dYVar = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).DmF;
                        if (dYVar != null) {
                            dYVar.IlO(j2);
                            return;
                        }
                        return;
                    }
                    dY dYVar2 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).DmF;
                    if (dYVar2 == null || !dYVar2.IlO()) {
                        lEW lew3 = ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl;
                        if (lew3 != null && lew3.IlO() != null) {
                            ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.IlO().setTime(String.valueOf(((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).vCE), i, 0, false);
                        }
                        if (((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.tl.lEW() || ((TTBaseVideoActivity) TTFullScreenExpressVideoActivity.this).MY.MY.pS()) {
                            TTFullScreenExpressVideoActivity.this.EO(i);
                            TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity2 = TTFullScreenExpressVideoActivity.this;
                            if (((TTBaseVideoActivity) tTFullScreenExpressVideoActivity2).vCE >= 0) {
                                ((TTBaseVideoActivity) tTFullScreenExpressVideoActivity2).MY.YA.tV(true);
                                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity3 = TTFullScreenExpressVideoActivity.this;
                                ((TTBaseVideoActivity) tTFullScreenExpressVideoActivity3).MY.YA.IlO(String.valueOf(((TTBaseVideoActivity) tTFullScreenExpressVideoActivity3).vCE), null);
                            }
                        }
                    }
                }
            }
        });
        return ((TTBaseVideoActivity) this).MY.vAh.IlO(j, z, map, ((TTBaseVideoActivity) this).EO);
    }
}
