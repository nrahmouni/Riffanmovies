package com.inmobi.media;

import com.google.protobuf.ByteString;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jd implements kd {
    public final AdConfig.VastVideoConfig a;
    public final int b;
    public final int c;
    public final int d;
    public final ArrayList e;
    public String f;
    public String g;
    public final ArrayList h;
    public final ArrayList i;
    public ad j;
    public String k;
    public int l;

    public jd(List list, AdConfig.VastVideoConfig vastVideoConfig) {
        wh.p.g(list, "trackers");
        wh.p.g(vastVideoConfig, "vastVideoConfig");
        this.a = vastVideoConfig;
        this.b = 1048576;
        this.c = ByteString.MAX_READ_FROM_CHUNK_SIZE;
        this.d = 60;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.addAll(list);
        this.e = new ArrayList();
        this.i = new ArrayList();
        this.l = 0;
    }

    public static boolean a(double d, double d2, double d3) {
        return d3 > d && d3 <= d2;
    }

    public final int a() {
        List listSplit;
        String[] strArr;
        String str = this.g;
        if (str != null && (listSplit = new Regex(":").split(str, 0)) != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null && strArr.length > 2) {
            try {
                return (Integer.parseInt(strArr[1]) * this.d) + ((int) Float.parseFloat(strArr[2]));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01db */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2 */
    public final String b() {
        bd bdVar;
        int iA;
        String str = this.f;
        if (str != null) {
            return str;
        }
        k1 k1VarA = Db.a();
        k1VarA.getClass();
        ArrayList<j> arrayListA = R1.a(k1VarA, null, null, null, null, "created_ts DESC ", null, 47);
        ArrayList arrayList = new ArrayList();
        for (j jVar : arrayListA) {
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((j) it.next()).b);
        }
        bd bdVar2 = null;
        if (arrayList2.isEmpty()) {
            bdVar = null;
            break;
        }
        Iterator it2 = this.e.iterator();
        do {
            if (!it2.hasNext()) {
                bdVar = null;
                break;
            }
            bdVar = (bd) it2.next();
        } while (!arrayList2.contains(bdVar.a));
        if (bdVar != null) {
            String str2 = bdVar.a;
            this.f = str2;
            return str2;
        }
        double optimalVastVideoSize = (this.a.getOptimalVastVideoSize() * 2.0d) / ((double) this.b);
        double vastMaxAssetSize = (this.a.getVastMaxAssetSize() * 1.0d) / ((double) this.b);
        for (bd bdVar3 : this.e) {
            try {
                iA = a();
            } catch (ArrayIndexOutOfBoundsException e) {
                w5 w5Var = w5.a;
                d2 d2Var = new d2(e);
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
                iA = 0;
            }
            double d = ((((double) bdVar3.b) * 1.0d) * ((double) iA)) / ((double) this.c);
            bdVar3.c = d;
            if (a(0.0d, optimalVastVideoSize, d)) {
                if (bdVar == null || d > bdVar.c) {
                    bdVar = bdVar3;
                }
            } else if (a(optimalVastVideoSize, vastMaxAssetSize, d) && (bdVar2 == null || d < bdVar2.c)) {
                bdVar2 = bdVar3;
            }
        }
        if (bdVar != null) {
            this.f = bdVar.a;
        } else if (bdVar2 != null) {
            this.f = bdVar2.a;
        }
        String str3 = this.f;
        if (str3 == null || str3.length() == 0) {
            AdConfig.BitRateConfig bitRate = this.a.getBitRate();
            if (bitRate.isBitRateMandatory() || this.e.size() == 0) {
                return this.f;
            }
            CountDownLatch countDownLatch = new CountDownLatch(this.e.size());
            try {
                try {
                    a(bitRate, countDownLatch);
                    countDownLatch.await(bitRate.getHeaderTimeout(), TimeUnit.MILLISECONDS);
                    for (bd bdVar4 : this.e) {
                        double d2 = bdVar4.c;
                        if (a(0.0d, optimalVastVideoSize, d2)) {
                            if (bdVar == null || d2 > bdVar.c) {
                                bdVar = bdVar4;
                            }
                        } else if (a(optimalVastVideoSize, vastMaxAssetSize, d2) && (bdVar2 == null || d2 < bdVar2.c)) {
                            bdVar2 = bdVar4;
                        }
                    }
                    if (bdVar != null) {
                        this.f = bdVar.a;
                    } else if (bdVar2 != null) {
                        this.f = bdVar2.a;
                    }
                } catch (Exception e2) {
                    w5 w5Var2 = w5.a;
                    d2 d2Var2 = new d2(e2);
                    wh.p.g(d2Var2, "event");
                    w5.d.a(d2Var2);
                    for (bd bdVar5 : this.e) {
                        double d3 = bdVar5.c;
                        if (a(0.0d, optimalVastVideoSize, d3)) {
                            if (bdVar == null || d3 > bdVar.c) {
                                bdVar = bdVar5;
                            }
                        } else if (a(optimalVastVideoSize, vastMaxAssetSize, d3) && (bdVar2 == null || d3 < bdVar2.c)) {
                            bdVar2 = bdVar5;
                        }
                    }
                    if (bdVar != null) {
                        this.f = bdVar.a;
                    } else if (bdVar2 != null) {
                        this.f = bdVar2.a;
                    }
                }
            } catch (Throwable th) {
                for (bd bdVar6 : this.e) {
                    double d4 = bdVar6.c;
                    if (a(0.0d, optimalVastVideoSize, d4)) {
                        if (bdVar == null || d4 > bdVar.c) {
                            bdVar = bdVar6;
                        }
                    } else if (a(optimalVastVideoSize, vastMaxAssetSize, d4) && (bdVar2 == null || d4 < bdVar2.c)) {
                        bdVar2 = bdVar6;
                    }
                }
                if (bdVar != null) {
                    this.f = bdVar.a;
                } else if (bdVar2 != null) {
                    this.f = bdVar2.a;
                }
                throw th;
            }
        }
        return this.f;
    }

    public final void a(AdConfig.BitRateConfig bitRateConfig, CountDownLatch countDownLatch) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            new dd((bd) it.next(), bitRateConfig.getHeaderTimeout(), countDownLatch).a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jd(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, AdConfig.VastVideoConfig vastVideoConfig) {
        this(arrayList, vastVideoConfig);
        wh.p.g(arrayList, "trackers");
        wh.p.g(arrayList2, "companionAds");
        wh.p.g(vastVideoConfig, "vastVideoConfig");
        if (!arrayList2.isEmpty()) {
            this.i = new ArrayList(arrayList2);
        }
        if (str != null) {
            this.e.add(new bd(str, 1000));
        }
        this.f = str;
        this.g = str2;
        this.k = str3;
    }
}
