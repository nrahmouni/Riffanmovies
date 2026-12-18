package com.bytedance.sdk.openadsdk.core.rp.IlO;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.EV.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.Cc;
import com.bytedance.sdk.openadsdk.core.widget.es;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class IlO implements EO, vSq.IlO, com.bytedance.sdk.openadsdk.core.rp.MY.IlO {
    public Cc Bc;
    public SurfaceTexture Cc;

    @NonNull
    public final Context EV;
    public WeakReference<EO.MY> OOq;
    private long YA;
    public MY kBB;

    @NonNull
    public final oeT lEW;
    public long lMM;
    public vCE oc;
    public boolean oeT;
    public boolean pP;
    public SurfaceHolder tV;
    public final ViewGroup tl;
    public com.bytedance.sdk.openadsdk.core.rp.tV.EO vCE;
    public long vSq;
    public EO.IlO wPn;
    public boolean zPa;
    public String IlO = "TTAD.VideoController";
    public final int MY = 100;
    public final vSq EO = new vSq(Looper.getMainLooper(), this);
    public long DmF = 0L;
    public long NV = 0L;
    public final List<Runnable> rp = new ArrayList();
    public boolean hp = false;
    public boolean bWL = false;
    public boolean ea = true;
    public boolean cl = false;
    public boolean cL = false;
    public boolean es = false;
    public AtomicBoolean xF = new AtomicBoolean(false);
    public AtomicBoolean AXM = new AtomicBoolean(false);
    public boolean vAh = true;
    public boolean dY = false;
    public Runnable nvX = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z = IlO.this.hp;
            IlO.this.es();
        }
    };
    private long mmj = 0L;
    private boolean DM = true;
    private int zLG = 1;
    private final AtomicBoolean BS = new AtomicBoolean(false);

    public long Cc() {
        return this.DmF;
    }

    public void EO(long j) {
        this.mmj = j;
    }

    public void IlO(Message message) {
    }

    public void IlO(EO.tV tVVar) {
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z) {
    }

    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        if (!oeT.vCE(this.lEW)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.cl.EO.IlO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.2
            public com.bytedance.sdk.openadsdk.p000cl.MY.IlO generatorModel() {
                com.bytedance.sdk.openadsdk.p000cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.p000cl.MY.IlO();
                try {
                    ilO.MY("video_player");
                    ilO.tV(zLG.IlO(IlO.this.lEW));
                    ilO.IlO("7.2.0.6");
                } catch (Throwable unused) {
                }
                return ilO;
            }
        });
        return false;
    }

    public void MY(long j) {
        this.DmF = j;
        this.NV = Math.max(this.NV, j);
    }

    public boolean bWL() {
        return true;
    }

    public final void oc() {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        ilO.IlO(zPa());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, ilO);
    }

    public void tV(long j) {
        this.lMM = j;
    }

    public final void vSq() {
        this.dY = true;
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.lEW, this.Bc, this.kBB);
    }

    public final void wPn() {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(EV(), ilO);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[es.IlO.values().length];
            IlO = iArr;
            try {
                iArr[es.IlO.IlO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[es.IlO.MY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[es.IlO.EO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void YA() {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.tV(0);
            this.Bc.IlO(false, false);
            this.Bc.EO(false);
            this.Bc.Cc();
            this.Bc.Bc();
        }
    }

    private boolean ea() {
        Cc cc = this.Bc;
        if (cc != null) {
            return cc.hp() instanceof com.bykv.vk.openvk.IlO.IlO.IlO.vCE.tV;
        }
        return false;
    }

    public boolean AXM() {
        return this.ea;
    }

    public final int Bc() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0;
        }
        return eo.ea();
    }

    public void Cc(boolean z) {
        this.vAh = z;
    }

    public final int DmF() {
        return com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.NV, this.lMM);
    }

    public void EO(boolean z) {
        this.es = z;
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.IlO NV() {
        return this.vCE;
    }

    public final void OOq() {
        if (oeT.vCE(this.lEW) && this.AXM.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.cl.EO.MY(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.5
                public com.bytedance.sdk.openadsdk.p000cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.p000cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.p000cl.MY.IlO();
                    try {
                        ilO.MY("video_player");
                        ilO.tV(zLG.IlO(IlO.this.lEW));
                        ilO.IlO("7.2.0.6");
                    } catch (Throwable unused) {
                    }
                    return ilO;
                }
            });
        }
    }

    public void cL() {
        if (this.rp.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.rp).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.rp.clear();
    }

    public void cl() {
        if (this.vCE == null) {
            return;
        }
        if (ea()) {
            SurfaceTexture surfaceTexture = this.Cc;
            if (surfaceTexture == null || surfaceTexture == this.vCE.es()) {
                return;
            }
            this.vCE.IlO(this.Cc);
            return;
        }
        SurfaceHolder surfaceHolder = this.tV;
        if (surfaceHolder == null || surfaceHolder == this.vCE.cL()) {
            return;
        }
        this.vCE.IlO(this.tV);
    }

    public int dY() {
        return this.zLG;
    }

    public void es() {
        this.EO.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                IlO ilO = IlO.this;
                if (ilO.vCE != null) {
                    boolean z = ilO.hp;
                    IlO.this.vCE.NV();
                }
            }
        });
    }

    public final boolean hp() {
        return this.pP;
    }

    public boolean kBB() {
        return this.DM;
    }

    public final long lEW() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0L;
        }
        return eo.zPa();
    }

    public final void nvX() {
        com.bytedance.sdk.openadsdk.tV.IlO.tV.IlO(com.bytedance.sdk.openadsdk.kBB.IlO.IlO(this.lEW.BO(), true, this.lEW), 5, this.lEW.ED());
    }

    public boolean oeT() {
        return this.cl;
    }

    public final boolean pP() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        return eo == null || eo.MY();
    }

    public boolean rp() {
        return this.bWL;
    }

    public final void tV(boolean z) {
        this.DM = z;
    }

    public final boolean tl() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        return eo != null && eo.vCE();
    }

    public boolean vAh() {
        return this.zPa;
    }

    public final long vCE() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0L;
        }
        return eo.bWL();
    }

    /* JADX INFO: renamed from: xF, reason: merged with bridge method [inline-methods] */
    public final Cc EV() {
        return this.Bc;
    }

    public long zPa() {
        return this.vSq;
    }

    public IlO(Context context, @NonNull oeT oet, ViewGroup viewGroup) {
        this.lEW = oet;
        this.EV = context;
        this.tl = viewGroup;
        this.IlO += hashCode();
    }

    public final void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        IlO(my, view, false);
    }

    public final void EO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.DmF();
        }
        IlO(true, 3);
    }

    public void IlO(Runnable runnable) {
        if (this.Bc.oeT() && this.hp) {
            runnable.run();
        } else {
            MY(runnable);
        }
    }

    public void MY(Runnable runnable) {
        this.rp.add(runnable);
    }

    public final long lMM() {
        return Cc() + vCE();
    }

    public final void tV(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        if (this.es) {
            EO(false);
            Cc cc = this.Bc;
            if (cc != null) {
                cc.MY(this.tl);
            }
            IlO(1);
            return;
        }
        IlO(true, 3);
    }

    public final void Cc(long j) {
        this.DmF = j;
        this.NV = Math.max(this.NV, j);
        Cc cc = this.Bc;
        if (cc != null) {
            cc.IlO();
        }
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(true, this.DmF, this.zPa);
        }
    }

    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceHolder surfaceHolder) {
        this.hp = false;
        this.tV = null;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(false);
        }
    }

    private boolean EO(int i) {
        return this.Bc.MY(i);
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceHolder surfaceHolder) {
        this.hp = true;
        this.tV = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return;
        }
        eo.IlO(surfaceHolder);
        cL();
    }

    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceTexture surfaceTexture) {
        this.hp = false;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(false);
        }
        this.Cc = null;
        cL();
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceTexture surfaceTexture) {
        this.hp = true;
        this.Cc = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(surfaceTexture);
            this.vCE.IlO(this.hp);
        }
        cL();
    }

    public final void MY(boolean z) {
        this.bWL = z;
    }

    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        MY my = (MY) eo;
        this.kBB = my;
        this.zPa = my.EV();
        eo.tV(String.valueOf(this.lEW.hFV()));
    }

    public void IlO(boolean z) {
        this.ea = z;
        Cc cc = this.Bc;
        if (cc != null) {
            cc.tV(z);
        }
    }

    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        MY(my, view, false, false);
    }

    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z, boolean z2) {
        EO(!this.es);
        Context context = this.EV;
        if (context != null && (context instanceof Activity)) {
            if (this.es) {
                IlO(z ? 8 : 0);
                Cc cc = this.Bc;
                if (cc != null) {
                    cc.IlO(this.tl);
                    this.Bc.EO(false);
                }
            } else {
                IlO(1);
                Cc cc2 = this.Bc;
                if (cc2 != null) {
                    cc2.MY(this.tl);
                    this.Bc.EO(false);
                }
            }
            WeakReference<EO.MY> weakReference = this.OOq;
            EO.MY my2 = weakReference != null ? weakReference.get() : null;
            if (my2 != null) {
                my2.IlO(this.es);
            }
        }
    }

    public final void IlO(final boolean z, String str) {
        this.zPa = z;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.MY(z);
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, z, str);
        }
        if (this.oc != null) {
            if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
                this.oc.IlO(z);
            } else {
                this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.4
                    @Override // java.lang.Runnable
                    public void run() {
                        IlO.this.oc.IlO(z);
                    }
                });
            }
        }
    }

    public final void IlO(EO.MY my) {
        this.OOq = new WeakReference<>(my);
    }

    public final void IlO(int i) {
        Context context = this.EV;
        if (context == null) {
            return;
        }
        boolean z = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i) {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.vCE();
        }
    }

    public final void MY(Bc bc) {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        ilO.tV(Bc());
        ilO.IlO(zPa());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(this.Bc, ilO, bc);
    }

    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z, boolean z2) {
        if (this.ea) {
            IlO();
        }
        if (z && !this.ea && !pP()) {
            this.Bc.MY(!tl(), false);
            this.Bc.IlO(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null && eo.vCE()) {
            this.Bc.vCE();
            this.Bc.Cc();
        } else {
            this.Bc.vCE();
        }
    }

    public void MY(int i) {
        this.zLG = i;
    }

    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i, boolean z) {
        if (this.EV == null) {
            return;
        }
        long j = this.lMM;
        long j2 = (long) (((((long) i) * j) * 1.0f) / 100.0f);
        if (j > 0) {
            this.YA = (int) j2;
        } else {
            this.YA = 0L;
        }
        Cc cc = this.Bc;
        if (cc != null) {
            cc.IlO(this.YA);
        }
    }

    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i) {
        if (this.vCE == null) {
            return;
        }
        IlO(this.YA, EO(i));
    }

    private void IlO(long j, boolean z) {
        if (this.vCE == null) {
            return;
        }
        if (z) {
            YA();
        }
        this.vCE.IlO(j);
    }

    public final void IlO(Bc bc) {
        if (this.xF.compareAndSet(false, true)) {
            this.dY = true;
            vCE vce = this.oc;
            if (vce != null) {
                vce.IlO(lEW(), vAh());
            }
            ea.IlO ilO = new ea.IlO();
            ilO.IlO(kBB());
            ilO.tV(lEW());
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(cl.IlO(), this.Bc, ilO, bc);
        }
    }

    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO) {
        this.dY = true;
        ea.IlO ilO2 = new ea.IlO();
        ilO2.EO(vCE());
        ilO2.tV(lEW() / ((long) dY()));
        ilO2.MY(Cc());
        ilO2.IlO(ilO);
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.EO(EV(), ilO2);
    }

    public final void IlO(EO.IlO ilO) {
        this.wPn = ilO;
    }

    public final void IlO(es.IlO ilO, String str) {
        int i = AnonymousClass6.IlO[ilO.ordinal()];
        if (i == 1) {
            IlO();
            return;
        }
        if (i == 2) {
            EO();
        } else {
            if (i != 3) {
                return;
            }
            MY();
            this.cl = false;
            this.cL = true;
        }
    }

    public final void IlO() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.EV();
        }
        if (this.oeT || !this.xF.get()) {
            return;
        }
        oc();
    }

    public void IlO(long j) {
        this.vSq = j;
    }

    public boolean IlO(float f) {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.IlO(f);
        }
        return false;
    }

    public void IlO(long j, long j2) {
        if (!this.BS.get() && com.bytedance.sdk.openadsdk.vCE.IlO.IlO().EO() && (j * 1.0d) / j2 > 0.3d) {
            this.BS.set(true);
            if (this.lEW != null) {
                com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoPercent30", this.lEW);
            }
        }
    }
}
