package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.ea;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW extends bWL {
    public static int IlO = -1;
    public String Cc;
    public rp EO;
    public HttpURLConnection MY;
    public int tV;

    public lEW(HttpURLConnection httpURLConnection, rp rpVar) {
        this.tV = IlO;
        this.MY = httpURLConnection;
        this.EO = rpVar;
    }

    public long IlO() {
        return 0L;
    }

    public long MY() {
        return 0L;
    }

    public String toString() {
        return "";
    }

    public com.bytedance.sdk.component.MY.IlO.vCE Bc() {
        if (this.MY == null) {
            return new com.bytedance.sdk.component.MY.IlO.vCE(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.MY.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || EO() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.MY.IlO.vCE((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public String Cc() throws IOException {
        return !TextUtils.isEmpty(this.Cc) ? this.Cc : this.MY.getResponseMessage();
    }

    public rp DmF() {
        return this.EO;
    }

    public int EO() {
        try {
            return PangleNetworkBridge.httpUrlConnectionGetResponseCode(this.MY);
        } catch (Exception unused) {
            return this.tV;
        }
    }

    public ea vCE() {
        DmF dmF;
        com.bytedance.sdk.component.EO.IlO.IlO ilO;
        com.bytedance.sdk.component.EO.IlO.IlO ilO2;
        rp rpVar = this.EO;
        if (rpVar != null && (ilO2 = rpVar.MY) != null) {
            ilO2.EV();
        }
        DmF dmF2 = null;
        try {
            dmF = new DmF(this.MY);
        } catch (Exception unused) {
            try {
                HttpURLConnection httpURLConnection = this.MY;
                dmF = new DmF(httpURLConnection, httpURLConnection.getErrorStream());
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        dmF2 = dmF;
        rp rpVar2 = this.EO;
        if (rpVar2 != null && (ilO = rpVar2.MY) != null) {
            ilO.hp();
        }
        return dmF2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            vCE().close();
        } catch (Exception unused) {
        }
    }

    public com.bytedance.sdk.component.MY.IlO.NV lEW() {
        if (DmF() != null && DmF().MY != null) {
            return new com.bytedance.sdk.component.MY.IlO.NV(DmF().MY);
        }
        return null;
    }

    public boolean tV() {
        if (EO() >= 200 && EO() < 300) {
            return true;
        }
        return false;
    }

    public lEW(int i, String str, rp rpVar) {
        this.Cc = str;
        this.EO = rpVar;
        this.tV = i;
    }
}
