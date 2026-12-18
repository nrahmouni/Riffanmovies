package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class zzaqq implements zzapu {
    public final zzaqs zza;
    private final zzaqp zzb;

    public zzaqq(zzaqp zzaqpVar) {
        zzaqs zzaqsVar = new zzaqs(4096);
        this.zzb = zzaqpVar;
        this.zza = zzaqsVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:101:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:103:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:117:0x0230 */
    /* JADX WARN: Code duplicated, block: B:144:0x0287 */
    /* JADX WARN: Code duplicated, block: B:145:0x0281 */
    /* JADX WARN: Code duplicated, block: B:96:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:98:0x01d3 */
    @Override // com.google.android.gms.internal.ads.zzapu
    public zzapx zza(zzaqb zzaqbVar) throws Throwable {
        IOException e;
        zzaqz zzaqzVarZza;
        byte[] bArr;
        int iZzb;
        zzard zzardVar;
        zzapx zzapxVar;
        zzard zzardVar2;
        zzapp zzappVarZzy;
        int iZzb2;
        Map mapEmptyMap;
        byte[] byteArray;
        Throwable th;
        byte[] bArrZzb;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                zzapk zzapkVarZzd = zzaqbVar.zzd();
                if (zzapkVarZzd == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str = zzapkVarZzd.zzb;
                    if (str != null) {
                        map.put("If-None-Match", str);
                    }
                    long j = zzapkVarZzd.zzd;
                    if (j > 0) {
                        map.put("If-Modified-Since", zzaqy.zzc(j));
                    }
                    mapEmptyMap = map;
                }
                zzaqzVarZza = this.zzb.zza(zzaqbVar, mapEmptyMap);
                try {
                    int iZzb3 = zzaqzVarZza.zzb();
                    List listZzd = zzaqzVarZza.zzd();
                    if (iZzb3 == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        zzapk zzapkVarZzd2 = zzaqbVar.zzd();
                        if (zzapkVarZzd2 == null) {
                            return new zzapx(304, (byte[]) null, true, jElapsedRealtime2, listZzd);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listZzd.isEmpty()) {
                            Iterator it = listZzd.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((zzapt) it.next()).zza());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listZzd);
                        List list = zzapkVarZzd2.zzh;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (zzapt zzaptVar : zzapkVarZzd2.zzh) {
                                    if (!treeSet.contains(zzaptVar.zza())) {
                                        arrayList.add(zzaptVar);
                                    }
                                }
                            }
                        } else if (!zzapkVarZzd2.zzg.isEmpty()) {
                            for (Map.Entry entry : zzapkVarZzd2.zzg.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new zzapt((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new zzapx(304, zzapkVarZzd2.zza, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamZzc = zzaqzVarZza.zzc();
                    if (inputStreamZzc != null) {
                        int iZza = zzaqzVarZza.zza();
                        zzaqs zzaqsVar = this.zza;
                        zzarf zzarfVar = new zzarf(zzaqsVar, iZza);
                        try {
                            bArrZzb = zzaqsVar.zzb(1024);
                            while (true) {
                                try {
                                    int i = inputStreamZzc.read(bArrZzb);
                                    if (i == -1) {
                                        break;
                                    }
                                    zzarfVar.write(bArrZzb, 0, i);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        inputStreamZzc.close();
                                    } catch (IOException unused) {
                                        zzaqn.zzd("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzaqsVar.zza(bArrZzb);
                                    zzarfVar.close();
                                    throw th;
                                }
                            }
                            byteArray = zzarfVar.toByteArray();
                            try {
                                inputStreamZzc.close();
                            } catch (IOException unused2) {
                                zzaqn.zzd("Error occurred when closing InputStream", new Object[0]);
                            }
                            zzaqsVar.zza(bArrZzb);
                            zzarfVar.close();
                        } catch (Throwable th3) {
                            th = th3;
                            bArrZzb = null;
                        }
                    } else {
                        byteArray = new byte[0];
                    }
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (zzaqn.zzb || jElapsedRealtime3 > 3000) {
                            Object[] objArr = new Object[5];
                            objArr[0] = zzaqbVar;
                            objArr[1] = Long.valueOf(jElapsedRealtime3);
                            objArr[2] = byteArray != null ? Integer.valueOf(byteArray.length) : "null";
                            objArr[3] = Integer.valueOf(iZzb3);
                            objArr[4] = Integer.valueOf(zzaqbVar.zzy().zza());
                            zzaqn.zza("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                        }
                        if (iZzb3 < 200 || iZzb3 > 299) {
                            throw new IOException();
                        }
                        return new zzapx(iZzb3, byteArray, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzd);
                    } catch (IOException e2) {
                        e = e2;
                        bArr = byteArray;
                        if (e instanceof SocketTimeoutException) {
                            zzardVar = new zzard("socket", new zzaqj(), null);
                        } else {
                            if (!(e instanceof MalformedURLException)) {
                                throw new RuntimeException("Bad URL ".concat(String.valueOf(zzaqbVar.zzk())), e);
                            }
                            if (zzaqzVarZza != null) {
                                throw new zzapy(e);
                            }
                            iZzb = zzaqzVarZza.zzb();
                            zzaqn.zzb("Unexpected response code %d for %s", Integer.valueOf(iZzb), zzaqbVar.zzk());
                            if (bArr != null) {
                                zzapxVar = new zzapx(iZzb, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaqzVarZza.zzd());
                                if (iZzb == 401 && iZzb != 403) {
                                    if (iZzb < 400 || iZzb > 499) {
                                        throw new zzaqi(zzapxVar);
                                    }
                                    throw new zzapo(zzapxVar);
                                }
                                zzardVar = new zzard("auth", new zzapj(zzapxVar), null);
                            } else {
                                zzardVar = new zzard("network", new zzapw(), null);
                            }
                        }
                        zzardVar2 = zzardVar;
                        zzappVarZzy = zzaqbVar.zzy();
                        iZzb2 = zzaqbVar.zzb();
                        try {
                            zzappVarZzy.zzc(zzardVar2.zzb);
                            zzaqbVar.zzm(String.format("%s-retry [timeout=%s]", zzardVar2.zza, Integer.valueOf(iZzb2)));
                        } catch (zzaqk e3) {
                            zzaqbVar.zzm(String.format("%s-timeout-giveup [timeout=%s]", zzardVar2.zza, Integer.valueOf(iZzb2)));
                            throw e3;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    bArr = null;
                    if (e instanceof SocketTimeoutException) {
                        zzardVar = new zzard("socket", new zzaqj(), null);
                    } else {
                        if (!(e instanceof MalformedURLException)) {
                            throw new RuntimeException("Bad URL ".concat(String.valueOf(zzaqbVar.zzk())), e);
                        }
                        if (zzaqzVarZza != null) {
                            throw new zzapy(e);
                        }
                        iZzb = zzaqzVarZza.zzb();
                        zzaqn.zzb("Unexpected response code %d for %s", Integer.valueOf(iZzb), zzaqbVar.zzk());
                        if (bArr != null) {
                            zzapxVar = new zzapx(iZzb, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaqzVarZza.zzd());
                            if (iZzb == 401) {
                            }
                            zzardVar = new zzard("auth", new zzapj(zzapxVar), null);
                        } else {
                            zzardVar = new zzard("network", new zzapw(), null);
                        }
                    }
                    zzardVar2 = zzardVar;
                    zzappVarZzy = zzaqbVar.zzy();
                    iZzb2 = zzaqbVar.zzb();
                    try {
                        zzappVarZzy.zzc(zzardVar2.zzb);
                        zzaqbVar.zzm(String.format("%s-retry [timeout=%s]", zzardVar2.zza, Integer.valueOf(iZzb2)));
                    } catch (zzaqk e5) {
                        zzaqbVar.zzm(String.format("%s-timeout-giveup [timeout=%s]", zzardVar2.zza, Integer.valueOf(iZzb2)));
                        throw e5;
                    }
                }
            } catch (IOException e6) {
                e = e6;
                zzaqzVarZza = null;
            }
            zzaqbVar.zzm(String.format("%s-retry [timeout=%s]", zzardVar2.zza, Integer.valueOf(iZzb2)));
        }
    }
}
