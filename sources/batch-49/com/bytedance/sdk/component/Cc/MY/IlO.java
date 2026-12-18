package com.bytedance.sdk.component.Cc.MY;

import android.util.Log;
import com.bytedance.sdk.component.Cc.Cc;
import com.bytedance.sdk.component.utils.NV;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements com.bytedance.sdk.component.Cc.tV<EO> {
    private Map<String, String> IlO(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public EO<byte[]> IlO(Cc cc) throws Throwable {
        Throwable th;
        IOException e;
        InputStream inputStreamUrlConnectionGetInputStream;
        MalformedURLException e2;
        ByteArrayOutputStream byteArrayOutputStream;
        String message;
        int i = 0;
        InputStream inputStream = null;
        byteArray = null;
        byte[] byteArray = null;
        Map<String, String> mapIlO = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cc.IlO()).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStreamUrlConnectionGetInputStream = PangleNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        while (true) {
                            try {
                                int i2 = inputStreamUrlConnectionGetInputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i2);
                            } catch (MalformedURLException e3) {
                                e2 = e3;
                                byteArray = null;
                            } catch (IOException e4) {
                                e = e4;
                                byteArray = null;
                            }
                            Log.w("InternalHttpClient", "MalformedURLException:" + e2.getMessage());
                            message = e2.getMessage();
                            NV.IlO(inputStreamUrlConnectionGetInputStream);
                            NV.IlO(byteArrayOutputStream);
                            return new EO<>(i, byteArray, message, mapIlO);
                        }
                        mapIlO = cc.MY() ? IlO(httpURLConnection) : null;
                        NV.IlO(inputStreamUrlConnectionGetInputStream);
                        NV.IlO(byteArrayOutputStream);
                        message = "success";
                    } catch (MalformedURLException e5) {
                        e2 = e5;
                        Log.w("InternalHttpClient", "MalformedURLException:" + e2.getMessage());
                        message = e2.getMessage();
                        NV.IlO(inputStreamUrlConnectionGetInputStream);
                        NV.IlO(byteArrayOutputStream);
                    } catch (IOException e6) {
                        e = e6;
                        Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                        message = e.getMessage();
                        NV.IlO(inputStreamUrlConnectionGetInputStream);
                        NV.IlO(byteArrayOutputStream);
                    }
                    i = 200;
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (MalformedURLException e7) {
                    e2 = e7;
                    byteArrayOutputStream = null;
                } catch (IOException e8) {
                    e = e8;
                    byteArrayOutputStream = null;
                    Log.w("InternalHttpClient", "IOException:" + e.getMessage());
                    message = e.getMessage();
                    NV.IlO(inputStreamUrlConnectionGetInputStream);
                    NV.IlO(byteArrayOutputStream);
                    return new EO<>(i, byteArray, message, mapIlO);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamUrlConnectionGetInputStream;
                    NV.IlO(inputStream);
                    NV.IlO(0);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (MalformedURLException e9) {
            e2 = e9;
            inputStreamUrlConnectionGetInputStream = null;
        } catch (IOException e10) {
            e = e10;
            inputStreamUrlConnectionGetInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            NV.IlO(inputStream);
            NV.IlO(0);
            throw th;
        }
        return new EO<>(i, byteArray, message, mapIlO);
    }
}
