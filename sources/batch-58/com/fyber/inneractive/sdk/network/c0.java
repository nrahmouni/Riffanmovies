package com.fyber.inneractive.sdk.network;

import android.util.Base64;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c0 extends U {
    public final String p;

    public final int e() {
        return 0;
    }

    public final boolean s() {
        return false;
    }

    public c0(E e, String str, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(e, G.c.a(), rVar);
        this.p = str;
    }

    public O a(l lVar, Map map, int i) {
        O o = new O();
        try {
            InputStream inputStream = lVar.c;
            List list = map != null ? (List) map.get("Content-Type") : null;
            String str = list != null ? (String) list.get(0) : null;
            ByteBuffer byteBufferAllocateDirect = (ByteBuffer) com.fyber.inneractive.sdk.util.f.b.a.poll();
            if (byteBufferAllocateDirect == null) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(16384);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArrArray = (byteBufferAllocateDirect == null || !byteBufferAllocateDirect.hasArray()) ? new byte[8192] : byteBufferAllocateDirect.array();
            while (true) {
                int i2 = inputStream.read(bArrArray, 0, bArrArray.length);
                if (i2 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArrArray, 0, i2);
            }
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            com.fyber.inneractive.sdk.util.t.b(byteArrayOutputStream);
            com.fyber.inneractive.sdk.util.f.b.a.offer(byteBufferAllocateDirect);
            String strEncodeToString = Base64.encodeToString(byteArray, 0);
            if (str == null) {
                str = "image/png";
            }
            o.a = "data:" + str + ";base64, " + strEncodeToString;
        } catch (Exception unused) {
            IAlog.a("failed to fetch and encode the image.", new Object[0]);
        }
        return o;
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
}
