package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f171a;
    public final File b;

    public final FileInputStream a() {
        if (this.b.exists()) {
            this.f171a.delete();
            this.b.renameTo(this.f171a);
        }
        return new FileInputStream(this.f171a);
    }

    public final b b() throws IOException {
        if (this.f171a.exists()) {
            if (this.b.exists()) {
                this.f171a.delete();
            } else if (!this.f171a.renameTo(this.b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f171a + " to backup file " + this.b);
            }
        }
        try {
            return new b(this.f171a);
        } catch (FileNotFoundException unused) {
            if (!this.f171a.getParentFile().mkdirs()) {
                throw new IOException("Couldn't create directory " + this.f171a);
            }
            try {
                return new b(this.f171a);
            } catch (FileNotFoundException unused2) {
                throw new IOException("Couldn't create " + this.f171a);
            }
        }
    }

    public c(File file) {
        this.f171a = file;
        this.b = new File(file.getPath() + ".bak");
    }
}
