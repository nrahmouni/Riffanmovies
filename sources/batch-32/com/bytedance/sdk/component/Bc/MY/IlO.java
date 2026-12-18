package com.bytedance.sdk.component.Bc.MY;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.MY.IlO.vCE;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO extends EO {
    public File IlO;
    public File MY;
    private volatile boolean NV;

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Cc(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Bc(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long vCE(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public IlO(EV ev) {
        super(ev);
    }

    public void IlO(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.IlO = new File(str, str2);
        this.MY = new File(str, str2 + ".temp");
    }

    public void MY() {
        this.NV = true;
        super.MY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        try {
            this.IlO.delete();
        } catch (Throwable unused) {
        }
        try {
            this.MY.delete();
        } catch (Throwable unused2) {
        }
    }

    public void IlO(final com.bytedance.sdk.component.Bc.IlO.IlO ilO) {
        File file = this.IlO;
        if (file == null || this.MY == null) {
            if (ilO != null) {
                ilO.IlO(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.IlO.length() != 0 && ilO != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.Bc.MY my = new com.bytedance.sdk.component.Bc.MY(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            my.IlO(this.IlO);
            ilO.IlO(this, my);
            return;
        }
        long length = this.MY.length();
        final long j = length >= 0 ? length : 0L;
        rp.IlO ilO2 = new rp.IlO();
        ilO2.IlO((Object) EO());
        MY("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(((EO) this).lEW)) {
            ilO.IlO(this, new IOException("Url is Empty"));
            return;
        }
        try {
            ilO2.MY(((EO) this).lEW);
            if (!TextUtils.isEmpty(((EO) this).Cc)) {
                ilO2.IlO(((EO) this).Cc);
            }
            int i = ((EO) this).vCE;
            if (i > 0) {
                ilO2.IlO(i);
            }
            IlO(ilO2);
            com.bytedance.sdk.component.MY.IlO.MY myIlO = ((EO) this).EO.IlO(ilO2.IlO().MY());
            if (myIlO == null) {
                ilO.IlO(this, new IOException("new call error"));
            } else {
                myIlO.IlO(new com.bytedance.sdk.component.MY.IlO.EO() { // from class: com.bytedance.sdk.component.Bc.MY.IlO.1
                    public void IlO(com.bytedance.sdk.component.MY.IlO.MY my2, IOException iOException) {
                        com.bytedance.sdk.component.Bc.IlO.IlO ilO3 = ilO;
                        if (ilO3 != null) {
                            ilO3.IlO(IlO.this, iOException);
                        }
                        IlO.this.Cc();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r21v1 */
                    /* JADX WARN: Type inference failed for: r21v2 */
                    /* JADX WARN: Type inference failed for: r21v3, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r21v4 */
                    /* JADX WARN: Type inference failed for: r21v5 */
                    /* JADX WARN: Type inference failed for: r21v6 */
                    /* JADX WARN: Type inference failed for: r8v11 */
                    /* JADX WARN: Type inference failed for: r8v12 */
                    /* JADX WARN: Type inference failed for: r8v2 */
                    /* JADX WARN: Type inference failed for: r8v23 */
                    /* JADX WARN: Type inference failed for: r8v24 */
                    /* JADX WARN: Type inference failed for: r8v25 */
                    /* JADX WARN: Type inference failed for: r8v3 */
                    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r8v6 */
                    /* JADX WARN: Type inference failed for: r8v7 */
                    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r8v9 */
                    public void IlO(com.bytedance.sdk.component.MY.IlO.MY my2, bWL bwl) throws IOException {
                        RandomAccessFile randomAccessFile;
                        long j2;
                        Throwable th;
                        byte[] bArr;
                        long j3;
                        int i2;
                        ?? r21;
                        boolean z;
                        if (ilO == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        if (bwl == null) {
                            return;
                        }
                        vCE vceBc = bwl.Bc();
                        if (vceBc != null) {
                            for (int i3 = 0; i3 < vceBc.IlO(); i3++) {
                                map.put(vceBc.IlO(i3), vceBc.MY(i3));
                            }
                        }
                        com.bytedance.sdk.component.Bc.MY my3 = new com.bytedance.sdk.component.Bc.MY(bwl.tV(), bwl.EO(), bwl.Cc(), map, null, bwl.MY(), bwl.IlO());
                        if (bwl.tV()) {
                            long jIlO = bwl.vCE().IlO();
                            if (jIlO <= 0) {
                                jIlO = IlO.vCE(map);
                            }
                            boolean zCc = IlO.Cc(map);
                            int i4 = -1;
                            if (zCc) {
                                jIlO += j;
                                String str = (String) map.get("Content-Range");
                                if (!TextUtils.isEmpty(str)) {
                                    String str2 = "bytes " + j + "-" + (jIlO - 1);
                                    if (TextUtils.indexOf(str, str2) == -1) {
                                        IlO.this.Cc();
                                        ilO.IlO(IlO.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + IlO.this.MY + "]."));
                                        return;
                                    }
                                }
                            }
                            if (jIlO > 0 && IlO.this.MY.exists() && IlO.this.MY.length() == jIlO) {
                                IlO ilO3 = IlO.this;
                                if (ilO3.MY.renameTo(ilO3.IlO)) {
                                    my3.IlO(IlO.this.IlO);
                                    ilO.IlO(IlO.this, my3);
                                    return;
                                } else {
                                    ilO.IlO(IlO.this, new IOException("Rename fail"));
                                    return;
                                }
                            }
                            ?? EO = 0;
                            try {
                                try {
                                    try {
                                        randomAccessFile = new RandomAccessFile(IlO.this.MY, "rw");
                                        try {
                                            if (zCc) {
                                                randomAccessFile.seek(j);
                                                j2 = j;
                                            } else {
                                                randomAccessFile.setLength(0L);
                                                j2 = 0;
                                            }
                                            while (true) {
                                                int i5 = EO.read(bArr, i2, 16384 - i2);
                                                boolean z2 = true;
                                                try {
                                                    if (i5 != i4) {
                                                        i2 += i5;
                                                        ?? r22 = EO;
                                                        j3 += (long) i5;
                                                        if (j3 % 16384 != 0 && j3 != jIlO - j) {
                                                            z2 = false;
                                                        }
                                                        if (z2) {
                                                            randomAccessFile.seek(j2);
                                                            randomAccessFile.write(bArr, 0, i2);
                                                            j2 += (long) i2;
                                                            i2 = 0;
                                                        }
                                                        if (IlO.this.NV) {
                                                            throw new IOException("net is cancel");
                                                        }
                                                        EO = r22;
                                                        i4 = -1;
                                                        r21 = r22;
                                                    } else {
                                                        ?? r23 = EO;
                                                        if (i2 != 0) {
                                                            randomAccessFile.seek(j2);
                                                            z = false;
                                                            randomAccessFile.write(bArr, 0, i2);
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (!zCc) {
                                                            jIlO = IlO.this.MY.length();
                                                        }
                                                        if (jIlO > 0 && IlO.this.MY.exists() && IlO.this.MY.length() == jIlO) {
                                                            IlO ilO4 = IlO.this;
                                                            if (ilO4.MY.renameTo(ilO4.IlO)) {
                                                                my3.IlO(IlO.this.IlO);
                                                                ilO.IlO(IlO.this, my3);
                                                            } else {
                                                                ilO.IlO(IlO.this, new IOException("Rename fail"));
                                                            }
                                                        } else {
                                                            com.bytedance.sdk.component.Bc.IlO.IlO ilO5 = ilO;
                                                            IlO ilO6 = IlO.this;
                                                            StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                                            sb.append(IlO.this.MY.length() == jIlO ? true : z);
                                                            ilO5.IlO(ilO6, new IOException(sb.toString()));
                                                        }
                                                        try {
                                                            r23.close();
                                                        } catch (Throwable unused) {
                                                        }
                                                        try {
                                                            randomAccessFile.close();
                                                            return;
                                                        } catch (Throwable unused2) {
                                                            return;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    EO = r21;
                                                    try {
                                                        ilO.IlO(IlO.this, new IOException(th.getMessage()));
                                                        if (!zCc) {
                                                            IlO.this.Cc();
                                                        }
                                                        try {
                                                            return;
                                                        } catch (Throwable unused3) {
                                                            return;
                                                        }
                                                    } finally {
                                                        if (EO != 0) {
                                                            try {
                                                                EO.close();
                                                            } catch (Throwable unused4) {
                                                            }
                                                        }
                                                        try {
                                                            randomAccessFile.close();
                                                        } catch (Throwable unused5) {
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused6) {
                                        }
                                    } catch (Throwable unused7) {
                                        randomAccessFile = null;
                                    }
                                    bArr = new byte[16384];
                                    j3 = 0;
                                    i2 = 0;
                                    EO = EO;
                                    r21 = bwl;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                EO = bwl.vCE().EO();
                                EO = EO;
                                if (IlO.Bc(map)) {
                                    boolean z3 = EO instanceof GZIPInputStream;
                                    EO = EO;
                                    if (!z3) {
                                        EO = new GZIPInputStream(EO);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            ilO.IlO(IlO.this, my3);
                        }
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            ilO.IlO(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    public com.bytedance.sdk.component.Bc.MY IlO() {
        bWL bwlMY;
        RandomAccessFile randomAccessFile;
        long j;
        InputStream inputStream;
        File file = this.IlO;
        if (file != null && this.MY != null) {
            long j2 = 0;
            if (file.exists() && this.IlO.length() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.component.Bc.MY my = new com.bytedance.sdk.component.Bc.MY(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
                my.IlO(this.IlO);
                return my;
            }
            long length = this.MY.length();
            if (length < 0) {
                length = 0;
            }
            rp.IlO ilO = new rp.IlO();
            ilO.IlO((Object) EO());
            MY("Range", "bytes=" + length + "-");
            if (TextUtils.isEmpty(((EO) this).lEW)) {
                Log.e("DownloadExecutor", "execute: Url is Empty");
                return null;
            }
            try {
                ilO.MY(((EO) this).lEW);
                IlO(ilO);
                try {
                    com.bytedance.sdk.component.MY.IlO.MY myIlO = ((EO) this).EO.IlO(ilO.IlO().MY());
                    if (myIlO == null || (bwlMY = myIlO.MY()) == null || !bwlMY.tV()) {
                        return null;
                    }
                    HashMap map = new HashMap();
                    vCE vceBc = bwlMY.Bc();
                    if (vceBc != null) {
                        for (int i = 0; i < vceBc.IlO(); i++) {
                            map.put(vceBc.IlO(i), vceBc.MY(i));
                        }
                    }
                    com.bytedance.sdk.component.Bc.MY my2 = new com.bytedance.sdk.component.Bc.MY(bwlMY.tV(), bwlMY.EO(), bwlMY.Cc(), map, null, bwlMY.MY(), bwlMY.IlO());
                    long jIlO = bwlMY.vCE().IlO();
                    if (jIlO <= 0) {
                        jIlO = vCE(map);
                    }
                    long length2 = this.MY.length();
                    boolean zCc = Cc(map);
                    int i2 = -1;
                    if (zCc) {
                        jIlO += length2;
                        String str = (String) map.get("Content-Range");
                        if (!TextUtils.isEmpty(str)) {
                            if (TextUtils.indexOf(str, "bytes " + length2 + "-" + (jIlO - 1)) == -1) {
                                Objects.toString(this.MY);
                                Cc();
                                return null;
                            }
                        }
                        j2 = 0;
                    }
                    if (jIlO > j2 && this.MY.exists() && this.MY.length() == jIlO) {
                        if (!this.MY.renameTo(this.IlO)) {
                            return null;
                        }
                        my2.IlO(this.IlO);
                        return my2;
                    }
                    com.bytedance.sdk.component.Bc.MY my3 = my2;
                    try {
                        randomAccessFile = new RandomAccessFile(this.MY, "rw");
                        try {
                            if (zCc) {
                                randomAccessFile.seek(length);
                                j = length;
                            } else {
                                randomAccessFile.setLength(0L);
                                j = 0;
                            }
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        randomAccessFile = null;
                    }
                    try {
                        InputStream inputStreamEO = bwlMY.vCE().EO();
                        try {
                            if (Bc(map) && !(inputStreamEO instanceof GZIPInputStream)) {
                                inputStreamEO = new GZIPInputStream(inputStreamEO);
                            }
                            byte[] bArr = new byte[16384];
                            int i3 = 0;
                            long j3 = 0;
                            while (true) {
                                int i4 = inputStreamEO.read(bArr, i3, 16384 - i3);
                                if (i4 != i2) {
                                    i3 += i4;
                                    com.bytedance.sdk.component.Bc.MY my4 = my3;
                                    j3 += (long) i4;
                                    if (j3 % 16384 == 0 || j3 == jIlO - length) {
                                        randomAccessFile.seek(j);
                                        randomAccessFile.write(bArr, 0, i3);
                                        j += (long) i3;
                                        i3 = 0;
                                    }
                                    if (this.NV) {
                                        throw new IOException("net is cancel");
                                    }
                                    my3 = my4;
                                    i2 = -1;
                                } else {
                                    com.bytedance.sdk.component.Bc.MY my5 = my3;
                                    if (i4 != 0) {
                                        randomAccessFile.seek(j);
                                        randomAccessFile.write(bArr, 0, i3);
                                    }
                                    if (!zCc || length == 0) {
                                        jIlO = this.MY.length();
                                    }
                                    if (jIlO > 0 && this.MY.exists() && this.MY.length() == jIlO) {
                                        if (this.MY.renameTo(this.IlO)) {
                                            my5.IlO(this.IlO);
                                            try {
                                                inputStreamEO.close();
                                            } catch (Throwable unused3) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (Throwable unused4) {
                                            }
                                            return my5;
                                        }
                                        try {
                                            inputStreamEO.close();
                                        } catch (Throwable unused5) {
                                        }
                                        try {
                                            randomAccessFile.close();
                                            return null;
                                        } catch (Throwable unused6) {
                                            return null;
                                        }
                                    }
                                    int i5 = (this.MY.length() > jIlO ? 1 : (this.MY.length() == jIlO ? 0 : -1));
                                    try {
                                        inputStreamEO.close();
                                    } catch (Throwable unused7) {
                                    }
                                    try {
                                        randomAccessFile.close();
                                        return null;
                                    } catch (Throwable unused8) {
                                        return null;
                                    }
                                }
                            }
                        } catch (Throwable unused9) {
                            inputStream = inputStreamEO;
                            if (!zCc) {
                                try {
                                    Cc();
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused10) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused11) {
                                    }
                                }
                            }
                            try {
                                return null;
                            } catch (Throwable unused12) {
                                return null;
                            }
                        }
                    } catch (Throwable unused13) {
                        inputStream = null;
                    }
                } catch (IOException unused14) {
                    Cc();
                    return null;
                }
            } catch (IllegalArgumentException unused15) {
                Log.e("DownloadExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            }
        }
        return null;
    }
}
