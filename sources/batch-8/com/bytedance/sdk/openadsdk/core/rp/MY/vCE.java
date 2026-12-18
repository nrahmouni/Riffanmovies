package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.dY;
import com.bytedance.sdk.openadsdk.core.lEW.kBB;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@SuppressLint({"ViewConstructor"})
public class vCE extends com.bytedance.sdk.openadsdk.core.Cc.EO implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO, vSq.IlO, EO.IlO {
    private static final Integer oeT = 0;
    private static final Integer vAh = 1;
    private final ViewTreeObserver.OnScrollChangedListener AK;
    private String AXM;
    private ViewTreeObserver.OnGlobalLayoutListener BS;
    public RelativeLayout Bc;
    public boolean Cc;
    private View DM;
    public ImageView DmF;
    public FrameLayout EO;
    public boolean EV;
    private final AtomicBoolean HSR;
    public final oeT IlO;
    public EO MY;
    public ImageView NV;
    private boolean OOq;
    private boolean YA;
    public boolean bWL;
    private ViewGroup cL;
    private final Context cl;
    private final Handler dY;
    public boolean ea;
    private boolean es;
    private final Runnable gQ;
    public int hp;
    private String kBB;
    public ImageView lEW;
    private boolean lMM;
    private final String mmj;
    private long nvX;
    private long oc;
    private boolean pP;
    public String rp;
    private final AtomicBoolean ssS;
    public boolean tV;
    private boolean tl;
    public Bc vCE;
    private final boolean vSq;
    private boolean wPn;
    private boolean xF;
    private com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO zLG;
    public MY zPa;

    public interface IlO {
        void IlO(View view, int i);
    }

    public interface MY {
        void IlO(boolean z, long j, long j2, long j3, boolean z2);
    }

    public vCE(@NonNull Context context, @NonNull oeT oet, boolean z, Bc bc) {
        this(context, oet, z, "embeded_ad", false, false, bc);
    }

    private void oeT() {
        this.zPa = null;
        if ((this.MY instanceof EO) && !lMM()) {
            this.MY.YA();
        }
        EV();
        IlO(false);
        vAh();
    }

    public void IlO() {
    }

    public void MY(long j, int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public vCE(@NonNull Context context, @NonNull oeT oet, String str, boolean z, boolean z2, Bc bc) {
        this(context, oet, false, str, z, z2, bc);
    }

    private void AXM() {
        EO eo = this.MY;
        if (eo == null) {
            es();
        } else if ((eo instanceof EO) && !lMM()) {
            this.MY.ea();
        }
        if (this.MY == null || !this.ssS.get()) {
            return;
        }
        this.ssS.set(false);
        MY();
        if (!lEW()) {
            if (this.MY.rp()) {
                this.MY.rp();
                MY(true);
                return;
            } else {
                Bc();
                BS.IlO((View) this.Bc, 0);
                return;
            }
        }
        BS.IlO((View) this.Bc, 8);
        ImageView imageView = this.DmF;
        if (imageView != null) {
            BS.IlO((View) imageView, 8);
        }
        oeT oet = this.IlO;
        if (oet == null || oet.fdM() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).EO(), this.IlO);
        myIlO.MY(this.IlO.ED());
        myIlO.MY(this.cL.getWidth());
        myIlO.EO(this.cL.getHeight());
        myIlO.EO(this.IlO.KT());
        myIlO.IlO(0L);
        myIlO.IlO(DmF());
        IlO(myIlO);
        this.MY.IlO(myIlO);
        this.MY.MY(false);
    }

