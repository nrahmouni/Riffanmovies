package com.bytedance.adsdk.MY.IlO.MY;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class IlO<K, A> {
    private final EO<K> Cc;
    public com.bytedance.adsdk.MY.Bc.MY<A> EO;
    public final List<InterfaceC0002IlO> IlO = new ArrayList(1);
    private boolean tV = false;
    public float MY = 0.0f;
    private A vCE = null;
    private float Bc = -1.0f;
    private float lEW = -1.0f;

    public static final class Cc<T> implements EO<T> {
        private final com.bytedance.adsdk.MY.Bc.IlO<T> IlO;
        private float MY = -1.0f;

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO() {
            return false;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public com.bytedance.adsdk.MY.Bc.IlO<T> MY() {
            return this.IlO;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float EO() {
            return this.IlO.EO();
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO(float f) {
            return !this.IlO.Cc();
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean MY(float f) {
            if (this.MY == f) {
                return true;
            }
            this.MY = f;
            return false;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float tV() {
            return this.IlO.tV();
        }

        public Cc(List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list) {
            this.IlO = list.get(0);
        }
    }

    public interface EO<T> {
        float EO();

        boolean IlO();

        boolean IlO(float f);

        com.bytedance.adsdk.MY.Bc.IlO<T> MY();

        boolean MY(float f);

        float tV();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.IlO.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0002IlO {
        void IlO();
    }

    public static final class MY<T> implements EO<T> {
        private MY() {
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float EO() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO() {
            return true;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public com.bytedance.adsdk.MY.Bc.IlO<T> MY() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float tV() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean MY(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    public static final class tV<T> implements EO<T> {
        private final List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> IlO;
        private com.bytedance.adsdk.MY.Bc.IlO<T> EO = null;
        private float tV = -1.0f;
        private com.bytedance.adsdk.MY.Bc.IlO<T> MY = EO(0.0f);

        private com.bytedance.adsdk.MY.Bc.IlO<T> EO(float f) {
            List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list = this.IlO;
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = list.get(list.size() - 1);
            if (f >= ilO.EO()) {
                return ilO;
            }
            for (int size = this.IlO.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = this.IlO.get(size);
                if (this.MY != ilO2 && ilO2.IlO(f)) {
                    return ilO2;
                }
            }
            return this.IlO.get(0);
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO() {
            return false;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public com.bytedance.adsdk.MY.Bc.IlO<T> MY() {
            return this.MY;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean IlO(float f) {
            if (this.MY.IlO(f)) {
                return !this.MY.Cc();
            }
            this.MY = EO(f);
            return true;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public boolean MY(float f) {
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = this.EO;
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = this.MY;
            if (ilO == ilO2 && this.tV == f) {
                return true;
            }
            this.EO = ilO2;
            this.tV = f;
            return false;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float tV() {
            List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list = this.IlO;
            return list.get(list.size() - 1).tV();
        }

        public tV(List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list) {
            this.IlO = list;
        }

        @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.EO
        public float EO() {
            return this.IlO.get(0).EO();
        }
    }

    public abstract A IlO(com.bytedance.adsdk.MY.Bc.IlO<K> ilO, float f);

    public void IlO() {
        this.tV = true;
    }

    public void MY() {
        for (int i = 0; i < this.IlO.size(); i++) {
            this.IlO.get(i).IlO();
        }
    }

    private float DmF() {
        if (this.Bc == -1.0f) {
            this.Bc = this.Cc.EO();
        }
        return this.Bc;
    }

    public com.bytedance.adsdk.MY.Bc.IlO<K> EO() {
        com.bytedance.adsdk.MY.Cc.IlO("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.MY.Bc.IlO<K> ilOMY = this.Cc.MY();
        com.bytedance.adsdk.MY.Cc.MY("BaseKeyframeAnimation#getCurrentKeyframe");
        return ilOMY;
    }

    public void IlO(InterfaceC0002IlO interfaceC0002IlO) {
        this.IlO.add(interfaceC0002IlO);
    }

    public float lEW() {
        return this.MY;
    }

    public float tV() {
        if (this.tV) {
            return 0.0f;
        }
        com.bytedance.adsdk.MY.Bc.IlO<K> ilOEO = EO();
        if (ilOEO.Cc()) {
            return 0.0f;
        }
        return (this.MY - ilOEO.EO()) / (ilOEO.tV() - ilOEO.EO());
    }

    public float vCE() {
        if (this.lEW == -1.0f) {
            this.lEW = this.Cc.tV();
        }
        return this.lEW;
    }

    public IlO(List<? extends com.bytedance.adsdk.MY.Bc.IlO<K>> list) {
        this.Cc = IlO(list);
    }

    public A Bc() {
        A aIlO;
        float fTV = tV();
        if (this.EO == null && this.Cc.MY(fTV)) {
            return this.vCE;
        }
        com.bytedance.adsdk.MY.Bc.IlO<K> ilOEO = EO();
        Interpolator interpolator = ilOEO.tV;
        if (interpolator != null && ilOEO.Cc != null) {
            aIlO = IlO(ilOEO, fTV, interpolator.getInterpolation(fTV), ilOEO.Cc.getInterpolation(fTV));
        } else {
            aIlO = IlO(ilOEO, Cc());
        }
        this.vCE = aIlO;
        return aIlO;
    }

    public float Cc() {
        com.bytedance.adsdk.MY.Bc.IlO<K> ilOEO = EO();
        if (ilOEO != null && !ilOEO.Cc()) {
            return ilOEO.EO.getInterpolation(tV());
        }
        return 0.0f;
    }

    public void IlO(float f) {
        if (this.Cc.IlO()) {
            return;
        }
        if (f < DmF()) {
            f = DmF();
        } else if (f > vCE()) {
            f = vCE();
        }
        if (f == this.MY) {
            return;
        }
        this.MY = f;
        if (this.Cc.IlO(f)) {
            MY();
        }
    }

    public A IlO(com.bytedance.adsdk.MY.Bc.IlO<K> ilO, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> EO<T> IlO(List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list) {
        if (list.isEmpty()) {
            return new MY();
        }
        if (list.size() == 1) {
            return new Cc(list);
        }
        return new tV(list);
    }
}
