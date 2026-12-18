package com.bytedance.sdk.openadsdk.core.rp.tV;

import com.bykv.vk.openvk.IlO.IlO.MY.EO.tV;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EO extends tV {
    private final IlO tV;
    private final List<MY> IlO = Collections.synchronizedList(new ArrayList());
    private int MY = 1;
    private int EO = 1;

    public class IlO implements com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO {
        private IlO() {
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            EO.IlO(EO.this);
            if (EO.this.EO > EO.this.MY) {
                Iterator it = EO.this.IlO.iterator();
                while (it.hasNext()) {
                    ((MY) it.next()).IlO(ilO);
                }
            } else {
                Iterator it2 = EO.this.IlO.iterator();
                while (it2.hasNext()) {
                    ((MY) it2.next()).IlO(EO.this.EO, EO.this.MY);
                }
                EO.this.DmF();
            }
        }

        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).MY(ilO);
            }
        }

        public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).Cc(ilO);
            }
        }

        public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).EO(ilO);
            }
        }

        public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).tV(ilO);
            }
        }

        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).MY(ilO, i);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, j);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, ilO2);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, z);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i, i2);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i, i2, i3);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, i);
            }
        }

        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j, long j2) {
            Iterator it = EO.this.IlO.iterator();
            while (it.hasNext()) {
                ((MY) it.next()).IlO(ilO, j, j2);
            }
        }
    }

    public interface MY extends com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO {
        void IlO(int i, int i2);
    }

    public static /* synthetic */ int IlO(EO eo) {
        int i = eo.EO;
        eo.EO = i + 1;
        return i;
    }

    public void EO(int i) {
        this.MY = Math.max(1, i);
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO.IlO ilO) {
        if (!(ilO instanceof MY)) {
            super.IlO(ilO);
        } else {
            if (this.IlO.contains(ilO)) {
                return;
            }
            this.IlO.add((MY) ilO);
        }
    }

    public int xF() {
        return this.EO;
    }

    public EO() {
        IlO ilO = new IlO();
        this.tV = ilO;
        super.IlO(ilO);
        IlO(500);
    }

    public long cl() {
        return super.cl() + (((long) (this.EO - 1)) * super.zPa());
    }

    public long zPa() {
        return super.zPa() * ((long) this.MY);
    }
}
