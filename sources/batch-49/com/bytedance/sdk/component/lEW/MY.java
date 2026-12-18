package com.bytedance.sdk.component.lEW;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.ea;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class MY implements Comparable, Runnable {
    private long EO;
    private lEW IlO;
    private IlO MY;
    private Thread tV = null;

    private void IlO(String str, String str2, long j) {
    }

    public lEW IlO() {
        return this.IlO;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof MY) {
            return this.IlO.compareTo(((MY) obj).IlO());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        lEW lew;
        return (obj instanceof MY) && (lew = this.IlO) != null && lew.equals(((MY) obj).IlO());
    }

    public int hashCode() {
        return this.IlO.hashCode();
    }

    public MY(lEW lew, IlO ilO) {
        this.EO = 0L;
        this.IlO = lew;
        this.MY = ilO;
        this.EO = SystemClock.uptimeMillis();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public void run() {
        String strIlO;
        String strIlO2;
        String strIlO3;
        String strIlO4;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.tV = Thread.currentThread();
        lEW lew = this.IlO;
        if (lew != null) {
            lew.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.MY != null) {
            tV.IlO();
        }
        if (ea.IlO()) {
            IlO ilO = this.MY;
            if (ilO != null) {
                ilO.IlO();
            }
            lEW lew2 = this.IlO;
            if (lew2 != null) {
                lew2.getName();
            }
            String strIlO5 = this.MY.IlO();
            strIlO5.hashCode();
            byte b = -1;
            switch (strIlO5.hashCode()) {
                case 3107:
                    if (strIlO5.equals("ad")) {
                        b = 0;
                    }
                    break;
                case 3366:
                    if (strIlO5.equals("io")) {
                        b = 1;
                    }
                    break;
                case 107332:
                    if (strIlO5.equals("log")) {
                        b = 2;
                    }
                    break;
                case 3237136:
                    if (strIlO5.equals("init")) {
                        b = 3;
                    }
                    break;
                case 212371911:
                    if (strIlO5.equals("computation")) {
                        b = 4;
                    }
                    break;
            }
            String name = "null";
            switch (b) {
                case 0:
                case 3:
                    if (jUptimeMillis2 > 2000) {
                        IlO ilO2 = this.MY;
                        if (ilO2 == null) {
                            strIlO = "null";
                        } else {
                            strIlO = ilO2.IlO();
                        }
                        lEW lew3 = this.IlO;
                        if (lew3 != null) {
                            name = lew3.getName();
                        }
                        IlO(strIlO, name, jUptimeMillis2);
                    }
                    break;
                case 1:
                    if (jUptimeMillis2 > 5000) {
                        IlO ilO3 = this.MY;
                        if (ilO3 == null) {
                            strIlO2 = "null";
                        } else {
                            strIlO2 = ilO3.IlO();
                        }
                        lEW lew4 = this.IlO;
                        if (lew4 != null) {
                            name = lew4.getName();
                        }
                        IlO(strIlO2, name, jUptimeMillis2);
                    }
                    break;
                case 2:
                    if (jUptimeMillis2 > 3000) {
                        IlO ilO4 = this.MY;
                        if (ilO4 == null) {
                            strIlO3 = "null";
                        } else {
                            strIlO3 = ilO4.IlO();
                        }
                        lEW lew5 = this.IlO;
                        if (lew5 != null) {
                            name = lew5.getName();
                        }
                        IlO(strIlO3, name, jUptimeMillis2);
                    }
                    break;
                case 4:
                    if (jUptimeMillis2 > 1000) {
                        IlO ilO5 = this.MY;
                        if (ilO5 == null) {
                            strIlO4 = "null";
                        } else {
                            strIlO4 = ilO5.IlO();
                        }
                        lEW lew6 = this.IlO;
                        if (lew6 != null) {
                            name = lew6.getName();
                        }
                        IlO(strIlO4, name, jUptimeMillis2);
                    }
                    break;
            }
        }
    }
}
