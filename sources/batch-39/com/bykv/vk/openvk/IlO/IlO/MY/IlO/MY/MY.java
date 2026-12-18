package com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY;

import android.content.Context;
import androidx.work.impl.Scheduler;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.ea;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MY {
    private File Cc;
    private Context IlO;
    private com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO MY;
    private File tV;
    private volatile boolean EO = false;
    private final List<com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO> vCE = new ArrayList();
    private volatile boolean Bc = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        try {
            if (this.tV.renameTo(this.Cc)) {
                return;
            }
            throw new IOException("Error renaming file " + this.tV + " to " + this.Cc + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void EO() {
        EV.IlO ilOMY = com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV() != null ? com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV().MY() : new EV.IlO("v_preload");
        long jEs = this.MY.es();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ilOMY.IlO(jEs, timeUnit).MY(this.MY.xF(), timeUnit).EO(this.MY.AXM(), timeUnit);
        EV evIlO = ilOMY.IlO();
        rp.IlO ilO = new rp.IlO();
        final long length = this.tV.length();
        int iVCE = this.MY.vCE();
        boolean zHp = this.MY.hp();
        int iTV = this.MY.tV();
        if (iTV > 0) {
            if (iTV >= this.MY.rp()) {
                zHp = true;
            } else {
                iVCE = iTV;
            }
        }
        ilO.IlO("videoPreload").IlO(6);
        if (zHp) {
            ilO.IlO("RANGE", "bytes=" + length + "-").MY(this.MY.zPa()).IlO().MY();
        } else {
            ilO.IlO("RANGE", "bytes=" + length + "-" + iVCE).MY(this.MY.zPa()).IlO().MY();
        }
        evIlO.IlO(ilO.MY()).IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.MY.1
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
                MY my2 = MY.this;
                my2.IlO(my2.MY, 601, iOException.getMessage());
                EO.IlO(MY.this.MY);
            }

            /* JADX WARN: Code duplicated, block: B:70:0x015d */
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
                Throwable th;
                int iEO;
                InputStream inputStreamEO;
                RandomAccessFile randomAccessFile;
                ea eaVarVCE;
                long jIlO;
                long j2 = length;
                ea eaVar = null;
                eaVar = null;
                randomAccessFile = null;
                randomAccessFile = null;
                eaVar = null;
                RandomAccessFile randomAccessFile2 = null;
                if (bwl != null) {
                    try {
                        boolean zTV = bwl.tV();
                        if (!zTV) {
                            MY my2 = MY.this;
                            my2.IlO(my2.MY, bwl.EO(), bwl.Cc());
                            MY.this.IlO((Closeable) null);
                            MY.this.IlO((Closeable) null);
                            MY.this.IlO(eaVar);
                        }
                        eaVarVCE = bwl.vCE();
                        try {
                            eaVarVCE = bwl.vCE();
                            if (!zTV || eaVarVCE == null) {
                                inputStreamEO = null;
                                jIlO = 0;
                            } else {
                                jIlO = length + eaVarVCE.IlO();
                                inputStreamEO = eaVarVCE.EO();
                            }
                            try {
                                if (inputStreamEO == null) {
                                    MY my3 = MY.this;
                                    my3.IlO(my3.MY, bwl.EO(), bwl.Cc());
                                } else {
                                    randomAccessFile = new RandomAccessFile(MY.this.tV, "rw");
                                    try {
                                        byte[] bArr = new byte[8192];
                                        long j3 = 0;
                                        while (true) {
                                            int i = 0;
                                            while (true) {
                                                int i2 = inputStreamEO.read(bArr, i, 8192 - i);
                                                if (i2 != -1) {
                                                    if (MY.this.EO) {
                                                        MY my4 = MY.this;
                                                        my4.MY(my4.MY, bwl.EO());
                                                        MY.this.IlO(randomAccessFile);
                                                    } else {
                                                        i += i2;
                                                        j3 += (long) i2;
                                                        if (j3 % 8192 == 0 || j3 == jIlO - length) {
                                                            com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.IlO(randomAccessFile, bArr, Long.valueOf(j2).intValue(), i, MY.this.MY.cl());
                                                            j2 += (long) i;
                                                        }
                                                    }
                                                } else {
                                                    if (MY.this.MY.hp() && jIlO == MY.this.tV.length()) {
                                                        MY.this.Cc();
                                                    }
                                                    MY my5 = MY.this;
                                                    my5.IlO(my5.MY, bwl.EO());
                                                    randomAccessFile2 = randomAccessFile;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        eaVar = eaVarVCE;
                                        iEO = 601;
                                        try {
                                            MY.this.tV();
                                            MY my6 = MY.this;
                                            com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = my6.MY;
                                            if (bwl != null) {
                                                iEO = bwl.EO();
                                            }
                                            my6.IlO(eo, iEO, th.getMessage());
                                            MY.this.IlO(randomAccessFile);
                                            MY.this.IlO(inputStreamEO);
                                            MY.this.IlO(eaVar);
                                        } finally {
                                            MY.this.IlO(randomAccessFile);
                                            MY.this.IlO(inputStreamEO);
                                            MY.this.IlO(eaVar);
                                            MY.this.IlO(bwl);
                                            MY.this.MY.zPa();
                                            MY.this.MY.vCE();
                                            EO.IlO(MY.this.MY);
                                        }
                                    }
                                }
                                MY.this.IlO(randomAccessFile2);
                            } catch (Throwable th3) {
                                th = th3;
                                randomAccessFile = randomAccessFile2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStreamEO = null;
                            randomAccessFile = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        inputStreamEO = null;
                        randomAccessFile = null;
                    }
                } else {
                    try {
                        MY my7 = MY.this;
                        iEO = 601;
                        try {
                            my7.IlO(my7.MY, 601, "Network link failed.");
                            eaVarVCE = null;
                            inputStreamEO = null;
                            MY.this.IlO(randomAccessFile2);
                        } catch (Throwable th6) {
                            th = th6;
                            inputStreamEO = null;
                            randomAccessFile = null;
                            try {
                                MY.this.tV();
                                MY my8 = MY.this;
                                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo2 = my8.MY;
                                if (bwl != null) {
                                    iEO = bwl.EO();
                                }
                                my8.IlO(eo2, iEO, th.getMessage());
                                MY.this.IlO(randomAccessFile);
                                MY.this.IlO(inputStreamEO);
                                MY.this.IlO(eaVar);
                            } finally {
                                MY.this.IlO(randomAccessFile);
                                MY.this.IlO(inputStreamEO);
                                MY.this.IlO(eaVar);
                                MY.this.IlO(bwl);
                                MY.this.MY.zPa();
                                MY.this.MY.vCE();
                                EO.IlO(MY.this.MY);
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        iEO = 601;
                    }
                }
                MY.this.IlO(inputStreamEO);
                MY.this.IlO(eaVarVCE);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV() {
        try {
            this.Cc.delete();
            this.tV.delete();
        } catch (Throwable unused) {
        }
    }

    public MY(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.tV = null;
        this.Cc = null;
        this.IlO = context;
        this.MY = eo;
        this.tV = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eo.Cc(), eo.cl());
        this.Cc = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eo.Cc(), eo.cl());
    }

    private boolean MY() {
        if (this.Cc.exists()) {
            return true;
        }
        if (!this.MY.hp()) {
            if (this.tV.length() >= this.MY.vCE()) {
                return true;
            }
            if (this.MY.tV() > 0 && this.tV.length() >= this.MY.tV()) {
                return true;
            }
        }
        return false;
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO interfaceC0006IlO) {
        if (this.Bc) {
            synchronized (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO.class) {
                this.vCE.add(interfaceC0006IlO);
            }
            return;
        }
        this.vCE.add(interfaceC0006IlO);
        if (MY()) {
            this.MY.lEW(1);
            IlO(this.MY, Scheduler.MAX_GREEDY_SCHEDULER_LIMIT);
            EO.IlO(this.MY);
        } else {
            this.Bc = true;
            this.MY.lEW(0);
            EO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
        synchronized (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO.class) {
            for (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO interfaceC0006IlO : this.vCE) {
                if (interfaceC0006IlO != null) {
                    interfaceC0006IlO.MY(eo, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO IlO() {
        return this.MY;
    }

    public void IlO(boolean z) {
        this.EO = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
        synchronized (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO.class) {
            for (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO interfaceC0006IlO : this.vCE) {
                if (interfaceC0006IlO != null) {
                    interfaceC0006IlO.IlO(eo, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i, String str) {
        synchronized (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO.class) {
            for (com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0006IlO interfaceC0006IlO : this.vCE) {
                if (interfaceC0006IlO != null) {
                    interfaceC0006IlO.IlO(eo, i, str);
                }
            }
        }
    }
}
