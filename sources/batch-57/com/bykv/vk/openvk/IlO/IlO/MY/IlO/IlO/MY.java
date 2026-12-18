package com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.ea;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.utils.oeT;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements EO {
    private long Cc;
    private File EO;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO EV;
    private RandomAccessFile NV;
    private File tV;
    private volatile long IlO = -2147483648L;
    private final Object MY = new Object();
    private volatile long vCE = -1L;
    private volatile int Bc = -100;
    private volatile boolean lEW = false;
    private volatile boolean DmF = false;

    private long Cc() {
        return tV() ? this.tV.length() : this.EO.length();
    }

    private boolean tV() {
        return this.tV.exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE() throws IOException {
        synchronized (this.MY) {
            if (tV()) {
                this.EV.zPa();
                this.EV.cl();
                return;
            }
            try {
                if (!this.EO.renameTo(this.tV)) {
                    throw new IOException("Error renaming file " + this.EO + " to " + this.tV + " for completion!");
                }
                RandomAccessFile randomAccessFile = this.NV;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.NV = new RandomAccessFile(this.tV, "rw");
                this.EV.cl();
                this.EV.zPa();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public long EO() throws IOException {
        if (tV()) {
            this.IlO = this.tV.length();
        } else {
            synchronized (this.MY) {
                int i = 0;
                while (this.IlO == -2147483648L) {
                    i += 15;
                    try {
                        this.MY.wait(5L);
                        if (i > 20000) {
                            return -1L;
                        }
                    } catch (InterruptedException unused) {
                        throw new IOException("total length InterruptException");
                    }
                }
            }
        }
        return this.IlO;
    }

    public void MY() {
        try {
            if (!this.lEW) {
                this.NV.close();
            }
            File file = this.EO;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.tV;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.lEW = true;
    }

    public MY(Context context, com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.Cc = 0L;
        this.NV = null;
        this.EV = eo;
        try {
            this.EO = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.MY(eo.Cc(), eo.cl());
            this.tV = com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.EO(eo.Cc(), eo.cl());
            if (tV()) {
                this.NV = new RandomAccessFile(this.tV, "r");
            } else {
                this.NV = new RandomAccessFile(this.EO, "rw");
            }
            if (!tV()) {
                this.Cc = this.EO.length();
                IlO();
            }
        } catch (Throwable unused) {
            eo.zPa();
        }
    }

    public void IlO() {
        EV.IlO ilO;
        if (com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV() != null) {
            ilO = com.bykv.vk.openvk.IlO.IlO.IlO.EO.tV().MY();
        } else {
            ilO = new EV.IlO("v_cache");
        }
        long jEs = this.EV.es();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ilO.IlO(jEs, timeUnit).MY(this.EV.xF(), timeUnit).EO(this.EV.AXM(), timeUnit);
        EV evIlO = ilO.IlO();
        this.EV.cl();
        evIlO.IlO(new rp.IlO().IlO("RANGE", "bytes=" + this.Cc + "-").MY(this.EV.zPa()).IlO().IlO("videoLoadWhenPlaying").IlO(9).MY()).IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bykv.vk.openvk.IlO.IlO.MY.IlO.IlO.MY.1
            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
                MY.this.IlO(30000, iOException.getMessage());
            }

            @Override // com.bytedance.sdk.component.MY.IlO.EO
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
                Throwable th;
                ea eaVarVCE;
                boolean z;
                long length;
                long j;
                if (bwl == null) {
                    MY.this.IlO(30002, "response is empty");
                    return;
                }
                InputStream inputStreamEO = null;
                try {
                    MY.this.DmF = bwl.tV();
                    if (MY.this.DmF) {
                        eaVarVCE = bwl.vCE();
                        try {
                            if (MY.this.DmF && eaVarVCE != null) {
                                MY.this.IlO = eaVarVCE.IlO() + MY.this.Cc;
                                inputStreamEO = eaVarVCE.EO();
                            }
                            if (inputStreamEO == null) {
                                MY.this.IlO(30003, "input_stream is empty");
                                try {
                                    if (inputStreamEO != null) {
                                        inputStreamEO.close();
                                    }
                                    if (eaVarVCE != null) {
                                        eaVarVCE.close();
                                    }
                                    bwl.close();
                                    if (MY.this.DmF && MY.this.EO.length() == MY.this.IlO) {
                                        MY.this.vCE();
                                        return;
                                    }
                                    return;
                                } catch (Throwable unused) {
                                    return;
                                }
                            }
                            byte[] bArr = new byte[8192];
                            long j2 = MY.this.Cc;
                            long j3 = 0;
                            loop0: while (true) {
                                int i = 0;
                                while (true) {
                                    int i2 = inputStreamEO.read(bArr, i, 8192 - i);
                                    if (i2 == -1) {
                                        break loop0;
                                    }
                                    i += i2;
                                    j3 += (long) i2;
                                    boolean z2 = j3 % 8192 == 0 || j3 == MY.this.IlO - MY.this.Cc;
                                    long unused2 = MY.this.IlO;
                                    long unused3 = MY.this.Cc;
                                    MY.this.EV.cl();
                                    MY.this.EV.zPa();
                                    if (z2) {
                                        synchronized (MY.this.MY) {
                                            com.bykv.vk.openvk.IlO.IlO.MY.tV.MY.IlO(MY.this.NV, bArr, Long.valueOf(j2).intValue(), i, MY.this.EV.cl());
                                        }
                                        j2 += (long) i;
                                    }
                                }
                            }
                            long unused4 = MY.this.Cc;
                            long unused5 = MY.this.IlO;
                            int i3 = (j3 > (MY.this.IlO - MY.this.Cc) ? 1 : (j3 == (MY.this.IlO - MY.this.Cc) ? 0 : -1));
                            MY.this.EV.zPa();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                MY.this.IlO(30001, th.getMessage());
                                try {
                                    if (z) {
                                        if (length == j) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                } catch (Throwable unused6) {
                                    return;
                                }
                            } finally {
                                try {
                                    if (inputStreamEO != null) {
                                        inputStreamEO.close();
                                    }
                                    if (eaVarVCE != null) {
                                        eaVarVCE.close();
                                    }
                                    bwl.close();
                                    if (MY.this.DmF && MY.this.EO.length() == MY.this.IlO) {
                                        MY.this.vCE();
                                    }
                                } catch (Throwable unused7) {
                                }
                            }
                        }
                    } else {
                        MY.this.IlO(bwl.EO(), bwl.Cc());
                        eaVarVCE = null;
                    }
                    try {
                        if (inputStreamEO != null) {
                            inputStreamEO.close();
                        }
                        if (eaVarVCE != null) {
                            eaVarVCE.close();
                        }
                        bwl.close();
                        if (MY.this.DmF && MY.this.EO.length() == MY.this.IlO) {
                            MY.this.vCE();
                        }
                    } catch (Throwable unused8) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    eaVarVCE = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(int i, String str) {
        JSONObject jSONObjectEO;
        this.DmF = false;
        this.Bc = i;
        this.IlO = this.vCE;
        oeT.MY("CSJ_MediaDLPlay", new Object[]{"handleFailResponse: ", Integer.valueOf(i), " ", str});
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = this.EV;
        if (eo == null || !eo.IlO() || (jSONObjectEO = this.EV.EO()) == null) {
            return;
        }
        try {
            jSONObjectEO.put("error_real_code", i);
            jSONObjectEO.put("error_real_msg", str);
        } catch (Throwable th) {
            oeT.IlO("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        }
    }

    public int IlO(long j, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j == this.IlO) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.lEW) {
                synchronized (this.MY) {
                    if (j < Cc()) {
                        this.NV.seek(j);
                        i4 = this.NV.read(bArr, i, i2);
                    } else {
                        i3 += 33;
                        this.MY.wait(33L);
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo = this.EV;
                if (eo != null && eo.IlO() && this.Bc != -100 && (!this.DmF || this.IlO == this.vCE)) {
                    throw new IOException();
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }
}
