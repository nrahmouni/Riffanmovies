package com.bytedance.sdk.openadsdk.core.NV.tV;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.MY.EO;
import com.bytedance.adsdk.ugeno.core.EV;
import com.bytedance.adsdk.ugeno.core.NV;
import com.bytedance.adsdk.ugeno.core.bWL;
import com.bytedance.adsdk.ugeno.core.hp;
import com.bytedance.adsdk.ugeno.tV.vCE;
import com.bytedance.sdk.openadsdk.core.NV.vCE.tV;
import com.bytedance.sdk.openadsdk.core.rp;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements bWL, hp {
    private InterfaceC0000IlO EO;
    private final Context IlO;
    private EO<View> MY;
    private bWL tV;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.tV.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0000IlO {
        void IlO(EV ev);
    }

    public void IlO(EO eo, String str, vCE.IlO ilO) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(JSONObject jSONObject, JSONObject jSONObject2, tV tVVar) {
        try {
            NV nv = new NV(this.IlO);
            EO<View> eoIlO = nv.IlO(jSONObject);
            this.MY = eoIlO;
            if (eoIlO == null) {
                if (tVVar != null) {
                    tVVar.IlO(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewEV = eoIlO.EV();
            if (viewEV != null) {
                viewEV.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.NV.tV.IlO.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/NV/tV/IlO$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                        safedk_IlO$2_onClick_688db6dc3cfadc961c08ad1f901ca570(view);
                    }

                    public void safedk_IlO$2_onClick_688db6dc3cfadc961c08ad1f901ca570(View p0) {
                    }
                });
            }
            nv.IlO(this);
            nv.IlO(this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", rp.MY());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            nv.MY(jSONObject2);
            if (tVVar != null) {
                tVVar.IlO(this.MY);
            }
        } catch (Exception e) {
            if (tVVar != null) {
                tVVar.IlO(3000, "ugen render fail exception is" + e.getMessage());
            }
        }
    }

    public void IlO(final JSONObject jSONObject, final JSONObject jSONObject2, final tV tVVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            MY(jSONObject, jSONObject2, tVVar);
        } else {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NV.tV.IlO.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO.this.MY(jSONObject, jSONObject2, tVVar);
                }
            });
        }
    }

    public IlO(Context context) {
        this.IlO = context;
    }

    public void IlO(InterfaceC0000IlO interfaceC0000IlO) {
        this.EO = interfaceC0000IlO;
    }

    public void IlO(bWL bwl) {
        this.tV = bwl;
    }

    public void IlO(EV ev, hp.MY my, hp.IlO ilO) {
        InterfaceC0000IlO interfaceC0000IlO;
        if (ev == null) {
            return;
        }
        if ((ev.MY() == 1 || ev.MY() == 4) && (interfaceC0000IlO = this.EO) != null) {
            interfaceC0000IlO.IlO(ev);
        }
        if (my == null || ev.tV() == null) {
            return;
        }
        my.IlO(ev.tV());
    }

    public void IlO(EO eo, MotionEvent motionEvent) {
        bWL bwl = this.tV;
        if (bwl != null) {
            bwl.IlO(eo, motionEvent);
        }
    }
}
