package com.bytedance.adsdk.MY.tV;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IlO implements tV {
    private final HttpURLConnection IlO;

    public boolean IlO() {
        try {
            return this.IlO.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    private String IlO(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    public String EO() {
        return this.IlO.getContentType();
    }

    public InputStream MY() throws IOException {
        return this.IlO.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.IlO.disconnect();
    }

    public IlO(HttpURLConnection httpURLConnection) {
        this.IlO = httpURLConnection;
    }

    public String tV() {
        try {
            if (IlO()) {
                return null;
            }
            return "Unable to fetch " + this.IlO.getURL() + ". Failed with " + this.IlO.getResponseCode() + "\n" + IlO(this.IlO);
        } catch (IOException e) {
            return e.getMessage();
        }
    }
}
