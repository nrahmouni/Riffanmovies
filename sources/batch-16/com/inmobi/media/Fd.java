package com.inmobi.media;

import android.content.Context;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Fd {
    public static final Fd a = new Fd();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final AdConfig.WebAssetCacheConfig c;
    public static final Cd d;

    /* JADX WARN: Code duplicated, block: B:109:0x0227 */
    /* JADX WARN: Code duplicated, block: B:114:0x0247 */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:41:0x00db */
    /* JADX WARN: Code duplicated, block: B:63:0x017a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01fe: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:99:0x01fc */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0205: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:100:0x0203 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0200: MOVE (r6 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:99:0x01fc */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0207: MOVE (r6 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:100:0x0203 */
    /* JADX WARN: Type inference failed for: r17v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final WebResourceResponse a(String str, f5 f5Var) {
        Exception e;
        ?? r7;
        ?? r4;
        ?? r8;
        ?? r6;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str2;
        Object obj5;
        Pair pairA;
        long length;
        Integer num;
        FutureTask futureTask;
        Object obj6;
        FutureTask futureTask2;
        ?? r3 = "latency";
        wh.p.g(str, "url");
        Cd cd = d;
        if (cd == null || cd.a == null) {
            if (f5Var == null) {
                return null;
            }
            ((g5) f5Var).b("WebResourceHandler", "WebAsset Cache Helper was not Initialized. " + cd + " for URL: " + str);
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            ?? A = y2.a(fileExtensionFromUrl);
            try {
                String mimeTypeFromExtension = A != 0 ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
                if (mimeTypeFromExtension == null || mimeTypeFromExtension.length() == 0) {
                    mimeTypeFromExtension = "text/html";
                }
                if (f5Var != null) {
                    ((g5) f5Var).a("WebResourceHandler", "mimeType is " + mimeTypeFromExtension + " for " + str);
                }
                InputStream inputStreamA = cd.a(str, f5Var);
                if (inputStreamA != null) {
                    if (f5Var != null) {
                        ((g5) f5Var).a("WebResourceHandler", "Found in cache: ".concat(str));
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("url", str);
                    ic icVar = ic.a;
                    ic.b("ResourceCacheHit", linkedHashMap2, mc.a);
                    return y2.a(inputStreamA, mimeTypeFromExtension);
                }
                ConcurrentHashMap concurrentHashMap = b;
                FutureTask futureTask3 = (FutureTask) concurrentHashMap.get(str);
                try {
                    try {
                        if (futureTask3 != null) {
                            str2 = "ResourceCacheMiss";
                            pairA = ih.i.a(Boolean.TRUE, futureTask3);
                            if (pairA == null) {
                                obj6 = "latency";
                                futureTask = new FutureTask(new z6.a0(this, str, f5Var));
                                futureTask2 = (FutureTask) concurrentHashMap.putIfAbsent(str, futureTask);
                                if (futureTask2 == null) {
                                    pairA = ih.i.a(Boolean.FALSE, futureTask);
                                    obj5 = obj6;
                                } else {
                                    pairA = ih.i.a(Boolean.TRUE, futureTask2);
                                    obj5 = obj6;
                                }
                            } else {
                                obj5 = "latency";
                            }
                        } else {
                            str2 = "ResourceCacheMiss";
                            obj6 = "latency";
                            futureTask = new FutureTask(new z6.a0(this, str, f5Var));
                            futureTask2 = (FutureTask) concurrentHashMap.putIfAbsent(str, futureTask);
                            if (futureTask2 == null) {
                                pairA = ih.i.a(Boolean.FALSE, futureTask);
                                obj5 = obj6;
                            } else {
                                pairA = ih.i.a(Boolean.TRUE, futureTask2);
                                obj5 = obj6;
                            }
                        }
                        boolean zBooleanValue = ((Boolean) pairA.component1()).booleanValue();
                        FutureTask futureTask4 = (FutureTask) pairA.component2();
                        if (!zBooleanValue) {
                            InputStream inputStreamA2 = cd.a(str, f5Var);
                            if (inputStreamA2 != null) {
                                if (f5Var != null) {
                                    ((g5) f5Var).a("WebResourceHandler", "Found in cache in After FutureTask created: ".concat(str));
                                }
                                concurrentHashMap.remove(str);
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                linkedHashMap3.put("url", str);
                                ic icVar2 = ic.a;
                                ic.b("ResourceCacheHit", linkedHashMap3, mc.a);
                                return y2.a(inputStreamA2, mimeTypeFromExtension);
                            }
                            if (f5Var != null) {
                                ((g5) f5Var).c("WebResourceHandler", "request for ".concat(str));
                            }
                            futureTask4.run();
                            concurrentHashMap.remove(str);
                            linkedHashMap.put("networkType", E3.q());
                        } else if (f5Var != null) {
                            ((g5) f5Var).c("WebResourceHandler", "waiting for existing request for ".concat(str));
                        }
                        AdConfig.WebAssetCacheConfig webAssetCacheConfig = c;
                        boolean z = true;
                        qb qbVar = (qb) futureTask4.get(((long) webAssetCacheConfig.getTimeout()) * ((long) Math.max(1, webAssetCacheConfig.getMaxRetries())), TimeUnit.MILLISECONDS);
                        wh.p.d(qbVar);
                        wh.p.g(qbVar, "response");
                        byte[] bArr = qbVar.c;
                        Integer num2 = qbVar.d;
                        r7 = 200;
                        r7 = 200;
                        if (num2 == null) {
                            num = num2;
                            z = false;
                            r3 = num;
                        } else {
                            int iIntValue = num2.intValue();
                            num = iIntValue;
                            num = iIntValue;
                            if (iIntValue != 200 || bArr == null) {
                                z = false;
                                r3 = num;
                            } else {
                                num = iIntValue;
                                r3 = iIntValue;
                                if (bArr.length == 0) {
                                    z = false;
                                    r3 = num;
                                }
                            }
                        }
                        try {
                            if (z) {
                                try {
                                    r3 = obj5;
                                    try {
                                        linkedHashMap.put(r3, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                        byte[] bArr2 = qbVar.c;
                                        if (bArr2 != null) {
                                            try {
                                                length = ((long) bArr2.length) / 1024;
                                            } catch (TimeoutException unused) {
                                                r4 = "errorCode";
                                                r7 = str2;
                                                linkedHashMap.put(r4, (short) 2193);
                                                r6 = r3;
                                                r8 = r7;
                                                if (f5Var != null) {
                                                    ((g5) f5Var).b("WebResourceHandler", "Timeout exception occurred for url: ".concat(str));
                                                    r6 = r3;
                                                    r8 = r7;
                                                }
                                                linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                                ic icVar3 = ic.a;
                                                ic.b(r8, linkedHashMap, mc.a);
                                                return null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                r4 = "errorCode";
                                                r7 = str2;
                                                linkedHashMap.put(r4, (short) 2195);
                                                r6 = r3;
                                                r8 = r7;
                                                if (f5Var != null) {
                                                    ((g5) f5Var).b("WebResourceHandler", Ed.a(e, new StringBuilder("Unhandled exception occurred: ")));
                                                    r6 = r3;
                                                    r8 = r7;
                                                }
                                                linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                                ic icVar4 = ic.a;
                                                ic.b(r8, linkedHashMap, mc.a);
                                                return null;
                                            }
                                        } else {
                                            length = 0;
                                        }
                                        linkedHashMap.put("size", Long.valueOf(length));
                                        ic icVar5 = ic.a;
                                        ic.b(str2, linkedHashMap, mc.a);
                                        return y2.a(new ByteArrayInputStream(qbVar.c), mimeTypeFromExtension);
                                    } catch (TimeoutException unused2) {
                                        r7 = str2;
                                        r4 = "errorCode";
                                        linkedHashMap.put(r4, (short) 2193);
                                        r6 = r3;
                                        r8 = r7;
                                        if (f5Var != null) {
                                            ((g5) f5Var).b("WebResourceHandler", "Timeout exception occurred for url: ".concat(str));
                                            r6 = r3;
                                            r8 = r7;
                                        }
                                        linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                        ic icVar6 = ic.a;
                                        ic.b(r8, linkedHashMap, mc.a);
                                        return null;
                                    } catch (Exception e3) {
                                        e = e3;
                                        r7 = str2;
                                        r4 = "errorCode";
                                        linkedHashMap.put(r4, (short) 2195);
                                        r6 = r3;
                                        r8 = r7;
                                        if (f5Var != null) {
                                            ((g5) f5Var).b("WebResourceHandler", Ed.a(e, new StringBuilder("Unhandled exception occurred: ")));
                                            r6 = r3;
                                            r8 = r7;
                                        }
                                        linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                        ic icVar7 = ic.a;
                                        ic.b(r8, linkedHashMap, mc.a);
                                        return null;
                                    }
                                } catch (TimeoutException unused3) {
                                    r7 = str2;
                                    r3 = obj5;
                                } catch (Exception e4) {
                                    e = e4;
                                    r7 = str2;
                                    r3 = obj5;
                                }
                            } else {
                                r7 = str2;
                                r3 = obj5;
                                i9 i9Var = qbVar.a;
                                r4 = "errorCode";
                                try {
                                    linkedHashMap.put(r4, i9Var != null ? Integer.valueOf(i9Var.a.a) : (short) 2194);
                                    r6 = r3;
                                    r8 = r7;
                                } catch (TimeoutException unused4) {
                                    linkedHashMap.put(r4, (short) 2193);
                                    r6 = r3;
                                    r8 = r7;
                                    if (f5Var != null) {
                                        ((g5) f5Var).b("WebResourceHandler", "Timeout exception occurred for url: ".concat(str));
                                        r6 = r3;
                                        r8 = r7;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    linkedHashMap.put(r4, (short) 2195);
                                    r6 = r3;
                                    r8 = r7;
                                    if (f5Var != null) {
                                        ((g5) f5Var).b("WebResourceHandler", Ed.a(e, new StringBuilder("Unhandled exception occurred: ")));
                                        r6 = r3;
                                        r8 = r7;
                                    }
                                }
                            }
                        } catch (TimeoutException unused5) {
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (TimeoutException unused6) {
                        r4 = "errorCode";
                        r7 = str2;
                        linkedHashMap.put(r4, (short) 2193);
                        r6 = r3;
                        r8 = r7;
                        if (f5Var != null) {
                            ((g5) f5Var).b("WebResourceHandler", "Timeout exception occurred for url: ".concat(str));
                            r6 = r3;
                            r8 = r7;
                        }
                        linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        ic icVar8 = ic.a;
                        ic.b(r8, linkedHashMap, mc.a);
                        return null;
                    } catch (Exception e7) {
                        e = e7;
                        r4 = "errorCode";
                        r7 = str2;
                        linkedHashMap.put(r4, (short) 2195);
                        r6 = r3;
                        r8 = r7;
                        if (f5Var != null) {
                            ((g5) f5Var).b("WebResourceHandler", Ed.a(e, new StringBuilder("Unhandled exception occurred: ")));
                            r6 = r3;
                            r8 = r7;
                        }
                        linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        ic icVar9 = ic.a;
                        ic.b(r8, linkedHashMap, mc.a);
                        return null;
                    }
                } catch (TimeoutException unused7) {
                    r4 = "errorCode";
                    r7 = obj3;
                    r3 = obj4;
                } catch (Exception e8) {
                    e = e8;
                    r4 = "errorCode";
                    r7 = obj;
                    r3 = obj2;
                }
                linkedHashMap.put(r6, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                ic icVar10 = ic.a;
                ic.b(r8, linkedHashMap, mc.a);
                return null;
            } catch (TimeoutException unused8) {
                r7 = "ResourceCacheMiss";
                r4 = A;
            } catch (Exception e9) {
                e = e9;
                r7 = "ResourceCacheMiss";
                r4 = A;
            }
        } catch (TimeoutException unused9) {
            r7 = "ResourceCacheMiss";
            r4 = "errorCode";
        } catch (Exception e10) {
            e = e10;
            r7 = "ResourceCacheMiss";
            r4 = "errorCode";
        }
    }

    static {
        LinkedHashMap linkedHashMap = K2.a;
        AdConfig.WebAssetCacheConfig webAssetCache = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getWebAssetCache();
        c = webAssetCache;
        Context contextD = Kb.d();
        d = contextD != null ? new Cd(contextD, webAssetCache) : null;
    }

    public static final qb a(Fd fd, String str, f5 f5Var) {
        L3 l3;
        qb qbVarA;
        i9 i9Var;
        wh.p.g(fd, "$this_run");
        wh.p.g(str, "$url");
        fd.getClass();
        if (f5Var != null) {
            ((g5) f5Var).c("WebResourceHandler", g0.a("downloadResourceFile(): ", str));
        }
        jb jbVar = jb.a;
        wh.p.g(str, "url");
        wh.p.g(jbVar, "method");
        ib ibVar = new ib(str, jbVar);
        AdConfig.WebAssetCacheConfig webAssetCacheConfig = c;
        ibVar.h = Integer.valueOf(webAssetCacheConfig.getTimeout());
        ibVar.i = Integer.valueOf(webAssetCacheConfig.getTimeout());
        lb lbVar = new lb(webAssetCacheConfig.getMaxRetries(), 500);
        wh.p.g(lbVar, "retryPolicy");
        ibVar.g = lbVar;
        mb mbVar = new mb(ibVar);
        wh.p.g(mbVar, "request");
        do {
            l3 = null;
            qbVarA = h9.a(mbVar, null);
            i9Var = qbVarA.a;
        } while ((i9Var != null ? i9Var.a : null) == c4.m);
        wh.p.g(qbVarA, "response");
        byte[] bArr = qbVarA.c;
        Integer num = qbVarA.d;
        if (num != null && num.intValue() == 200 && bArr != null && bArr.length != 0) {
            if (f5Var != null) {
                ((g5) f5Var).c("WebResourceHandler", "onSuccessfulResponse: ".concat(str));
            }
            Cd cd = d;
            if (cd != null) {
                String strA = j9.a(qbVarA.c);
                wh.p.g(str, "url");
                wh.p.g(strA, "data");
                if (cd.a != null) {
                    try {
                        String strValueOf = String.valueOf(str.hashCode());
                        L3 l4 = cd.a;
                        if (l4 == null) {
                            wh.p.y("diskLruCache");
                        } else {
                            l3 = l4;
                        }
                        I3 i3A = l3.a(strValueOf);
                        if (i3A != null) {
                            i3A.a(str, 0);
                            i3A.a(strA, 1);
                            if (i3A.c) {
                                L3.a(i3A.d, i3A, false);
                                i3A.d.d(i3A.a.a);
                            } else {
                                L3.a(i3A.d, i3A, true);
                            }
                        } else if (f5Var != null) {
                            ((g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for ".concat(str));
                        }
                    } catch (Exception e) {
                        if (f5Var != null) {
                            ((g5) f5Var).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + str);
                        }
                    }
                } else if (f5Var != null) {
                    ((g5) f5Var).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: ".concat(str));
                }
            }
        }
        return qbVarA;
    }
}
