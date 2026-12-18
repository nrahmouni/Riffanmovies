package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import com.bytedance.sdk.component.MY.IlO.ea;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DmF extends ea {
    public HttpURLConnection IlO;
    public InputStream MY;

    public DmF(HttpURLConnection httpURLConnection) throws IOException {
        this.IlO = httpURLConnection;
        this.MY = new Bc(PangleNetworkBridge.urlConnectionGetInputStream(httpURLConnection), httpURLConnection);
    }

    public com.bytedance.sdk.component.MY.IlO.DmF Cc() {
        if (this.IlO.getContentType() != null) {
            return com.bytedance.sdk.component.MY.IlO.DmF.IlO(this.IlO.getContentType());
        }
        return null;
    }

    public InputStream EO() {
        return this.MY;
    }

    public long IlO() {
        try {
            return this.IlO.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public String MY() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.MY));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.MY.close();
            PangleNetworkBridge.httpUrlConnectionDisconnect(this.IlO);
        } catch (Exception unused) {
        }
    }

    public byte[] tV() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = this.MY.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public DmF(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.IlO = httpURLConnection;
        this.MY = new Bc(inputStream, httpURLConnection);
    }
}
