package com.bytedance.adsdk.MY.tV;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc {
    private final Cc IlO;

    public Pair<EO, InputStream> IlO(String str) {
        try {
            File fileMY = MY(str);
            if (fileMY == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileMY);
            EO eo = fileMY.getAbsolutePath().endsWith(".zip") ? EO.ZIP : EO.JSON;
            fileMY.getAbsolutePath();
            return new Pair<>(eo, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    private File MY(String str) throws FileNotFoundException {
        File file = new File(IlO(), IlO(str, EO.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(IlO(), IlO(str, EO.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public Bc(Cc cc) {
        this.IlO = cc;
    }

    public File IlO(String str, InputStream inputStream, EO eo) throws IOException {
        File file = new File(IlO(), IlO(str, eo, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public void IlO(String str, EO eo) {
        File file = new File(IlO(), IlO(str, eo, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        file2.toString();
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File IlO() {
        File fileIlO = this.IlO.IlO();
        if (fileIlO.isFile()) {
            fileIlO.delete();
        }
        if (!fileIlO.exists()) {
            fileIlO.mkdirs();
        }
        return fileIlO;
    }

    private static String IlO(String str, EO eo, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? eo.IlO() : eo.EO);
        return sb.toString();
    }
}
