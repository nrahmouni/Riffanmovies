package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.annotation.RequiresApi;
import ih.s;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import vh.l;
import wh.n;
import wh.p;

/* JADX INFO: compiled from: AtomicFile.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class AtomicFileKt {
    @RequiresApi(17)
    public static final byte[] readBytes(android.util.AtomicFile atomicFile) throws IOException {
        p.g(atomicFile, "<this>");
        byte[] fully = atomicFile.readFully();
        p.f(fully, "readFully()");
        return fully;
    }

    @RequiresApi(17)
    public static final String readText(android.util.AtomicFile atomicFile, Charset charset) throws IOException {
        p.g(atomicFile, "<this>");
        p.g(charset, "charset");
        byte[] fully = atomicFile.readFully();
        p.f(fully, "readFully()");
        return new String(fully, charset);
    }

    public static /* synthetic */ String readText$default(android.util.AtomicFile atomicFile, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = fi.c.b;
        }
        return readText(atomicFile, charset);
    }

    @RequiresApi(17)
    public static final void tryWrite(android.util.AtomicFile atomicFile, l<? super FileOutputStream, s> lVar) throws IOException {
        p.g(atomicFile, "<this>");
        p.g(lVar, "block");
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            p.f(fileOutputStreamStartWrite, "stream");
            lVar.invoke(fileOutputStreamStartWrite);
            n.b(1);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } finally {
            n.b(1);
            atomicFile.failWrite(fileOutputStreamStartWrite);
            n.a(1);
        }
    }

    @RequiresApi(17)
    public static final void writeBytes(android.util.AtomicFile atomicFile, byte[] bArr) throws IOException {
        p.g(atomicFile, "<this>");
        p.g(bArr, "array");
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            p.f(fileOutputStreamStartWrite, "stream");
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    @RequiresApi(17)
    public static final void writeText(android.util.AtomicFile atomicFile, String str, Charset charset) throws IOException {
        p.g(atomicFile, "<this>");
        p.g(str, "text");
        p.g(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        p.f(bytes, "this as java.lang.String).getBytes(charset)");
        writeBytes(atomicFile, bytes);
    }

    public static /* synthetic */ void writeText$default(android.util.AtomicFile atomicFile, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = fi.c.b;
        }
        writeText(atomicFile, str, charset);
    }
}
