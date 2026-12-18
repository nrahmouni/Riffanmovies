package com.bytedance.sdk.openadsdk.core.widget.IlO;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class vCE implements vSq.IlO {
    public boolean Bc;
    public String DmF;
    public float EV;
    public Context IlO;
    public oeT MY;
    public int NV;
    private final boolean OOq;
    public float bWL;
    public boolean cL;
    public boolean cl;
    private boolean dY;
    public float ea;
    public long es;
    public float hp;
    public boolean lEW;
    public float rp;
    public WebView tV;
    private long vSq;
    public long zPa;
    private final Handler tl = new vSq(bWL.MY().getLooper(), this);
    public String EO = "landingpage";
    public int vCE = 0;
    private final String wPn = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String oc = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    public IlO kBB = new IlO() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.IlO
        public void IlO() {
            vCE vce = vCE.this;
            vce.lEW = true;
            vce.vCE();
            vCE vce2 = vCE.this;
            vce2.IlO(2, vce2.DmF, vce2.NV);
        }
    };
    public GestureDetector pP = new GestureDetector(cl.IlO(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            vCE.this.cl = true;
            return false;
        }
    });
    public int Cc = cl.tV().dm();
    public Map<Integer, Long> xF = new HashMap();
    public Map<Integer, Float> AXM = new HashMap();
    public Map<Integer, Long> oeT = new HashMap();
    public List<Integer> vAh = new ArrayList();

    public interface IlO {
        void IlO();
    }

    private void tV(String str) {
        if (Bc()) {
            return;
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(this.MY, new com.bytedance.sdk.openadsdk.ea.IlO.IlO.IlO().IlO(this.DmF).MY(Uri.decode(str)).IlO(), this.EO);
    }

    private boolean Bc() {
        int i = this.vCE + 1;
        this.vCE = i;
        if (i > this.Cc) {
            return true;
        }
        return ("landingpage".equals(this.EO) || "landingpage_endcard".equals(this.EO) || "landingpage_split_screen".equals(this.EO) || "landingpage_direct".equals(this.EO) || "landingpage_split_ceiling".equals(this.EO)) ? false : true;
    }

    private boolean Cc() {
        try {
            int i = this.NV;
            if (i == 2 || i == 3) {
                return Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.DmF) || Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.DmF);
            }
            return false;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lEW() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.tV.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
            this.NV = currentIndex;
            if (this.OOq) {
                this.NV = currentIndex + 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void vCE() {
        if (this.AXM.get(Integer.valueOf(this.NV)) != null) {
            return;
        }
        float height = this.tV.getHeight() / BS.MY(this.IlO, this.tV.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.AXM.put(Integer.valueOf(this.NV), Float.valueOf(height));
    }

    public void EO(String str) {
        if (this.Bc) {
            this.cL = true;
        }
        if (this.NV == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            tV(str.substring(iIndexOf, iIndexOf2));
        }
    }

    public void MY(String str) {
        this.DmF = str;
        lEW();
        this.xF.put(Integer.valueOf(this.NV), Long.valueOf(SystemClock.elapsedRealtime()));
        this.oeT.put(Integer.valueOf(this.NV), Long.valueOf(SystemClock.elapsedRealtime()));
        this.dY = Cc();
    }

    public vCE(WebView webView, oeT oet, Context context, boolean z) {
        this.MY = oet;
        this.tV = webView;
        this.IlO = context;
        this.OOq = z;
    }

    public void IlO(String str) {
        this.EO = str;
    }

    public void IlO() {
        MY(this.NV);
    }

    public void IlO(int i) {
        float height = (i + this.tV.getHeight()) / BS.MY(this.IlO, this.tV.getContentHeight());
        Float f = this.AXM.get(Integer.valueOf(this.NV));
        if (height > (f == null ? 0.0f : f.floatValue())) {
            this.AXM.put(Integer.valueOf(this.NV), Float.valueOf(height));
        }
    }

    public void MY() {
        this.tV.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.vCE.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z) {
                if (!z) {
                    vCE vce = vCE.this;
                    if (!vce.lEW) {
                        vce.vCE();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - vCE.this.vSq >= 50) {
                            vCE vce2 = vCE.this;
                            vce2.IlO(3, vce2.DmF, vce2.NV);
                            vCE.this.vSq = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    vce.lEW = false;
                }
                if (z) {
                    vCE.this.lEW();
                    vCE vce3 = vCE.this;
                    vce3.xF.put(Integer.valueOf(vce3.NV), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void tV() {
        if (Bc()) {
            return;
        }
        com.bytedance.sdk.openadsdk.ea.IlO.IlO IlO2 = new com.bytedance.sdk.openadsdk.ea.IlO.IlO.IlO().IlO(this.DmF).IlO(this.NV).tV(this.EV).Cc(this.rp).vCE(this.ea).Bc(this.es).IlO();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = IlO2;
        this.tl.sendMessageDelayed(messageObtain, 20L);
    }

    private void MY(int i) {
        if (Bc() || this.vAh.contains(Integer.valueOf(i))) {
            return;
        }
        this.vAh.add(Integer.valueOf(i));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.oeT.get(Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.tV.EO.MY(this.MY, new com.bytedance.sdk.openadsdk.ea.IlO.IlO.IlO().IlO(this.DmF).IlO(this.NV).NV(jElapsedRealtime - (l != null ? l.longValue() : jElapsedRealtime)).IlO(), this.EO);
    }

    public IlO EO() {
        return this.kBB;
    }

    private void EO(int i) {
        if (Bc()) {
            return;
        }
        vCE();
        this.Bc = true;
        com.bytedance.sdk.openadsdk.ea.IlO.IlO IlO2 = new com.bytedance.sdk.openadsdk.ea.IlO.IlO.IlO().IlO(this.DmF).IlO(this.NV).IlO(this.EV).MY(this.rp).EO(this.es).EO(i).IlO();
        try {
            if (this.dY) {
                WebView.HitTestResult hitTestResult = this.tV.getHitTestResult();
                IlO2.IlO(hitTestResult.getExtra());
                IlO2.IlO(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = TTAdConstant.MATE_VALID;
        messageObtain.obj = IlO2;
        this.tl.sendMessageDelayed(messageObtain, 100L);
    }

    public void IlO(MotionEvent motionEvent) {
        this.pP.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.EV = motionEvent.getX();
            this.rp = motionEvent.getY();
            this.zPa = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            EO(2);
        } else {
            this.es = SystemClock.elapsedRealtime() - this.zPa;
            if (MY(motionEvent)) {
                tV();
            } else {
                EO(1);
            }
        }
    }

    private boolean MY(MotionEvent motionEvent) {
        this.hp = motionEvent.getX();
        float y = motionEvent.getY();
        this.bWL = y;
        float f = this.rp;
        if (y - f == 0.0f) {
            return false;
        }
        this.ea = y - f;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(int i, String str, int i2) {
        if (Bc()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.xF.get(Integer.valueOf(i2));
        long jLongValue = l != null ? l.longValue() : jElapsedRealtime;
        Float f = this.AXM.get(Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.tV.EO.EO(this.MY, new com.bytedance.sdk.openadsdk.ea.IlO.IlO.IlO().IlO(str).IlO(i2).lEW(jElapsedRealtime - jLongValue).DmF(f == null ? 0.0f : f.floatValue()).MY(i).IlO(), this.EO);
    }

    public void IlO(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.ea.IlO.IlO ilO = (com.bytedance.sdk.openadsdk.ea.IlO.IlO) message.obj;
        if (i == 100) {
            ilO.tV(this.cl ? 2 : 1);
            com.bytedance.sdk.openadsdk.tV.EO.tV(this.MY, ilO, this.EO);
            this.cl = false;
        } else if (i == 200) {
            if (this.cL) {
                IlO(1, ilO.EO(), ilO.tV());
            }
            ilO.EO(this.cL ? 1 : 0);
            com.bytedance.sdk.openadsdk.tV.EO.Cc(this.MY, ilO, this.EO);
            this.Bc = false;
            this.cL = false;
        }
    }
}
