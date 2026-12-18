package com.bytedance.sdk.component.DmF;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.component.utils.dY;
import com.bytedance.sdk.component.utils.vSq;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends EO implements vSq.IlO {
    private volatile float Bc;
    private final int Cc;
    private final int EO;
    private long EV;
    private final int MY;
    private float cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private float f3cl;
    private String es;
    private int hp;
    private volatile float lEW;
    private long rp;
    private final List<Integer> tV;
    private final Context vCE;
    private View.OnTouchListener xF;
    private boolean zPa;
    private float DmF = -1.0f;
    private float NV = -1.0f;
    private final Handler ea = new vSq(DmF.IlO().getLooper(), this);
    public InterfaceC0012IlO IlO = new InterfaceC0012IlO() { // from class: com.bytedance.sdk.component.DmF.IlO.1
        @Override // com.bytedance.sdk.component.DmF.IlO.InterfaceC0012IlO
        public void IlO() {
            if (IlO.this.DmF == -1.0f && IlO.this.NV == -1.0f && IlO.this.rp == -1) {
                float unused = IlO.this.DmF;
                float unused2 = IlO.this.NV;
                IlO ilO = IlO.this;
                ilO.DmF = ilO.Bc;
                IlO ilO2 = IlO.this;
                ilO2.NV = ilO2.lEW;
                IlO ilO3 = IlO.this;
                ilO3.rp = ilO3.EV;
                IlO.this.zPa = true;
            }
            float unused3 = IlO.this.DmF;
            float unused4 = IlO.this.NV;
        }

        @Override // com.bytedance.sdk.component.DmF.IlO.InterfaceC0012IlO
        public void IlO(int i) {
            IlO.this.hp = i;
            IlO.this.MY();
        }
    };
    private int AXM = -1;
    private final List<Integer> bWL = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DmF.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0012IlO {
        void IlO();

        void IlO(int i);
    }

    public IlO(Context context, int i, int i2, List<Integer> list, int i3) {
        this.vCE = context;
        if (i == -1) {
            this.MY = dY.IlO(context);
        } else {
            this.MY = dY.IlO(context, i);
        }
        this.EO = dY.IlO(context, i2);
        this.tV = list;
        this.Cc = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY() {
        this.DmF = -1.0f;
        this.NV = -1.0f;
        this.rp = -1L;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.EV = SystemClock.elapsedRealtime();
        this.Bc = x;
        this.lEW = y;
        if (action != 0) {
            if (action == 1 && IlO(x, y, this.f3cl, this.cL, this.vCE)) {
                int iIlO = IlO(this.Bc, this.lEW, this.EV);
                boolean z = !this.bWL.contains(Integer.valueOf(this.hp));
                IlO(view, motionEvent, iIlO, z);
                if (z) {
                    this.bWL.add(Integer.valueOf(this.hp));
                }
                if (iIlO == 0) {
                    motionEvent.setAction(3);
                }
            }
        } else {
            this.f3cl = x;
            this.cL = y;
        }
        View.OnTouchListener onTouchListener = this.xF;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    public void IlO(View.OnTouchListener onTouchListener) {
        this.xF = onTouchListener;
    }

    public InterfaceC0012IlO IlO() {
        return this.IlO;
    }

    private void IlO(View view, MotionEvent motionEvent, int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        try {
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
            jSONObject.put("click_x", motionEvent.getX());
            jSONObject.put("click_y", motionEvent.getY());
            int i2 = 1;
            jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
            if (!z) {
                i2 = 0;
            }
            jSONObject.put("is_first_click", i2);
            jSONObject.put("click_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_interceptor_type", i);
            jSONObject.put("current_url_index", this.hp);
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.ea.sendMessageDelayed(messageObtain, 200L);
    }

    public void IlO(String str) {
        this.es = str;
    }

    private int IlO(float f, float f2, long j) {
        if (this.DmF == -1.0f && this.NV == -1.0f && this.rp == -1) {
            return 1;
        }
        if (!this.tV.contains(Integer.valueOf(this.hp))) {
            return 2;
        }
        if (j - this.rp > this.Cc) {
            MY();
            return 3;
        }
        float fAbs = Math.abs(f - this.DmF);
        float fAbs2 = Math.abs(f2 - this.NV);
        if (fAbs <= this.MY / 2.0f && fAbs2 <= this.EO / 2.0f) {
            return 0;
        }
        MY();
        return 4;
    }

    public void IlO(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.zPa ? 1 : 0);
                    this.zPa = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY() != null) {
                com.bytedance.sdk.component.DmF.IlO.IlO.IlO().MY().IlO(this.es, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
