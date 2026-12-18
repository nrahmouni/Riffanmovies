package com.bytedance.sdk.component.Bc;

import android.os.Bundle;
import com.bytedance.sdk.component.Bc.EO.EO;
import com.bytedance.sdk.component.Bc.MY.tV;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.IlO.IlO.Cc;
import com.bytedance.sdk.component.MY.IlO.lEW;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    private static Cc IlO;
    private EV MY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Bc.IlO$IlO, reason: collision with other inner class name */
    public static final class C0011IlO {
        private Set<String> Cc;
        private Bundle vCE;
        public final List<lEW> tV = new ArrayList();
        public int IlO = 10000;
        public int MY = 10000;
        public int EO = 10000;

        public C0011IlO IlO(boolean z) {
            return this;
        }

        public C0011IlO EO(long j, TimeUnit timeUnit) {
            this.EO = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0011IlO IlO(long j, TimeUnit timeUnit) {
            this.IlO = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0011IlO MY(long j, TimeUnit timeUnit) {
            this.MY = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0011IlO IlO(lEW lew) {
            this.tV.add(lew);
            return this;
        }

        private static int IlO(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(str + " too small.");
            }
            throw new NullPointerException("unit == null");
        }

        public IlO IlO() {
            return new IlO(this);
        }
    }

    public static void IlO() {
        EO.IlO(EO.IlO.IlO);
    }

    private IlO(C0011IlO c0011IlO) {
        EV.IlO ilO = new EV.IlO();
        long j = c0011IlO.IlO;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        EV.IlO ilOMY = ilO.IlO(j, timeUnit).EO(c0011IlO.EO, timeUnit).MY(c0011IlO.MY, timeUnit);
        List<lEW> list = c0011IlO.tV;
        if (list != null && list.size() > 0) {
            Iterator<lEW> it = c0011IlO.tV.iterator();
            while (it.hasNext()) {
                ilOMY.IlO(it.next());
            }
        }
        if (c0011IlO.vCE != null) {
            Bundle unused = c0011IlO.vCE;
        }
        Set unused2 = c0011IlO.Cc;
        this.MY = ilOMY.IlO();
    }

    public static boolean Cc() {
        Cc cc = IlO;
        if (cc == null) {
            return false;
        }
        return cc.IlO();
    }

    public static void IlO(Cc cc) {
        IlO = cc;
    }

    public com.bytedance.sdk.component.Bc.MY.MY EO() {
        return new com.bytedance.sdk.component.Bc.MY.MY(this.MY);
    }

    public tV MY() {
        return new tV(this.MY);
    }

    public com.bytedance.sdk.component.Bc.MY.IlO tV() {
        return new com.bytedance.sdk.component.Bc.MY.IlO(this.MY);
    }

    public EV vCE() {
        return this.MY;
    }
}
