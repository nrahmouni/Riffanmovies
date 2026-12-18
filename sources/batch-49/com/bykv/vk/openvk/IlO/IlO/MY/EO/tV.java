package com.bykv.vk.openvk.IlO.IlO.MY.EO;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.constraintlayout.core.motion.key.MotionKeyTrigger;
import com.bytedance.sdk.component.lEW.DmF;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vSq;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class tV implements com.bykv.vk.openvk.IlO.IlO.IlO.IlO, EO.Bc, EO.Cc, EO.EO, EO.IlO, EO.MY, EO.tV, EO.vCE, vSq.IlO {
    private static final SparseIntArray IlO = new SparseIntArray();
    private SurfaceTexture Cc;
    private boolean OOq;
    private volatile boolean YA;
    private boolean hp;
    private ArrayList<Runnable> kBB;
    private int lEW;
    private boolean rp;
    private boolean vAh;
    private SurfaceHolder vCE;
    private vSq zPa;
    private final boolean MY = false;
    private final List<WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO>> EO = new CopyOnWriteArrayList();
    private final IlO tV = new IlO();
    private int Bc = 0;
    private boolean DmF = false;
    private volatile EO NV = null;
    private boolean EV = false;
    private volatile int bWL = 201;
    private long ea = -1L;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private boolean f0cl = false;
    private long cL = 0L;
    private long es = Long.MIN_VALUE;
    private long xF = 0L;
    private long AXM = 0L;
    private long oeT = 0L;
    private int pP = 0;
    private String tl = "0";
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO wPn = null;
    private boolean oc = false;
    private CountDownLatch vSq = new CountDownLatch(1);
    private volatile int dY = 200;
    private AtomicBoolean lMM = new AtomicBoolean(false);
    private Surface nvX = null;
    private long mmj = 0L;
    private long DM = 0L;
    private boolean zLG = false;
    private final Runnable BS = new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.1
        @Override // java.lang.Runnable
        public void run() {
            if (tV.this.NV == null) {
                return;
            }
            long jCl = tV.this.cl();
            if (jCl > 0 && tV.this.vCE() && tV.this.es != Long.MIN_VALUE) {
                try {
                    if (tV.this.es == jCl) {
                        if (!tV.this.f0cl && tV.this.xF >= 400) {
                            tV.this.MY(701, 800);
                            tV.this.f0cl = true;
                        }
                        tV.this.xF += (long) tV.this.dY;
                    } else {
                        if (tV.this.f0cl) {
                            tV.this.cL += tV.this.xF;
                            tV.this.MY(702, 800);
                            long unused = tV.this.cL;
                            int unused2 = tV.this.Bc;
                        }
                        tV.this.xF = 0L;
                        tV.this.f0cl = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (tV.this.zPa() > 0) {
                if (tV.this.es != jCl) {
                    if (com.bykv.vk.openvk.IlO.IlO.IlO.EO.Cc()) {
                        long unused3 = tV.this.es;
                    }
                    tV tVVar = tV.this;
                    tVVar.IlO(jCl, tVVar.zPa());
                }
                tV.this.es = jCl;
            }
            if (tV.this.MY()) {
                tV tVVar2 = tV.this;
                tVVar2.IlO(tVVar2.zPa(), tV.this.zPa());
            } else if (tV.this.zPa != null) {
                tV.this.zPa.postDelayed(this, tV.this.dY);
            }
        }
    };

    public class IlO implements Runnable {
        private boolean EO;
        private long MY;

        public void IlO(boolean z) {
            this.EO = z;
        }

        public IlO() {
        }

        public void IlO(long j) {
            this.MY = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (tV.this.NV != null) {
                try {
                    if (!this.EO) {
                        long jNV = tV.this.NV.NV();
                        tV.this.ea = Math.max(this.MY, jNV);
                    }
                    long unused = tV.this.ea;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (tV.this.zPa != null) {
                tV.this.zPa.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    private boolean IlO(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    private void tl() {
        this.DmF = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.oeT;
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this, jElapsedRealtime);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AXM() {
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.10
                @Override // java.lang.Runnable
                public void run() {
                    if (tV.this.NV == null) {
                        try {
                            tV.this.NV = new MY();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (tV.this.NV == null) {
                            return;
                        }
                        EO unused = tV.this.NV;
                        tV.this.tl = "0";
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        tV.this.NV.IlO(tV.this);
                        try {
                            tV.this.NV.EO(false);
                        } catch (Throwable unused2) {
                        }
                        tV.this.EV = false;
                    }
                }
            });
        }
    }

    private void OOq() {
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        tV.this.NV.lEW();
                        tV.this.bWL = 207;
                        tV.this.YA = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void kBB() {
        vSq vsq = this.zPa;
        if (vsq == null || vsq.getLooper() == null) {
            return;
        }
        this.zPa.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.6
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.zPa == null || tV.this.zPa.getLooper() == null) {
                    return;
                }
                try {
                    com.bytedance.sdk.component.lEW.IlO.IlO.IlO().IlO(tV.this.zPa);
                    tV.this.zPa = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void oc() {
        ArrayList<Runnable> arrayList = this.kBB;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        wPn();
    }

    private void oeT() {
        MY(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.14
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.zPa != null) {
                    tV.this.zPa.sendEmptyMessage(104);
                }
            }
        });
    }

    private void pP() {
        SparseIntArray sparseIntArray = IlO;
        Integer numValueOf = Integer.valueOf(sparseIntArray.get(this.pP));
        if (numValueOf == null) {
            sparseIntArray.put(this.pP, 1);
        } else {
            sparseIntArray.put(this.pP, numValueOf.intValue() + 1);
        }
    }

    private void vAh() {
        if (this.NV == null) {
            return;
        }
        try {
            this.NV.hp();
        } catch (Throwable unused) {
        }
        this.NV.IlO(null);
        this.NV.IlO(null);
        this.NV.IlO(null);
        this.NV.IlO(null);
        this.NV.IlO(null);
        this.NV.IlO(null);
        this.NV.IlO(null);
        try {
            this.NV.rp();
        } catch (Throwable unused2) {
        }
    }

    private void vSq() {
        ArrayList<Runnable> arrayList = this.kBB;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.kBB.clear();
    }

    private void wPn() {
        if (this.rp) {
            return;
        }
        this.rp = true;
        Iterator it = new ArrayList(this.kBB).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.kBB.clear();
        this.rp = false;
    }

    private void xF() {
        this.cL = 0L;
        this.Bc = 0;
        this.xF = 0L;
        this.f0cl = false;
        this.es = Long.MIN_VALUE;
    }

    public boolean Bc() {
        vSq vsq;
        return ((this.bWL != 207 && !this.YA) || (vsq = this.zPa) == null || vsq.hasMessages(100)) ? false : true;
    }

    public int Cc() {
        if (this.NV == null || lEW()) {
            return 0;
        }
        return this.NV.ea();
    }

    public void DmF() {
        if (lEW() || this.NV == null) {
            return;
        }
        this.lMM.set(true);
        if (this.bWL != 206) {
            xF();
            this.YA = false;
            this.tV.IlO(true);
            MY(0L);
            vSq vsq = this.zPa;
            if (vsq != null) {
                vsq.removeCallbacks(this.BS);
                this.zPa.postDelayed(this.BS, this.dY);
            }
        }
        this.vSq.countDown();
    }

    public void EV() {
        vSq vsq;
        if (lEW() || (vsq = this.zPa) == null) {
            return;
        }
        vsq.removeMessages(100);
        this.YA = true;
        if (this.zLG) {
            if (!this.DmF && !MY(this.wPn)) {
                IlO(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (tV.this.zPa != null) {
                            tV.this.zPa.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            vSq vsq2 = this.zPa;
            if (vsq2 != null) {
                vsq2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.vAh && !MY(this.wPn)) {
            IlO(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.12
                @Override // java.lang.Runnable
                public void run() {
                    if (tV.this.zPa != null) {
                        tV.this.zPa.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        vSq vsq3 = this.zPa;
        if (vsq3 != null) {
            vsq3.sendEmptyMessage(101);
        }
    }

    public void NV() {
        if (lEW() || this.zPa == null) {
            return;
        }
        this.lMM.set(true);
        this.zPa.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.11
            @Override // java.lang.Runnable
            public void run() {
                if (!tV.this.Bc() || tV.this.NV == null) {
                    return;
                }
                try {
                    tV.this.NV.vCE();
                    for (WeakReference weakReference : tV.this.EO) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO) weakReference.get()).Cc(tV.this);
                        }
                    }
                    tV.this.bWL = 206;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    public long bWL() {
        if (this.f0cl) {
            long j = this.xF;
            if (j > 0) {
                return this.cL + j;
            }
        }
        return this.cL;
    }

    public SurfaceHolder cL() {
        return this.vCE;
    }

    public int ea() {
        return this.Bc;
    }

    public SurfaceTexture es() {
        return this.Cc;
    }

    public boolean hp() {
        return this.bWL == 205;
    }

    public boolean lEW() {
        return this.hp;
    }

    public boolean vCE() {
        vSq vsq;
        return (this.bWL == 206 || ((vsq = this.zPa) != null && vsq.hasMessages(100))) && !this.YA;
    }

    public long zPa() {
        long j = this.AXM;
        if (j != 0) {
            return j;
        }
        if (this.bWL == 206 || this.bWL == 207) {
            try {
                this.AXM = this.NV.EV();
            } catch (Throwable unused) {
            }
        }
        return this.AXM;
    }

    public tV() {
        IlO("SSMediaPlayerWrapper");
    }

    public long cl() {
        if (lEW()) {
            return 0L;
        }
        if (this.bWL == 206 || this.bWL == 207) {
            try {
                return this.NV.NV();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public void rp() {
        if (lEW()) {
            return;
        }
        this.hp = true;
        vSq();
        vSq vsq = this.zPa;
        if (vsq != null) {
            try {
                vsq.removeCallbacksAndMessages(null);
                if (this.NV != null) {
                    this.zPa.sendEmptyMessage(103);
                }
                kBB();
            } catch (Throwable unused) {
                kBB();
            }
        }
    }

    private void MY(long j) {
        this.tV.IlO(j);
        if (this.OOq) {
            MY(this.tV);
        } else if (MY(this.wPn)) {
            MY(this.tV);
        } else {
            IlO(this.tV);
        }
    }

    public boolean EO() {
        return hp() || vCE() || Bc();
    }

    public int tV() {
        if (this.NV == null || lEW()) {
            return 0;
        }
        return this.NV.bWL();
    }

    private void EO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) throws Throwable {
        eo.zPa();
        this.NV.IlO(eo);
        eo.zPa();
    }

    public void EO(EO eo) {
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(long j, long j2) {
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this, j, j2);
            }
        }
    }

    private boolean MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        return eo != null && eo.Bc();
    }

    public boolean MY() {
        return this.bWL == 209;
    }

    private void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, File file) {
        try {
            String strIlO = com.bykv.vk.openvk.IlO.IlO.IlO.Bc.IlO.IlO(file);
            if (eo.cl().equals(strIlO)) {
                IlO(file);
                return;
            }
            JSONObject jSONObjectEO = eo.EO();
            boolean zMY = eo.MY();
            int i = 1;
            if (jSONObjectEO != null) {
                jSONObjectEO.put("file_hash", eo.cl());
                jSONObjectEO.put("file_real_hash", strIlO);
                jSONObjectEO.put("is_change_play_type", zMY ? 1 : 0);
                jSONObjectEO.put("error_real_code", MotionKeyTrigger.TYPE_POSITIVE_CROSS);
                jSONObjectEO.put("error_real_msg", "md5_not_match");
            }
            if (zMY) {
                boolean zDelete = file.delete();
                if (jSONObjectEO != null) {
                    if (!zDelete) {
                        i = 0;
                    }
                    jSONObjectEO.put("delete_cache_file", i);
                }
                if (zDelete) {
                    EO(eo);
                    return;
                }
            }
            IlO(file);
        } catch (Throwable unused) {
        }
    }

    private void IlO(String str) {
        this.pP = 0;
        this.zPa = com.bytedance.sdk.component.lEW.IlO.IlO.IlO().IlO(this, DmF.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.zLG = true;
        AXM();
    }

    public void IlO(final boolean z) {
        if (lEW()) {
            return;
        }
        this.OOq = z;
        if (this.NV != null) {
            this.NV.IlO(z);
            return;
        }
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.9
                @Override // java.lang.Runnable
                public void run() {
                    if (tV.this.NV != null) {
                        tV.this.NV.IlO(z);
                    }
                }
            });
        }
    }

    public void IlO(boolean z, long j, boolean z2) {
        if (lEW()) {
            return;
        }
        AXM();
        this.oc = z2;
        this.lMM.set(true);
        this.YA = false;
        MY(z2);
        if (z) {
            this.ea = j;
            oeT();
        } else {
            MY(j);
        }
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.removeCallbacks(this.BS);
            this.zPa.postDelayed(this.BS, this.dY);
        }
        this.vSq.countDown();
    }

    private void MY(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.NV.IlO(fileInputStream.getFD());
        fileInputStream.close();
    }

    public boolean MY(EO eo, int i, int i2) {
        if (this.NV != eo) {
            return false;
        }
        if (i2 == -1004) {
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(i, i2);
            for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().IlO(this, ilO);
                }
            }
        }
        MY(i, i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(int i, int i2) {
        if (i == 701) {
            this.mmj = SystemClock.elapsedRealtime();
            this.Bc++;
            for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().IlO(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i == 702) {
            if (this.mmj > 0) {
                this.DM += SystemClock.elapsedRealtime() - this.mmj;
                this.mmj = 0L;
            }
            for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference2 : this.EO) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().IlO(this, Integer.MAX_VALUE);
                }
            }
            return;
        }
        if (this.zLG && i == 3) {
            oc();
            tl();
            MY(this.oc);
        }
    }

    public void IlO(final long j) {
        if (lEW()) {
            return;
        }
        if (this.bWL == 207 || this.bWL == 206 || this.bWL == 209) {
            MY(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.2
                @Override // java.lang.Runnable
                public void run() {
                    if (tV.this.zPa != null) {
                        tV.this.zPa.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    public boolean IlO() {
        return this.DmF;
    }

    public void IlO(final SurfaceTexture surfaceTexture) {
        if (lEW()) {
            return;
        }
        this.Cc = surfaceTexture;
        IlO(true);
        MY(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.3
            @Override // java.lang.Runnable
            public void run() {
                tV.this.AXM();
                if (tV.this.zPa != null) {
                    tV.this.zPa.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void IlO(final SurfaceHolder surfaceHolder) {
        if (lEW()) {
            return;
        }
        this.vCE = surfaceHolder;
        IlO(true);
        MY(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.4
            @Override // java.lang.Runnable
            public void run() {
                tV.this.AXM();
                if (tV.this.zPa != null) {
                    tV.this.zPa.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void IlO(final com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        if (lEW()) {
            return;
        }
        this.wPn = eo;
        if (eo != null) {
            this.zLG = this.zLG && !eo.Bc();
        }
        MY(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.5
            @Override // java.lang.Runnable
            public void run() {
                tV.this.AXM();
                if (tV.this.zPa != null) {
                    tV.this.zPa.obtainMessage(107, eo).sendToTarget();
                }
            }
        });
    }

    public void MY(EO eo) {
        if (lEW()) {
            return;
        }
        this.bWL = 205;
        try {
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2 = this.wPn;
            if (eo2 != null) {
                float fEa = eo2.ea();
                if (fEa > 0.0f) {
                    com.bykv.vk.openvk.IlO.IlO.IlO.MY my = new com.bykv.vk.openvk.IlO.IlO.IlO.MY();
                    my.IlO(fEa);
                    this.NV.IlO(my);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.zPa != null) {
            if (this.YA) {
                OOq();
            } else {
                vSq vsq = this.zPa;
                vsq.sendMessage(vsq.obtainMessage(100, -1, -1));
            }
        }
        IlO.delete(this.pP);
        boolean z = this.zLG;
        boolean z2 = this.vAh;
        if (!z && !z2) {
            tl();
            this.vAh = true;
        }
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().MY(this);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:99:0x01be */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0021. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public void IlO(Message message) {
        Object obj;
        Message message2 = message;
        int i = this.bWL;
        int i2 = message2.what;
        if (this.NV != null) {
            try {
                try {
                    switch (message2.what) {
                        case 100:
                            message2 = null;
                            if (this.bWL == 205 || this.bWL == 207 || this.bWL == 209) {
                                this.NV.vCE();
                                this.oeT = SystemClock.elapsedRealtime();
                                this.bWL = 206;
                                if (this.ea > 0) {
                                    this.NV.IlO(this.ea, this.lEW);
                                    this.ea = -1L;
                                }
                                if (this.wPn != null) {
                                    MY(this.oc);
                                }
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 101:
                            if (this.f0cl) {
                                this.cL += this.xF;
                            }
                            this.f0cl = false;
                            this.xF = 0L;
                            this.es = Long.MIN_VALUE;
                            if (this.bWL == 206 || this.bWL == 207 || this.bWL == 209) {
                                this.NV.lEW();
                                this.bWL = 207;
                                message2 = null;
                                this.YA = false;
                                for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
                                    if (weakReference != null && weakReference.get() != null) {
                                        weakReference.get().tV(this);
                                    }
                                }
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 102:
                            this.NV.hp();
                            this.bWL = 201;
                            message2 = null;
                            obj = message2;
                            break;
                        case 103:
                            try {
                                vAh();
                                break;
                            } catch (Throwable unused) {
                            }
                            for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference2 : this.EO) {
                                if (weakReference2 != null && weakReference2.get() != null) {
                                    weakReference2.get().EO(this);
                                }
                            }
                            this.bWL = 203;
                            message2 = null;
                            obj = message2;
                            break;
                        case 104:
                            if (this.bWL == 202 || this.bWL == 208) {
                                this.NV.DmF();
                                message2 = null;
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 105:
                            if (this.bWL == 205 || this.bWL == 206 || this.bWL == 208 || this.bWL == 207 || this.bWL == 209) {
                                this.NV.Bc();
                                this.bWL = 208;
                                message2 = null;
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 106:
                            if (this.bWL == 206 || this.bWL == 207 || this.bWL == 209) {
                                this.NV.IlO(((Long) message2.obj).longValue(), this.lEW);
                                message2 = null;
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 107:
                            xF();
                            if (this.bWL == 201 || this.bWL == 203) {
                                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = (com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO) message2.obj;
                                if (TextUtils.isEmpty(eo.Cc())) {
                                    eo.IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY());
                                }
                                if (eo.pP()) {
                                    this.NV.IlO(eo.zPa());
                                    eo.zPa();
                                } else {
                                    File file = new File(eo.Cc(), eo.cl());
                                    if (file.exists()) {
                                        IlO(eo, file);
                                    } else {
                                        EO(eo);
                                    }
                                }
                                this.bWL = 202;
                                message2 = null;
                                obj = message2;
                            } else {
                                obj = 1;
                            }
                            break;
                        case 108:
                        case 109:
                        default:
                            message2 = null;
                            obj = message2;
                            break;
                        case 110:
                            this.NV.IlO((SurfaceHolder) message2.obj);
                            this.NV.MY(true);
                            this.vSq.await(1L, TimeUnit.SECONDS);
                            oc();
                            message2 = null;
                            obj = message2;
                            break;
                        case 111:
                            this.nvX = new Surface((SurfaceTexture) message2.obj);
                            this.NV.IlO(this.nvX);
                            this.NV.MY(true);
                            this.vSq.await(1L, TimeUnit.SECONDS);
                            oc();
                            message2 = null;
                            obj = message2;
                            break;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
        } else {
            message2 = null;
            obj = message2;
        }
        if (obj != 0) {
            this.bWL = 200;
            if (this.EV) {
                return;
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(MotionKeyTrigger.TYPE_TRIGGER_ID, i2);
            ilO.IlO(i + "," + i2);
            for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference3 : this.EO) {
                if (weakReference3 != null && weakReference3.get() != null) {
                    weakReference3.get().IlO(this, ilO);
                }
            }
            this.EV = true;
        }
    }

    private void MY(Runnable runnable) {
        if (runnable == null || lEW()) {
            return;
        }
        if (!this.hp) {
            runnable.run();
        } else {
            IlO(runnable);
        }
    }

    public void MY(final boolean z) {
        vSq vsq;
        if (lEW() || (vsq = this.zPa) == null) {
            return;
        }
        vsq.post(new Runnable() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.EO.tV.8
            @Override // java.lang.Runnable
            public void run() {
                if (tV.this.lEW() || tV.this.NV == null) {
                    return;
                }
                try {
                    tV.this.oc = z;
                    tV.this.NV.tV(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void MY(int i) {
        this.lEW = i;
    }

    private void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, File file) {
        if (eo.IlO()) {
            MY(eo, file);
        } else {
            IlO(file);
        }
    }

    private void IlO(File file) {
        file.getAbsolutePath();
        try {
            if (com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO()) {
                MY(file.getAbsolutePath());
            } else {
                this.NV.IlO(file.getAbsolutePath());
            }
        } catch (Throwable unused) {
        }
    }

    public void IlO(EO eo, int i) {
        if (this.NV != eo) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().MY(this, i);
            }
        }
    }

    public void IlO(EO eo) {
        this.bWL = 209;
        IlO.delete(this.pP);
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.removeCallbacks(this.BS);
        }
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this);
            }
        }
    }

    public boolean IlO(EO eo, int i, int i2) {
        pP();
        this.bWL = 200;
        vSq vsq = this.zPa;
        if (vsq != null) {
            vsq.removeCallbacks(this.BS);
        }
        if (IlO(i, i2)) {
            kBB();
        }
        if (!this.lMM.get()) {
            return true;
        }
        this.lMM.set(false);
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(i, i2);
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this, ilO);
            }
        }
        return true;
    }

    private void IlO(Runnable runnable) {
        try {
            if (this.kBB == null) {
                this.kBB = new ArrayList<>();
            }
            this.kBB.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void IlO(EO eo, int i, int i2, int i3, int i4) {
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().IlO(this, i, i2);
            }
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO ilO) {
        if (ilO == null) {
            return;
        }
        for (WeakReference<com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO> weakReference : this.EO) {
            if (weakReference != null && weakReference.get() == ilO) {
                return;
            }
        }
        this.EO.add(new WeakReference<>(ilO));
    }

    public void IlO(int i) {
        if (lEW()) {
            return;
        }
        this.dY = i;
    }

    public boolean IlO(float f) {
        if (f <= 0.0f) {
            return false;
        }
        try {
            if (this.NV == null || !EO()) {
                return false;
            }
            PlaybackParams playbackParamsCc = null;
            try {
                playbackParamsCc = this.NV.Cc();
            } catch (Throwable th) {
                oeT.EO("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
            }
            if ((playbackParamsCc != null ? playbackParamsCc.getSpeed() : 0.0f) == f) {
                return true;
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.MY my = new com.bykv.vk.openvk.IlO.IlO.IlO.MY();
            my.IlO(f);
            this.NV.IlO(my);
            return true;
        } catch (Throwable th2) {
            oeT.IlO("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
