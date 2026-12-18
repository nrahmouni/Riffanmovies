package com.fyber.inneractive.sdk.network;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class D {
    public final Context a;
    public final com.fyber.inneractive.sdk.cache.a b;
    public SharedPreferences c;

    public final com.fyber.inneractive.sdk.cache.l a() throws Throwable {
        try {
            if (!this.b.d()) {
                new C();
                return new com.fyber.inneractive.sdk.cache.l();
            }
            Object objA = this.b.a(a(this.b.c()));
            if (this.c == null) {
                this.c = this.a.getSharedPreferences("IAConfigurationPreferences", 0);
            }
            return new com.fyber.inneractive.sdk.cache.l(objA, this.c.getString(this.b.b(), null));
        } catch (Exception unused) {
            if (this.c == null) {
                this.c = this.a.getSharedPreferences("IAConfigurationPreferences", 0);
            }
            this.c.edit().remove(this.b.b()).apply();
            return new com.fyber.inneractive.sdk.cache.l();
        }
    }

    public D(Context context, com.fyber.inneractive.sdk.cache.a aVar) {
        this.a = context;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073 */
    /* JADX WARN: Multi-variable type inference failed */
    public final String a(String str) throws Throwable {
        Throwable th;
        Exception e;
        FileInputStream fileInputStreamOpenFileInput;
        IAlog.a("reading local file: %s", new Object[]{str});
        AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream = 0;
        str = null;
        str = null;
        String str2 = null;
        try {
            try {
                fileInputStreamOpenFileInput = this.a.openFileInput(str);
                try {
                    byte[] bArr = new byte[fileInputStreamOpenFileInput.available()];
                    fileInputStreamOpenFileInput.read(bArr);
                    String str3 = new String(bArr, "UTF-8");
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (Exception e2) {
                        IAlog.f("Failed closing local file: %s", new Object[]{e2.getMessage()});
                    }
                    str2 = str3;
                } catch (Exception e3) {
                    e = e3;
                    if (e instanceof FileNotFoundException) {
                        throw new FileNotFoundException();
                    }
                    IAlog.a("Failed reading local file: %s", new Object[]{e.getMessage()});
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Exception e4) {
                            IAlog.f("Failed closing local file: %s", new Object[]{e4.getMessage()});
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                autoCloseInputStream = "reading local file: %s";
                if (autoCloseInputStream != 0) {
                    try {
                        autoCloseInputStream.close();
                    } catch (Exception e5) {
                        IAlog.f("Failed closing local file: %s", new Object[]{e5.getMessage()});
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th3) {
            th = th3;
            if (autoCloseInputStream != 0) {
                try {
                    autoCloseInputStream.close();
                } catch (Exception e7) {
                    IAlog.f("Failed closing local file: %s", new Object[]{e7.getMessage()});
                }
            }
            throw th;
        }
        IAlog.a("local file %s read successfully", new Object[]{str});
        return str2;
    }
}
