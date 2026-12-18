package com.bytedance.sdk.openadsdk.Bc;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.MY.IlO.Cc;
import com.bytedance.sdk.component.MY.IlO.DmF;
import com.bytedance.sdk.component.MY.IlO.EO;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.hp;
import com.bytedance.sdk.component.MY.IlO.rp;
import com.bytedance.sdk.component.MY.IlO.vCE;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements INetWork {
    public EV IlO;
    public EV MY;

    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        Cc.IlO ilO = new Cc.IlO();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                ilO.IlO((String) pair.first, (String) pair.second);
            }
        }
        bWL bwlMY = this.IlO.IlO(new rp.IlO().MY(str).IlO(ilO.IlO()).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }

    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        Throwable th;
        int iEO;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                bWL bwlMY = this.MY.IlO(new rp.IlO().IlO().IlO("gecko").MY(str).MY()).MY();
                iEO = bwlMY.EO();
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(bwlMY.vCE().EO());
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = bufferedInputStream2.read(bArr, 0, 2048);
                            if (i == -1) {
                                CloseableUtils.close(bufferedInputStream2);
                                return;
                            }
                            bufferOutputStream.write(bArr, 0, i);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedInputStream = bufferedInputStream2;
                        throw new RuntimeException("downloadFile failed, code: " + iEO + ", url:" + str + ", caused by:" + e.getMessage(), e);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        CloseableUtils.close(bufferedInputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                iEO = 0;
                e = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private Map<String, String> IlO(vCE vce) {
        if (vce == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < vce.IlO(); i++) {
            map.put(vce.IlO(i), vce.MY(i));
        }
        return map;
    }

    public Response doGet(String str) throws Exception {
        bWL bwlMY = this.IlO.IlO(new rp.IlO().IlO().MY(str).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }

    public void syncDoGet(final String str) {
        this.IlO.IlO(new rp.IlO().IlO().MY(str).IlO("gecko").MY()).IlO(new EO() { // from class: com.bytedance.sdk.openadsdk.Bc.IlO.1
            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, bWL bwl) throws IOException {
            }

            public void IlO(com.bytedance.sdk.component.MY.IlO.MY my, IOException iOException) {
            }
        });
    }

    public IlO() {
        EV.IlO ilO = new EV.IlO();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.IlO = ilO.IlO(10L, timeUnit).MY(10L, timeUnit).EO(10L, timeUnit).IlO();
        this.MY = new EV.IlO().IlO(10L, timeUnit).MY(30L, timeUnit).EO(30L, timeUnit).IlO();
    }

    public Response doPost(String str, String str2) throws Exception {
        bWL bwlMY = this.IlO.IlO(new rp.IlO().MY(str).IlO(hp.IlO(DmF.IlO("application/json; charset=utf-8"), str2)).IlO("gecko").MY()).MY();
        return new Response(IlO(bwlMY.Bc()), bwlMY.EO() == 200 ? bwlMY.vCE().MY() : null, bwlMY.EO(), bwlMY.Cc());
    }
}
