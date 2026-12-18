package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.hp;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements com.bytedance.sdk.component.MY.IlO.MY {
    private static List<Object> tV;
    private AtomicBoolean EO = new AtomicBoolean(false);
    public rp IlO;
    public com.bytedance.sdk.component.MY.IlO.tV MY;

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public rp IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public bWL MY() throws IOException {
        List list;
        com.bytedance.sdk.component.EO.IlO.IlO ilO;
        rp rpVar = this.IlO;
        if (rpVar != null && (ilO = rpVar.MY) != null) {
            if (ilO.bWL() == 0) {
                this.IlO.MY.ea();
            }
            this.IlO.MY.IlO();
        }
        this.MY.EO().remove(this);
        this.MY.tV().add(this);
        com.bytedance.sdk.component.MY.IlO.tV tVVar = this.MY;
        if ((tVVar instanceof vCE) && (tVVar.EO().size() + this.MY.tV().size() > this.MY.IlO() || this.EO.get())) {
            this.MY.tV().remove(this);
            return new lEW(lEW.IlO, "Maximum number of requests exceeded", this.IlO);
        }
        try {
            EV ev = this.IlO.IlO;
            if (ev == null || (list = ev.IlO) == null || list.size() <= 0) {
                return IlO(this.IlO);
            }
            ArrayList arrayList = new ArrayList(this.IlO.IlO.IlO);
            arrayList.add(new com.bytedance.sdk.component.MY.IlO.lEW() { // from class: com.bytedance.sdk.component.MY.IlO.IlO.IlO.MY.1
                public bWL IlO(com.bytedance.sdk.component.MY.IlO.lEW.IlO ilO2) throws IOException {
                    return MY.this.IlO(ilO2.IlO());
                }
            });
            return ((com.bytedance.sdk.component.MY.IlO.lEW) arrayList.get(0)).IlO(new EO(arrayList, this.IlO));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    static {
        try {
            tV = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                tV.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                tV.add(enumValueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean Cc() {
        if (this.IlO.tV() == null) {
            return false;
        }
        return this.IlO.tV().containsKey("Content-Type");
    }

    private boolean IlO(hp hpVar) {
        rp rpVar;
        byte[] bArr;
        return hpVar != null && (rpVar = this.IlO) != null && "POST".equalsIgnoreCase(rpVar.EO()) && hpVar.vCE == hp.IlO.MY && (bArr = hpVar.Cc) != null && bArr.length > 0;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public void EO() {
        this.EO.set(true);
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.MY.IlO.MY clone() {
        return new MY(this.IlO, this.MY);
    }

    public MY(rp rpVar, com.bytedance.sdk.component.MY.IlO.tV tVVar) {
        this.IlO = rpVar;
        this.MY = tVVar;
    }

    public bWL IlO(rp rpVar) throws IOException {
        return IlO(rpVar, com.bytedance.sdk.component.Bc.IlO.Cc());
    }

    public bWL IlO(rp rpVar, boolean z) throws IOException {
        Exception e;
        HttpURLConnection httpURLConnection;
        IOException e2;
        String strIlO;
        int iHttpUrlConnectionGetResponseCode = lEW.IlO;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(rpVar.MY().IlO().toString()).openConnection();
                try {
                    if (z && !"setting".equals(rpVar.vCE()) && !"gecko".equals(rpVar.vCE()) && !"load_ug_t".equals(rpVar.vCE())) {
                        IlO(httpURLConnection);
                    }
                    if (rpVar.tV() != null && rpVar.tV().size() > 0) {
                        for (Map.Entry entry : rpVar.tV().entrySet()) {
                            String str = (String) entry.getKey();
                            for (String str2 : (List) entry.getValue()) {
                                if ("_disable_retry".equals(str) && "1".equals(str2)) {
                                    MY(httpURLConnection);
                                } else {
                                    httpURLConnection.addRequestProperty(str, str2);
                                }
                            }
                        }
                    }
                    EV ev = rpVar.IlO;
                    if (ev != null) {
                        TimeUnit timeUnit = ev.EO;
                        if (timeUnit != null) {
                            httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(ev.MY));
                        }
                        EV ev2 = rpVar.IlO;
                        if (ev2.EO != null) {
                            httpURLConnection.setReadTimeout((int) ev2.Cc.toMillis(ev2.tV));
                        }
                    }
                    if (rpVar.lEW() == null) {
                        httpURLConnection.setRequestMethod("GET");
                    } else {
                        if (!Cc() && rpVar.lEW().EO != null) {
                            httpURLConnection.addRequestProperty("Content-Type", rpVar.lEW().EO.IlO());
                        }
                        httpURLConnection.setRequestMethod(rpVar.EO());
                        if ("POST".equalsIgnoreCase(rpVar.EO())) {
                            OutputStream outputStreamUrlConnectionGetOutputStream = PangleNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
                            if (IlO(rpVar.lEW())) {
                                outputStreamUrlConnectionGetOutputStream.write(rpVar.lEW().Cc);
                            } else if (MY(rpVar.lEW())) {
                                outputStreamUrlConnectionGetOutputStream.write(rpVar.lEW().tV.getBytes());
                            }
                            outputStreamUrlConnectionGetOutputStream.flush();
                            outputStreamUrlConnectionGetOutputStream.close();
                        }
                    }
                    com.bytedance.sdk.component.EO.IlO.IlO ilO = rpVar.MY;
                    if (ilO != null) {
                        ilO.MY();
                    }
                    httpURLConnection.connect();
                    com.bytedance.sdk.component.EO.IlO.IlO ilO2 = rpVar.MY;
                    if (ilO2 != null) {
                        ilO2.EO();
                    }
                    iHttpUrlConnectionGetResponseCode = PangleNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    com.bytedance.sdk.component.EO.IlO.IlO ilO3 = rpVar.MY;
                    if (ilO3 != null) {
                        ilO3.Cc();
                    }
                    if (this.EO.get()) {
                        PangleNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        this.MY.tV().remove(this);
                        strIlO = "internal error";
                        return new lEW(iHttpUrlConnectionGetResponseCode, strIlO, rpVar);
                    }
                    lEW lew = new lEW(httpURLConnection, rpVar);
                    this.MY.tV().remove(this);
                    return lew;
                } catch (IOException e3) {
                    e2 = e3;
                    if (iHttpUrlConnectionGetResponseCode == -1 && z) {
                        bWL bwlIlO = IlO(rpVar, false);
                        this.MY.tV().remove(this);
                        return bwlIlO;
                    }
                    strIlO = IlO(httpURLConnection, e2);
                    this.MY.tV().remove(this);
                } catch (Exception e4) {
                    e = e4;
                    httpURLConnection2 = httpURLConnection;
                    strIlO = IlO(httpURLConnection2, e);
                    this.MY.tV().remove(this);
                }
            } catch (Throwable th) {
                this.MY.tV().remove(this);
                throw th;
            }
        } catch (IOException e5) {
            httpURLConnection = null;
            e2 = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }

    private boolean MY(hp hpVar) {
        rp rpVar;
        return (hpVar == null || (rpVar = this.IlO) == null || !"POST".equalsIgnoreCase(rpVar.EO()) || hpVar.vCE != hp.IlO.IlO || TextUtils.isEmpty(hpVar.tV)) ? false : true;
    }

    private static void MY(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private static String IlO(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void IlO(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (tV.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, tV);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.component.MY.IlO.MY
    public void IlO(final com.bytedance.sdk.component.MY.IlO.EO eo) {
        com.bytedance.sdk.component.EO.IlO.IlO ilO;
        rp rpVar = this.IlO;
        if (rpVar != null && (ilO = rpVar.MY) != null) {
            ilO.ea();
        }
        this.MY.MY().submit(new com.bytedance.sdk.component.lEW.EO.MY(this.IlO.Bc(), this.IlO.vCE()) { // from class: com.bytedance.sdk.component.MY.IlO.IlO.IlO.MY.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bWL bwlMY = MY.this.MY();
                    if (bwlMY == null) {
                        eo.IlO(MY.this, new IOException("response is null"));
                    } else {
                        eo.IlO(MY.this, bwlMY);
                    }
                } catch (IOException e) {
                    eo.IlO(MY.this, e);
                }
            }
        });
    }
}
