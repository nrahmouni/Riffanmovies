package com.bytedance.sdk.openadsdk.kBB.MY;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class MY {
    private final int Bc;
    private final AtomicBoolean Cc;
    private volatile boolean DmF = false;
    public final AtomicBoolean EO;
    public WeakReference<View> IlO;
    public oeT MY;
    private final Integer lEW;
    private final AtomicLong tV;
    private final Cc.IlO vCE;

    public static MY IlO(boolean z, Integer num, View view, oeT oet, Cc.IlO ilO) {
        return z ? new lEW(num, view, oet, ilO) : new EO(num, view, oet, ilO);
    }

    public abstract boolean EO();

    public abstract void MY(int i);

    public void NV() {
        this.DmF = true;
        Bc.MY(this);
    }

    public abstract int vCE();

    public IlO Cc() {
        WeakReference<View> weakReference = this.IlO;
        if (weakReference == null) {
            return new IlO(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new IlO(0, 0, 0.0f) : new IlO(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public boolean DmF() {
        return this.Cc.get();
    }

    public Integer EV() {
        return this.lEW;
    }

    public void IlO() {
        if (this.EO.compareAndSet(false, true)) {
            Bc.IlO(this);
        }
    }

    public void hp() {
        this.EO.set(false);
        lEW();
    }

    public void lEW() {
        this.tV.set(-1L);
    }

    public boolean rp() {
        return this.EO.get();
    }

    public void tV() {
        if (this.Cc.compareAndSet(false, true)) {
            tV.IlO(this.MY, Cc(), this.vCE);
        }
    }

    public MY(Integer num, View view, oeT oet, int i, Cc.IlO ilO) {
        this.lEW = num;
        this.Bc = i;
        this.MY = oet;
        this.vCE = ilO;
        IlO(view);
        this.EO = new AtomicBoolean(false);
        this.tV = new AtomicLong(-1L);
        this.Cc = new AtomicBoolean(false);
    }

    public void Bc() {
        if (DmF()) {
            return;
        }
        if (!this.EO.get()) {
            lEW();
        } else if (!this.tV.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.tV.get() >= this.Bc) {
            tV();
        }
    }

    public int MY() {
        View view;
        boolean z;
        if (DmF()) {
            return 1;
        }
        WeakReference<View> weakReference = this.IlO;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (view == null || this.DmF) {
            return 3;
        }
        if (!EV().equals(view.getTag(33554433))) {
            NV();
            Cc.MY(EV());
            return 3;
        }
        if (EV().equals(view.getTag(33554433)) && EO()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        return 2;
    }

    public void IlO(int i) {
        if (i == 4) {
            IlO();
            return;
        }
        if (i == 8) {
            hp();
        } else if (i == 9) {
            tV();
        } else {
            MY(i);
        }
    }

    public void IlO(View view) {
        if (view != null) {
            view.setTag(33554433, EV());
        }
        this.IlO = new WeakReference<>(view);
    }
}
