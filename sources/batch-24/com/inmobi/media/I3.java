package com.inmobi.media;

import com.safedk.android.internal.partials.InMobiFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class I3 {
    public final J3 a;
    public final boolean[] b;
    public boolean c;
    public final /* synthetic */ L3 d;

    public final OutputStream a(int i) {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        H3 h3;
        synchronized (this.d) {
            J3 j3 = this.a;
            if (j3.d != this) {
                throw new IllegalStateException();
            }
            if (!j3.c) {
                this.b[i] = true;
            }
            File fileB = j3.b(i);
            try {
                fileOutputStreamFileOutputStreamCtor = InMobiFilesBridge.fileOutputStreamCtor(fileB);
            } catch (FileNotFoundException unused) {
                this.d.a.mkdirs();
                try {
                    fileOutputStreamFileOutputStreamCtor = InMobiFilesBridge.fileOutputStreamCtor(fileB);
                } catch (FileNotFoundException unused2) {
                    return L3.q;
                }
            }
            h3 = new H3(this, fileOutputStreamFileOutputStreamCtor);
        }
        return h3;
    }

    public I3(L3 l3, J3 j3) {
        this.d = l3;
        this.a = j3;
        this.b = j3.c ? null : new boolean[l3.h];
    }

    public final void a(String str, int i) throws Throwable {
        Throwable th;
        OutputStreamWriter outputStreamWriter = null;
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(a(i), Wc.b);
            try {
                outputStreamWriter2.write(str);
                Wc.a(outputStreamWriter2);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter = outputStreamWriter2;
                Wc.a(outputStreamWriter);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
