package com.fyber.inneractive.sdk.network;

import android.os.Environment;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.internal.partials.DTExchangeFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b0 extends U {
    public final String p;

    public final O a(l lVar, Map map, int i) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        String string;
        O o = new O();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                InputStream inputStream = lVar.c;
                File file = new File(Environment.getExternalStorageDirectory(), "Pictures");
                file.mkdirs();
                String strA = a(URI.create(this.p), map);
                if (TextUtils.isEmpty(strA)) {
                    string = null;
                } else {
                    File file2 = new File(file, strA);
                    string = file2.toString();
                    fileOutputStreamFileOutputStreamCtor = DTExchangeFilesBridge.fileOutputStreamCtor(file2);
                    try {
                        com.fyber.inneractive.sdk.util.t.a(inputStream, fileOutputStreamFileOutputStreamCtor);
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    } catch (Exception unused) {
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        IAlog.a("failed to download and save the image file.", new Object[0]);
                    } catch (Throwable th2) {
                        th = th2;
                        com.fyber.inneractive.sdk.util.t.b(fileOutputStreamFileOutputStreamCtor);
                        throw th;
                    }
                }
                o.a = string;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStreamFileOutputStreamCtor = null;
            }
        } catch (Exception unused2) {
        }
        com.fyber.inneractive.sdk.util.t.b(fileOutputStream);
        return o;
    }

    public final int e() {
        return 0;
    }

    public final boolean s() {
        return false;
    }

    public b0(com.fyber.inneractive.sdk.web.x xVar, String str, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(xVar, G.c.a(), rVar);
        this.p = str;
    }

    public final M k() {
        return M.GET;
    }

    public final g0 m() {
        return g0.LOW;
    }

    public final String p() {
        return this.p;
    }

    public static String a(URI uri, Map map) {
        String path = uri.getPath();
        if (path == null) {
            return null;
        }
        String name = new File(path).getName();
        List list = map != null ? (List) map.get("Content-Type") : null;
        String str = list != null ? (String) list.get(0) : null;
        if (str == null) {
            return name;
        }
        for (String str2 : str.split(";")) {
            if (str2.contains("image/")) {
                String str3 = "." + str2.split("/")[1];
                if (name.endsWith(str3)) {
                    return name;
                }
                return name + str3;
            }
        }
        return name;
    }
}