    private void Cc() {
        addView(IlO(this.cl));
        es();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                vCE.this.cL();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                vCE.this.cL();
            }
        });
    }

    private boolean dY() {
        return 5 == cl.tV().MY(this.IlO.hFV());
    }

    private void es() {
        this.MY = new EO(this.cl, this.EO, this.IlO, this.rp, !lMM(), this.tl, this.OOq, this.vCE);
        xF();
        if (this.BS == null) {
            this.BS = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    vCE vce;
                    EO eo;
                    if (vCE.this.cL == null || vCE.this.cL.getViewTreeObserver() == null || (eo = (vce = vCE.this).MY) == null) {
                        return;
                    }
                    eo.IlO(vce.cL.getWidth(), vCE.this.cL.getHeight());
                    vCE.this.cL.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    vCE.this.BS = null;
                }
            };
            this.cL.getViewTreeObserver().addOnGlobalLayoutListener(this.BS);
        }
    }

    private boolean lMM() {
        return this.xF;
    }

    private void nvX() {
        BS.Cc(this.DmF);
        BS.Cc(this.Bc);
    }

    private void oc() {
        if (!(this.MY == null || lMM() || (pP() && !com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_update_flag", false))) && pP()) {
            long jLEW = this.MY.lEW();
            long jVCE = this.MY.vCE() + jLEW;
            boolean zIlO = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_native_video_complete", false);
            long jIlO = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jIlO2 = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_total_play_duration", jVCE);
            long jIlO3 = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_duration", jLEW);
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.MY.MY(zIlO);
            this.MY.MY(jIlO);
            this.MY.EO(jIlO2);
            this.MY.tV(jIlO3);
        }
    }

    private boolean pP() {
        oeT oet = this.IlO;
        if (oet == null) {
            return false;
        }
        return oet.EeJ();
    }

    private void tV() {
        IlO(0L, 0);
        this.zLG = null;
    }

    private void vAh() {
        if (!this.ssS.get()) {
            this.ssS.set(true);
            EO eo = this.MY;
            if (eo != null) {
                eo.IlO(true, 3);
            }
        }
        this.HSR.set(false);
    }

    private boolean vSq() {
        return 2 == cl.tV().MY(this.IlO.hFV());
    }

    private void wPn() {
        this.dY.removeMessages(1);
        bWL.EO().removeCallbacks(this.gQ);
    }

    private void xF() {
        EO eo = this.MY;
        if (eo == null) {
            return;
        }
        eo.tV(this.es);
        this.MY.IlO(this);
        this.MY.IlO(this);
    }

    public void Bc() {
        View view;
        if (this.cl == null || (view = this.DM) == null || view.getParent() == null || this.IlO == null || this.Bc != null) {
            return;
        }
        ViewParent parent = this.DM.getParent();
        RelativeLayout relativeLayoutMY = MY(this.cl);
        if (parent != null && (parent instanceof ViewGroup)) {
            IlO(relativeLayoutMY, (ViewGroup) parent, this.DM);
        }
        this.Bc = relativeLayoutMY;
        if (this.EV) {
            BS.IlO((View) this.NV, 0);
        }
        if (this.IlO.fdM() != null && this.IlO.fdM().NV() != null) {
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.IlO.fdM().NV(), this.IlO.fdM().EO(), this.IlO.fdM().MY(), this.lEW, this.IlO);
        }
        ImageView imageView = this.NV;
        if (imageView != null) {
            imageView.setClickable(true);
            this.NV.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/vCE$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view2);
                    safedk_vCE$2_onClick_014635b4dae1073c2750f3ce607a2e55(view2);
                }

                public void safedk_vCE$2_onClick_014635b4dae1073c2750f3ce607a2e55(View p0) {
                    vCE.this.EO();
                }
            });
        }
    }

    public boolean DmF() {
        return this.tV;
    }

    public void EO() {
        if (hp()) {
            return;
        }
        ea();
    }

    public void EV() {
        Cc ccXF;
        EO eo = this.MY;
        if (eo == null || (ccXF = eo.xF()) == null) {
            return;
        }
        ccXF.IlO();
        View viewEO = ccXF.EO();
        if (viewEO != null) {
            viewEO.setVisibility(8);
            if (viewEO.getParent() != null) {
                ((ViewGroup) viewEO.getParent()).removeView(viewEO);
            }
        }
    }

    public void MY() {
        oeT oet = this.IlO;
        if (oet == null) {
            return;
        }
        int iHFV = oet.hFV();
        int iMY = cl.tV().MY(iHFV);
        int iEO = xF.EO(cl.IlO());
        if (iMY == 1) {
            this.es = zLG.tV(iEO);
        } else if (iMY == 2) {
            this.es = zLG.Cc(iEO) || zLG.tV(iEO) || zLG.vCE(iEO);
        } else if (iMY == 3) {
            this.es = false;
        } else if (iMY == 4) {
            this.bWL = true;
        } else if (iMY == 5) {
            this.es = zLG.tV(iEO) || zLG.vCE(iEO);
        }
        if (this.xF) {
            this.tV = false;
        } else if (!this.Cc || !kBB.MY(this.rp)) {
            this.tV = cl.tV().MY(String.valueOf(iHFV));
        }
        if ("open_ad".equals(this.rp)) {
            this.es = true;
            this.tV = true;
        }
        if (kBB.MY(this.rp)) {
            this.tV = true;
        }
        EO eo = this.MY;
        if (eo != null) {
            eo.tV(this.es);
        }
        this.Cc = true;
    }

    public void NV() {
        EO eo = this.MY;
        if (eo != null) {
            Cc ccXF = eo.xF();
            if (ccXF != null) {
                ccXF.IlO();
            }
            nvX();
        }
    }

    public double getCurrentPlayTime() {
        EO eo = this.MY;
        if (eo != null) {
            return (eo.Cc() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public EO getNativeVideoController() {
        return this.MY;
    }

    public boolean lEW() {
        return this.es;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MY my;
        EO eo;
        if (!this.xF && (my = this.zPa) != null && (eo = this.MY) != null) {
            my.IlO(eo.rp(), this.MY.lEW(), this.MY.lMM(), this.MY.Cc(), this.es);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        EO eo;
        EO eo2;
        EO eo3;
        EO eo4;
        if ("open_ad".equals(this.rp)) {
            wPn();
            return;
        }
        this.pP = z;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(this.IlO, z);
        oc();
        if (this.ea) {
            if (tl() && (eo4 = this.MY) != null && eo4.rp()) {
                OOq();
                BS.IlO((View) this.Bc, 8);
                MY(true);
                tV();
                return;
            }
            MY();
            if (!lMM() && lEW() && (eo2 = this.MY) != null && !eo2.oeT()) {
                if (this.dY != null) {
                    if (z && (eo3 = this.MY) != null && !eo3.rp()) {
                        this.dY.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        wPn();
                        IlO(false, oeT.intValue());
                        return;
                    }
                }
                return;
            }
            if (lEW()) {
                return;
            }
            if (!z && (eo = this.MY) != null && eo.NV() != null && this.MY.NV().vCE()) {
                wPn();
                IlO(false, oeT.intValue());
            } else if (z) {
                this.dY.obtainMessage(1).sendToTarget();
            }
        }
    }

    boolean rp() {
        return dY.IlO(this, 50, kBB.MY(this.rp) ? 1 : 5, false);
    }

    public void setAdCreativeClickListener(IlO ilO) {
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(ilO);
        }
    }

    public void setControllerStatusCallBack(MY my) {
        this.zPa = my;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.YA) {
            return;
        }
        int iMY = cl.tV().MY(this.IlO.hFV());
        if (z && iMY != 4 && (!xF.Cc(this.cl) ? !(!xF.vCE(this.cl) ? xF.tV(this.cl) : vSq() || dY()) : !vSq())) {
            z = false;
        }
        this.es = z;
        EO eo = this.MY;
        if (eo != null) {
            eo.tV(z);
        }
        if (this.es) {
            BS.IlO((View) this.Bc, 8);
        } else {
            Bc();
            RelativeLayout relativeLayout = this.Bc;
            if (relativeLayout != null) {
                BS.IlO((View) relativeLayout, 0);
                oeT oet = this.IlO;
                if (oet != null && oet.fdM() != null) {
                    com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.IlO.fdM().NV(), this.IlO.fdM().EO(), this.IlO.fdM().MY(), this.lEW, this.IlO);
                }
            }
        }
        this.YA = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.EV = z;
    }

    public void setNeedSelfManagerVideo(boolean z) {
        this.ea = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo) {
        this.zLG = eo;
    }

    public void setVideoAdLoadListener(com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.tV tVVar) {
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(tVVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.AXM = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.rp.MY.MY my) {
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(my);
        }
    }

    public void vCE() {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo = this.zLG;
        if (eo != null) {
            eo.e_();
        }
    }

    public void zPa() {
        oeT oet = this.IlO;
        if (oet == null || oet.QfH() == null) {
            return;
        }
        this.IlO.QfH().ea();
        this.IlO.QfH().IlO().Cc(this.oc);
    }

    public vCE(@NonNull Context context, @NonNull oeT oet, Bc bc) {
        this(context, oet, false, bc);
    }

    private void OOq() {
        if (!lMM() && pP()) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cL() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.dY;
        if (handler != null && jElapsedRealtime - this.nvX > 500) {
            this.nvX = jElapsedRealtime;
            handler.sendEmptyMessageDelayed(1, 500L);
        }
    }

    private void kBB() {
        this.lMM = rp();
        mmj.IlO(this.gQ);
    }

    private boolean tl() {
        if (lMM() || !pP()) {
            return false;
        }
        boolean zIlO = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
        if (!com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("sp_multi_native_video_data", "key_video_is_from_detail_page", false) && !zIlO) {
            return false;
        }
        return true;
    }

    public void bWL() {
        if (getNativeVideoController() != null && (getNativeVideoController() instanceof EO)) {
            EO nativeVideoController = getNativeVideoController();
            nativeVideoController.IlO(nativeVideoController.xF(), this);
        }
    }

    public void ea() {
        if (xF.EO(cl.IlO()) == 0 || !rp()) {
            return;
        }
        if (this.MY.NV() != null) {
            if (this.MY.NV().Bc()) {
                IlO(true, vAh.intValue());
                MY();
                Handler handler = this.dY;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(1, 500L);
                    return;
                }
                return;
            }
            if (this.MY.NV().MY() && !this.ea) {
                NV();
                EO eo = this.MY;
                if (eo instanceof EO) {
                    eo.DM();
                    return;
                }
                return;
            }
        }
        if (!lEW() && !this.HSR.get()) {
            this.HSR.set(true);
            nvX();
            oeT oet = this.IlO;
            if (oet != null && oet.fdM() != null) {
                nvX();
                this.IlO.fdM();
                com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).EO(), this.IlO);
                myIlO.MY(this.IlO.ED());
                myIlO.MY(this.cL.getWidth());
                myIlO.EO(this.cL.getHeight());
                myIlO.EO(this.IlO.KT());
                myIlO.IlO(this.oc);
                myIlO.IlO(DmF());
                myIlO.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).EO());
                IlO(myIlO);
                this.MY.IlO(myIlO);
            }
            Handler handler2 = this.dY;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            IlO(false);
        }
    }

    public boolean hp() {
        boolean z = false;
        if (xF.EO(cl.IlO()) == 0) {
            return false;
        }
        if (this.MY.NV() != null && this.MY.NV().vCE()) {
            IlO(false, oeT.intValue());
            Handler handler = this.dY;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AXM();
        if (this.ea) {
            getViewTreeObserver().addOnScrollChangedListener(this.AK);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oeT();
        if (this.ea) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.AK);
            }
            ViewGroup viewGroup = this.cL;
            if (viewGroup != null && this.BS != null) {
                ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this.BS);
                    this.BS = null;
                }
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        AXM();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        oeT();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        EO eo;
        oeT oet;
        EO eo2;
        EO eo3;
        super.onWindowVisibilityChanged(i);
        oc();
        if (tl() && (eo3 = this.MY) != null && eo3.rp()) {
            OOq();
            BS.IlO((View) this.Bc, 8);
            MY(true);
            tV();
            return;
        }
        MY();
        if (!lMM() && lEW() && (eo = this.MY) != null && !eo.oeT() && (oet = this.IlO) != null) {
            if (this.wPn && oet.fdM() != null) {
                this.IlO.fdM();
                com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).EO(), this.IlO);
                myIlO.MY(this.IlO.ED());
                myIlO.MY(this.cL.getWidth());
                myIlO.EO(this.cL.getHeight());
                myIlO.EO(this.IlO.KT());
                myIlO.IlO(this.oc);
                myIlO.IlO(DmF());
                IlO(myIlO);
                this.MY.IlO(myIlO);
                this.wPn = false;
                BS.IlO((View) this.Bc, 8);
            }
            if (i == 0 && this.ea && this.dY != null && (eo2 = this.MY) != null && !eo2.rp()) {
                this.dY.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            vAh();
        }
    }

    public vCE(@NonNull Context context, @NonNull oeT oet, boolean z, String str, boolean z2, boolean z3, Bc bc) {
        super(context);
        this.es = true;
        this.tV = true;
        this.xF = false;
        this.Cc = false;
        this.pP = true;
        this.tl = false;
        this.OOq = true;
        this.EV = true;
        this.rp = "embeded_ad";
        this.hp = 50;
        this.wPn = true;
        this.vSq = false;
        this.dY = new vSq(bWL.MY().getLooper(), this);
        this.YA = false;
        this.mmj = Build.MODEL;
        this.bWL = false;
        this.ea = true;
        this.ssS = new AtomicBoolean(false);
        this.gQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.4
            @Override // java.lang.Runnable
            public void run() {
                vCE vce = vCE.this;
                vce.IlO(vce.lMM, vCE.oeT.intValue());
            }
        };
        this.HSR = new AtomicBoolean(false);
        this.AK = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                vCE.this.cL();
            }
        };
        try {
            if (oet.Kn()) {
                this.kBB = CacheDirFactory.getICacheDir(0).MY();
            }
        } catch (Throwable unused) {
        }
        if (bc != null) {
            this.vCE = bc;
        }
        this.rp = str;
        this.cl = context;
        this.IlO = oet;
        this.xF = z;
        setContentDescription("NativeVideoTsView");
        this.tl = z2;
        this.OOq = z3;
        MY();
        Cc();
    }

    public void IlO(long j, int i) {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo = this.zLG;
        if (eo != null) {
            eo.h_();
        }
    }

    public void IlO(long j, long j2) {
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo = this.zLG;
        if (eo != null) {
            eo.IlO(j, j2);
        }
    }

    private View IlO(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.cL = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.EO = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.DM = view;
        return frameLayout;
    }

    private RelativeLayout MY(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc = new com.bytedance.sdk.openadsdk.core.Cc.Bc(context);
        bc.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bc.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = new com.bytedance.sdk.openadsdk.core.Cc.tV(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        tVVar.setLayoutParams(layoutParams);
        tVVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.lEW = tVVar;
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = new com.bytedance.sdk.openadsdk.core.Cc.tV(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        tVVar2.setLayoutParams(layoutParams2);
        tVVar2.setVisibility(8);
        tVVar2.setBackground(pP.EO(context, "tt_new_play_video"));
        this.NV = tVVar2;
        bc.addView(tVVar);
        bc.addView(tVVar2);
        return bc;
    }

    private void IlO(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean IlO(long j, boolean z, boolean z2) {
        boolean zIlO = false;
        this.cL.setVisibility(0);
        this.oc = j;
        if (!lMM()) {
            return true;
        }
        this.MY.IlO(false);
        oeT oet = this.IlO;
        if (oet != null && oet.fdM() != null) {
            com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.IlO.hHv()).EO(), this.IlO);
            myIlO.MY(this.IlO.ED());
            myIlO.MY(this.cL.getWidth());
            myIlO.EO(this.cL.getHeight());
            myIlO.EO(this.IlO.KT());
            myIlO.IlO(j);
            myIlO.IlO(DmF());
            IlO(myIlO);
            if (z2) {
                this.MY.MY(myIlO);
                return true;
            }
            zIlO = this.MY.IlO(myIlO);
        }
        if (((j > 0 && !z && !z2) || (j > 0 && z)) && this.MY != null) {
            ea.IlO ilO = new ea.IlO();
            ilO.MY(this.MY.Cc());
            ilO.tV(this.MY.lEW());
            ilO.EO(this.MY.vCE());
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(this.MY.xF(), ilO);
        }
        return zIlO;
    }

    public void MY(boolean z) {
        EO eo = this.MY;
        if (eo != null) {
            eo.MY(z);
            Cc ccXF = this.MY.xF();
            if (ccXF != null) {
                ccXF.MY();
                View viewEO = ccXF.EO();
                if (viewEO != null) {
                    if (viewEO.getParent() != null) {
                        ((ViewGroup) viewEO.getParent()).removeView(viewEO);
                    }
                    viewEO.setVisibility(0);
                    addView(viewEO);
                    ccXF.IlO(this.IlO, new WeakReference(this.cl), false);
                }
            }
        }
    }

    public void IlO(Message message) {
        if (message.what == 1) {
            kBB();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(boolean z, int i) {
        if (this.IlO == null || this.MY == null) {
            return;
        }
        boolean zTl = tl();
        OOq();
        if (zTl && this.MY.rp()) {
            this.MY.rp();
            MY(true);
            tV();
            return;
        }
        if (z && this.pP && !this.MY.rp() && !this.MY.oeT()) {
            if (this.MY.NV() != null && this.MY.NV().Bc()) {
                if (this.es || i == 1) {
                    EO eo = this.MY;
                    if (eo != null) {
                        IlO(eo.vAh(), "changeVideoStatus");
                    }
                    if ("ALP-AL00".equals(this.mmj)) {
                        this.MY.MY();
                    } else {
                        if (!DmF.MY().cl()) {
                            zTl = true;
                        }
                        this.MY.Bc(zTl);
                    }
                    IlO(false);
                    com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo2 = this.zLG;
                    if (eo2 != null) {
                        eo2.g_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.es && this.MY.NV() == null) {
                if (!this.ssS.get()) {
                    this.ssS.set(true);
                }
                this.HSR.set(false);
                AXM();
                return;
            }
            return;
        }
        if (this.MY.NV() == null || !this.MY.NV().vCE()) {
            return;
        }
        this.MY.IlO();
        IlO(true);
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.EO eo3 = this.zLG;
        if (eo3 != null) {
            eo3.f_();
        }
    }

    public void IlO(boolean z, String str) {
        if (kBB.MY(this.rp)) {
            z = true;
        }
        this.tV = z;
        EO eo = this.MY;
        if (eo != null) {
            eo.IlO(z, str);
        }
    }

    public void IlO(int i) {
        MY();
    }

    public void IlO(boolean z) {
        if (this.DmF == null) {
            this.DmF = new ImageView(getContext());
            if (DmF.MY().cL() != null) {
                this.DmF.setImageBitmap(DmF.MY().cL());
            } else {
                this.DmF.setImageResource(pP.tV(cl.IlO(), "tt_new_play_video"));
            }
            this.DmF.setScaleType(ImageView.ScaleType.FIT_XY);
            int iMY = BS.MY(getContext(), this.hp);
            int iMY2 = BS.MY(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMY, iMY);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iMY2;
            layoutParams.bottomMargin = iMY2;
            this.cL.addView(this.DmF, layoutParams);
            this.DmF.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.vCE.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/rp/MY/vCE$5;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
                    safedk_vCE$5_onClick_16c9ef23ccb423b1832d2e2dfdcdeefc(view);
                }

                public void safedk_vCE$5_onClick_16c9ef23ccb423b1832d2e2dfdcdeefc(View p0) {
                    vCE.this.ea();
                }
            });
        }
        if (z) {
            this.DmF.setVisibility(0);
        } else {
            this.DmF.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.EV.vCE IlO(List<Pair<View, FriendlyObstructionPurpose>> list) {
        EO eo = this.MY;
        if (eo instanceof EO) {
            return eo.IlO(this, list);
        }
        return null;
    }

    private void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        try {
            if (this.IlO.Kn()) {
                eo.IlO(this.kBB);
            }
        } catch (Throwable unused) {
        }
    }
}
