package com.inmobi.media;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.safedk.android.internal.partials.InMobiFilesBridge;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r1 implements J2 {
    public static final r1 a;
    public static final Object b;
    public static AdConfig.AssetCacheConfig c;
    public static AdConfig.VastVideoConfig d;
    public static final ExecutorService e;
    public static final ThreadPoolExecutor f;
    public static n1 g;
    public static HandlerThread h;
    public static final AtomicBoolean i;
    public static final AtomicBoolean j;
    public static final ConcurrentHashMap k;
    public static final ArrayList l;
    public static final AtomicBoolean m;
    public static final p1 n;
    public static final q1 o;

    public final void a(Config config) {
        wh.p.g(config, "config");
        if (!(config instanceof AdConfig)) {
            c = null;
            d = null;
        } else {
            AdConfig adConfig = (AdConfig) config;
            c = adConfig.getAssetCacheConfig();
            d = adConfig.getVastVideo();
        }
    }

    public final void b(j jVar) {
        String str = jVar.c;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (str == null || str.length() == 0 || assetCacheConfig == null) {
            return;
        }
        File file = new File(str);
        long jMin = Math.min((jVar.g - jVar.e) + System.currentTimeMillis(), (assetCacheConfig.getTimeToLive() * ((long) 1000)) + System.currentTimeMillis());
        int iNextInt = new Random().nextInt() & Integer.MAX_VALUE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str2 = jVar.b;
        int maxRetries = assetCacheConfig.getMaxRetries();
        long j2 = jVar.h;
        wh.p.g(str2, "url");
        wh.p.g(str, "locationOnDisk");
        if (str2 == null) {
            str2 = "";
        }
        j jVar2 = new j(iNextInt, str2, str, maxRetries, jCurrentTimeMillis, jCurrentTimeMillis2, jMin, j2);
        jVar2.e = System.currentTimeMillis();
        Db.a().a(jVar2);
        long j3 = jVar.e;
        jVar2.j = l.a(jVar, file, j3, j3);
        jVar2.i = true;
        a(jVar2, (byte) -1);
    }

    public final synchronized void c(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) l.get(i2);
            Iterator it = kVar.h.iterator();
            while (it.hasNext()) {
                if (wh.p.b(((za) it.next()).b, str)) {
                    kVar.b++;
                    break;
                }
            }
        }
    }

    public final synchronized void d(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) l.get(i2);
            Set set = kVar.h;
            HashSet hashSet = kVar.e;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (wh.p.b(((za) it.next()).b, str)) {
                    if (!hashSet.contains(str)) {
                        kVar.e.add(str);
                        kVar.a++;
                        break;
                    }
                    break;
                }
            }
        }
    }

    public final synchronized void e() {
        ArrayList arrayList = new ArrayList();
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) l.get(i2);
            if (kVar.a == kVar.h.size()) {
                try {
                    s1 s1Var = (s1) kVar.d.get();
                    if (s1Var != null) {
                        s1Var.a(kVar);
                    }
                    arrayList.add(kVar);
                } catch (Exception e2) {
                    wh.p.f("r1", "TAG");
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e2, "event"));
                }
            }
        }
        b(arrayList);
    }

    static {
        r1 r1Var = new r1();
        a = r1Var;
        String simpleName = r1.class.getSimpleName();
        b = new Object();
        i = new AtomicBoolean(false);
        j = new AtomicBoolean(false);
        l = new ArrayList();
        m = new AtomicBoolean(true);
        n = p1.a;
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("ads", Kb.b(), r1Var);
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        AdConfig adConfig = (AdConfig) configA;
        c = adConfig.getAssetCacheConfig();
        d = adConfig.getVastVideo();
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new p5(simpleName.concat("-AP")));
        wh.p.f(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        e = executorServiceNewCachedThreadPool;
        int i2 = m4.a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new p5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f = threadPoolExecutor;
        HandlerThread handlerThread = new HandlerThread("assetFetcher");
        h = handlerThread;
        q4.a(handlerThread, "assetFetcher");
        HandlerThread handlerThread2 = h;
        wh.p.d(handlerThread2);
        Looper looper = handlerThread2.getLooper();
        wh.p.f(looper, "getLooper(...)");
        g = new n1(looper, r1Var);
        k = new ConcurrentHashMap(2, 0.9f, 2);
        o = new q1();
    }

    public final synchronized void a(j jVar) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) l.get(i2);
            Iterator it = kVar.h.iterator();
            while (it.hasNext()) {
                if (wh.p.b(((za) it.next()).b, jVar.b)) {
                    if (!kVar.g.contains(jVar)) {
                        kVar.g.add(jVar);
                        break;
                    }
                    break;
                }
            }
        }
    }

    public final void c() {
        if (m.get()) {
            j.set(false);
            if (p9.a(false) != null) {
                h7 h7VarF = Kb.f();
                p1 p1Var = n;
                h7VarF.a(p1Var);
                Kb.f().a(new int[]{10, 2, 1}, p1Var);
                return;
            }
            synchronized (b) {
                if (i.compareAndSet(false, true)) {
                    if (h == null) {
                        HandlerThread handlerThread = new HandlerThread("assetFetcher");
                        h = handlerThread;
                        q4.a(handlerThread, "assetFetcher");
                    }
                    if (g == null) {
                        HandlerThread handlerThread2 = h;
                        wh.p.d(handlerThread2);
                        Looper looper = handlerThread2.getLooper();
                        wh.p.f(looper, "getLooper(...)");
                        g = new n1(looper, this);
                    }
                    if (Db.a().b().isEmpty()) {
                        wh.p.f("r1", "TAG");
                        d();
                    } else {
                        wh.p.f("r1", "TAG");
                        h7 h7VarF2 = Kb.f();
                        p1 p1Var2 = n;
                        h7VarF2.a(p1Var2);
                        Kb.f().a(new int[]{10, 2, 1}, p1Var2);
                        n1 n1Var = g;
                        wh.p.d(n1Var);
                        n1Var.sendEmptyMessage(1);
                    }
                }
                ih.s sVar = ih.s.a;
            }
        }
    }

    public static void d() {
        if (m.get()) {
            synchronized (b) {
                i.set(false);
                k.clear();
                HandlerThread handlerThread = h;
                if (handlerThread != null) {
                    handlerThread.getLooper().quit();
                    handlerThread.interrupt();
                    h = null;
                    g = null;
                }
                ih.s sVar = ih.s.a;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0158 */
    /* JADX WARN: Code duplicated, block: B:129:0x0126 */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:45:0x011d */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    public static boolean a(j jVar, l1 l1Var) throws Throwable {
        Throwable th;
        ?? r1;
        InputStream inputStreamUrlConnectionGetInputStream;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream inputStream4;
        InputStream inputStream5;
        InputStream inputStream6;
        ?? r2;
        InputStream inputStream7;
        byte b2;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream bufferedOutputStream3;
        BufferedOutputStream bufferedOutputStream4;
        BufferedOutputStream bufferedOutputStream5;
        BufferedOutputStream bufferedOutputStream6;
        ?? r3;
        long contentLength;
        File fileA;
        BufferedOutputStream bufferedOutputStream7;
        BufferedOutputStream bufferedOutputStream8;
        byte[] bArr;
        Ref.IntRef intRef;
        long j2;
        int i2;
        long j3;
        long jElapsedRealtime;
        m9 m9Var;
        long j4;
        j jVar2 = (j) k.putIfAbsent(jVar.b, jVar);
        AdConfig.VastVideoConfig vastVideoConfig = d;
        if (jVar2 != null || vastVideoConfig == null) {
            return false;
        }
        m mVar = new m(l1Var);
        long vastMaxAssetSize = vastVideoConfig.getVastMaxAssetSize();
        ?? allowedContentType = vastVideoConfig.getAllowedContentType();
        wh.p.g(jVar, "asset");
        wh.p.g(allowedContentType, "allowedContentType");
        wh.p.f("m", "TAG");
        if (p9.a(false) != null) {
            jVar.l = (byte) 5;
            l1Var.a(jVar);
        } else if (!wh.p.b(jVar.b, "") && URLUtil.isValidUrl(jVar.b)) {
            String[] strArr = (String[]) allowedContentType.toArray(new String[0]);
            try {
                try {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    URLConnection uRLConnectionOpenConnection = new URL(jVar.b).openConnection();
                    wh.p.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(60000);
                    int iHttpUrlConnectionGetResponseCode = InMobiNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    wh.p.f("m", "TAG");
                    if (iHttpUrlConnectionGetResponseCode < 400) {
                        String contentType = httpURLConnection.getContentType();
                        wh.p.f("m", "TAG");
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        for (String str : strArr) {
                            wh.p.f("m", "TAG");
                            if (contentType != null && fi.y.B(str, contentType, true)) {
                                booleanRef.element = true;
                                break;
                            }
                        }
                        if (!booleanRef.element) {
                            jVar.l = (byte) 3;
                            jVar.d = 0;
                            mVar.a.a(jVar);
                        } else {
                            contentLength = httpURLConnection.getContentLength();
                            if (contentLength >= 0) {
                                wh.p.f("m", "TAG");
                                if (contentLength > vastMaxAssetSize) {
                                    jVar.l = (byte) 4;
                                    jVar.d = 0;
                                    mVar.a.a(jVar);
                                }
                            }
                            httpURLConnection.connect();
                            fileA = Kb.a.a(jVar.b);
                            if (fileA.exists() && fileA.delete()) {
                                wh.p.f("m", "TAG");
                            }
                            inputStreamUrlConnectionGetInputStream = InMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                            try {
                                bufferedOutputStream7 = new BufferedOutputStream(InMobiFilesBridge.fileOutputStreamCtor(fileA));
                                try {
                                    bArr = new byte[1024];
                                    intRef = new Ref.IntRef();
                                    j2 = 0;
                                    while (true) {
                                        i2 = inputStreamUrlConnectionGetInputStream.read(bArr);
                                        intRef.element = i2;
                                        if (i2 > 0) {
                                            j4 = jElapsedRealtime2;
                                            j2 += (long) i2;
                                            if (j2 > vastMaxAssetSize) {
                                                jVar.l = (byte) 4;
                                                jVar.d = 0;
                                                m.a(fileA, httpURLConnection, bufferedOutputStream7);
                                                mVar.a.a(jVar);
                                                bufferedOutputStream8 = bufferedOutputStream7;
                                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                                                break;
                                            }
                                            bufferedOutputStream7.write(bArr, 0, i2);
                                            jElapsedRealtime2 = j4;
                                        } else {
                                            j3 = jElapsedRealtime2;
                                            bufferedOutputStream7.flush();
                                            InMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                            m9Var = new m9();
                                            m9Var.e = httpURLConnection.getHeaderFields();
                                            bufferedOutputStream8 = bufferedOutputStream7;
                                            inputStream7 = inputStreamUrlConnectionGetInputStream;
                                            try {
                                                jVar.j = l.a(jVar, fileA, j3, jElapsedRealtime);
                                                jVar.k = jElapsedRealtime - j3;
                                                l1 l1Var2 = mVar.a;
                                                String absolutePath = fileA.getAbsolutePath();
                                                wh.p.f(absolutePath, "getAbsolutePath(...)");
                                                l1Var2.a(m9Var, absolutePath, jVar);
                                                break;
                                            } catch (FileNotFoundException unused) {
                                                bufferedOutputStream6 = bufferedOutputStream8;
                                                wh.p.f("m", "TAG");
                                                jVar.a((byte) 2);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream6;
                                                r3 = allowedContentType;
                                            } catch (MalformedURLException unused2) {
                                                bufferedOutputStream5 = bufferedOutputStream8;
                                                wh.p.f("m", "TAG");
                                                jVar.a((byte) 1);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream5;
                                                r3 = allowedContentType;
                                            } catch (ProtocolException unused3) {
                                                bufferedOutputStream4 = bufferedOutputStream8;
                                                wh.p.f("m", "TAG");
                                                jVar.a((byte) 5);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream4;
                                                r3 = allowedContentType;
                                            } catch (SocketTimeoutException unused4) {
                                                bufferedOutputStream3 = bufferedOutputStream8;
                                                wh.p.f("m", "TAG");
                                                jVar.a((byte) 2);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream3;
                                                r3 = allowedContentType;
                                            } catch (IOException unused5) {
                                                bufferedOutputStream2 = bufferedOutputStream8;
                                                wh.p.f("m", "TAG");
                                                jVar.a((byte) 5);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream2;
                                                r3 = allowedContentType;
                                            } catch (Exception unused6) {
                                                bufferedOutputStream = bufferedOutputStream8;
                                                b2 = 0;
                                                jVar.a(b2);
                                                mVar.a.a(jVar);
                                                allowedContentType = bufferedOutputStream;
                                                r3 = allowedContentType;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r2 = bufferedOutputStream8;
                                                inputStreamUrlConnectionGetInputStream = inputStream7;
                                                r1 = r2;
                                                p9.a((Closeable) inputStreamUrlConnectionGetInputStream);
                                                p9.a((Closeable) r1);
                                                throw th;
                                            }
                                        }
                                    }
                                    r3 = bufferedOutputStream8;
                                } catch (FileNotFoundException unused7) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (MalformedURLException unused8) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (ProtocolException unused9) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (SocketTimeoutException unused10) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (IOException unused11) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (Exception unused12) {
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bufferedOutputStream8 = bufferedOutputStream7;
                                    inputStream7 = inputStreamUrlConnectionGetInputStream;
                                }
                            } catch (FileNotFoundException unused13) {
                                inputStream6 = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream6;
                                bufferedOutputStream6 = null;
                                wh.p.f("m", "TAG");
                                jVar.a((byte) 2);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream6;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (MalformedURLException unused14) {
                                inputStream5 = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream5;
                                bufferedOutputStream5 = null;
                                wh.p.f("m", "TAG");
                                jVar.a((byte) 1);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream5;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (ProtocolException unused15) {
                                inputStream4 = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream4;
                                bufferedOutputStream4 = null;
                                wh.p.f("m", "TAG");
                                jVar.a((byte) 5);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream4;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (SocketTimeoutException unused16) {
                                inputStream3 = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream3;
                                bufferedOutputStream3 = null;
                                wh.p.f("m", "TAG");
                                jVar.a((byte) 2);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream3;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (IOException unused17) {
                                inputStream2 = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream2;
                                bufferedOutputStream2 = null;
                                wh.p.f("m", "TAG");
                                jVar.a((byte) 5);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream2;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (Exception unused18) {
                                inputStream = inputStreamUrlConnectionGetInputStream;
                                inputStream7 = inputStream;
                                b2 = 0;
                                bufferedOutputStream = null;
                                jVar.a(b2);
                                mVar.a.a(jVar);
                                allowedContentType = bufferedOutputStream;
                                r3 = allowedContentType;
                                p9.a((Closeable) inputStream7);
                                p9.a((Closeable) r3);
                                return true;
                            } catch (Throwable th4) {
                                th = th4;
                                r1 = 0;
                                p9.a((Closeable) inputStreamUrlConnectionGetInputStream);
                                p9.a((Closeable) r1);
                                throw th;
                            }
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        }
                    } else {
                        contentLength = httpURLConnection.getContentLength();
                        if (contentLength >= 0) {
                            wh.p.f("m", "TAG");
                            if (contentLength > vastMaxAssetSize) {
                                jVar.l = (byte) 4;
                                jVar.d = 0;
                                mVar.a.a(jVar);
                            }
                        }
                        httpURLConnection.connect();
                        fileA = Kb.a.a(jVar.b);
                        if (fileA.exists()) {
                            wh.p.f("m", "TAG");
                        }
                        inputStreamUrlConnectionGetInputStream = InMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                        try {
                            bufferedOutputStream7 = new BufferedOutputStream(InMobiFilesBridge.fileOutputStreamCtor(fileA));
                            try {
                                bArr = new byte[1024];
                                intRef = new Ref.IntRef();
                                j2 = 0;
                                while (true) {
                                    i2 = inputStreamUrlConnectionGetInputStream.read(bArr);
                                    intRef.element = i2;
                                    if (i2 > 0) {
                                        j4 = jElapsedRealtime2;
                                        j2 += (long) i2;
                                        if (j2 > vastMaxAssetSize) {
                                            jVar.l = (byte) 4;
                                            jVar.d = 0;
                                            m.a(fileA, httpURLConnection, bufferedOutputStream7);
                                            mVar.a.a(jVar);
                                            bufferedOutputStream8 = bufferedOutputStream7;
                                            inputStream7 = inputStreamUrlConnectionGetInputStream;
                                            break;
                                        }
                                        bufferedOutputStream7.write(bArr, 0, i2);
                                        jElapsedRealtime2 = j4;
                                    } else {
                                        j3 = jElapsedRealtime2;
                                        bufferedOutputStream7.flush();
                                        InMobiNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                        m9Var = new m9();
                                        m9Var.e = httpURLConnection.getHeaderFields();
                                        bufferedOutputStream8 = bufferedOutputStream7;
                                        inputStream7 = inputStreamUrlConnectionGetInputStream;
                                        try {
                                            jVar.j = l.a(jVar, fileA, j3, jElapsedRealtime);
                                            jVar.k = jElapsedRealtime - j3;
                                            l1 l1Var3 = mVar.a;
                                            String absolutePath2 = fileA.getAbsolutePath();
                                            wh.p.f(absolutePath2, "getAbsolutePath(...)");
                                            l1Var3.a(m9Var, absolutePath2, jVar);
                                            break;
                                        } catch (FileNotFoundException unused19) {
                                            bufferedOutputStream6 = bufferedOutputStream8;
                                            wh.p.f("m", "TAG");
                                            jVar.a((byte) 2);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream6;
                                            r3 = allowedContentType;
                                        } catch (MalformedURLException unused20) {
                                            bufferedOutputStream5 = bufferedOutputStream8;
                                            wh.p.f("m", "TAG");
                                            jVar.a((byte) 1);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream5;
                                            r3 = allowedContentType;
                                        } catch (ProtocolException unused21) {
                                            bufferedOutputStream4 = bufferedOutputStream8;
                                            wh.p.f("m", "TAG");
                                            jVar.a((byte) 5);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream4;
                                            r3 = allowedContentType;
                                        } catch (SocketTimeoutException unused22) {
                                            bufferedOutputStream3 = bufferedOutputStream8;
                                            wh.p.f("m", "TAG");
                                            jVar.a((byte) 2);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream3;
                                            r3 = allowedContentType;
                                        } catch (IOException unused23) {
                                            bufferedOutputStream2 = bufferedOutputStream8;
                                            wh.p.f("m", "TAG");
                                            jVar.a((byte) 5);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream2;
                                            r3 = allowedContentType;
                                        } catch (Exception unused24) {
                                            bufferedOutputStream = bufferedOutputStream8;
                                            b2 = 0;
                                            jVar.a(b2);
                                            mVar.a.a(jVar);
                                            allowedContentType = bufferedOutputStream;
                                            r3 = allowedContentType;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r2 = bufferedOutputStream8;
                                            inputStreamUrlConnectionGetInputStream = inputStream7;
                                            r1 = r2;
                                            p9.a((Closeable) inputStreamUrlConnectionGetInputStream);
                                            p9.a((Closeable) r1);
                                            throw th;
                                        }
                                    }
                                }
                                r3 = bufferedOutputStream8;
                            } catch (FileNotFoundException unused25) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (MalformedURLException unused26) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (ProtocolException unused27) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (SocketTimeoutException unused110) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (IOException unused111) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (Exception unused112) {
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            } catch (Throwable th6) {
                                th = th6;
                                bufferedOutputStream8 = bufferedOutputStream7;
                                inputStream7 = inputStreamUrlConnectionGetInputStream;
                            }
                        } catch (FileNotFoundException unused113) {
                            inputStream6 = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream6;
                            bufferedOutputStream6 = null;
                            wh.p.f("m", "TAG");
                            jVar.a((byte) 2);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream6;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (MalformedURLException unused114) {
                            inputStream5 = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream5;
                            bufferedOutputStream5 = null;
                            wh.p.f("m", "TAG");
                            jVar.a((byte) 1);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream5;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (ProtocolException unused115) {
                            inputStream4 = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream4;
                            bufferedOutputStream4 = null;
                            wh.p.f("m", "TAG");
                            jVar.a((byte) 5);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream4;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (SocketTimeoutException unused116) {
                            inputStream3 = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream3;
                            bufferedOutputStream3 = null;
                            wh.p.f("m", "TAG");
                            jVar.a((byte) 2);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream3;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (IOException unused117) {
                            inputStream2 = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream2;
                            bufferedOutputStream2 = null;
                            wh.p.f("m", "TAG");
                            jVar.a((byte) 5);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream2;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (Exception unused118) {
                            inputStream = inputStreamUrlConnectionGetInputStream;
                            inputStream7 = inputStream;
                            b2 = 0;
                            bufferedOutputStream = null;
                            jVar.a(b2);
                            mVar.a.a(jVar);
                            allowedContentType = bufferedOutputStream;
                            r3 = allowedContentType;
                            p9.a((Closeable) inputStream7);
                            p9.a((Closeable) r3);
                            return true;
                        } catch (Throwable th7) {
                            th = th7;
                            r1 = 0;
                            p9.a((Closeable) inputStreamUrlConnectionGetInputStream);
                            p9.a((Closeable) r1);
                            throw th;
                        }
                        p9.a((Closeable) inputStream7);
                        p9.a((Closeable) r3);
                        return true;
                    }
                    boolean z = p9.a;
                } catch (Throwable th8) {
                    th = th8;
                    r2 = allowedContentType;
                }
            } catch (FileNotFoundException unused28) {
                inputStream6 = null;
            } catch (MalformedURLException unused29) {
                inputStream5 = null;
            } catch (ProtocolException unused30) {
                inputStream4 = null;
            } catch (SocketTimeoutException unused31) {
                inputStream3 = null;
            } catch (IOException unused32) {
                inputStream2 = null;
            } catch (Exception unused33) {
                inputStream = null;
            } catch (Throwable th9) {
                th = th9;
                r1 = 0;
                inputStreamUrlConnectionGetInputStream = null;
            }
        } else {
            jVar.a((byte) 1);
            l1Var.a(jVar);
            return true;
        }
        return true;
    }

    public final synchronized void b(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l.remove(arrayList.get(i2));
        }
    }

    public static void b() {
        ArrayList arrayListA = Db.a().a();
        long length = 0;
        if (!arrayListA.isEmpty()) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                String str = ((j) it.next()).c;
                if (str != null) {
                    length += new File(str).length();
                }
            }
        }
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        ih.s sVar = null;
        if (assetCacheConfig != null) {
            wh.p.f("r1", "TAG");
            assetCacheConfig.getMaxCacheSize();
            wh.p.f("r1", "TAG");
            if (length > assetCacheConfig.getMaxCacheSize()) {
                k1 k1VarA = Db.a();
                k1VarA.getClass();
                ArrayList arrayListA2 = R1.a(k1VarA, null, null, null, null, "ts ASC ", 1, 15);
                j jVar = arrayListA2.isEmpty() ? null : (j) arrayListA2.get(0);
                if (jVar != null) {
                    if (m.get()) {
                        k1 k1VarA2 = Db.a();
                        k1VarA2.getClass();
                        wh.p.g(jVar, "asset");
                        k1VarA2.a("id = ?", new String[]{String.valueOf(jVar.a)});
                        String str2 = jVar.c;
                        if (str2 != null) {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                    b();
                }
            }
            sVar = ih.s.a;
        }
        if (sVar == null) {
            wh.p.f("r1", "TAG");
        }
    }

    public static final void b(k kVar) {
        wh.p.g(kVar, "$assetBatch");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
        }
        wh.p.f("r1", "TAG");
        kVar.h.size();
        Iterator it = kVar.h.iterator();
        while (it.hasNext()) {
            String str = ((za) it.next()).b;
            r1 r1Var = a;
            wh.p.f("r1", "TAG");
            j jVarA = Db.a().a(str);
            if (jVarA != null && jVarA.a()) {
                wh.p.f("r1", "TAG");
                r1Var.b(jVarA);
            } else {
                a(str);
            }
        }
    }

    public static final void b(k kVar, String str) {
        wh.p.g(kVar, "$assetBatch");
        wh.p.g(str, "$adType");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
        }
        wh.p.f("r1", "TAG");
        kVar.h.size();
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList();
        for (za zaVar : kVar.h) {
            String str2 = zaVar.b;
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = wh.p.i(str2.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            if (str2.subSequence(i2, length + 1).toString().length() > 0 && zaVar.a == 2) {
                arrayList2.add(zaVar.b);
            } else {
                arrayList3.add(zaVar.b);
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        for (String str3 : arrayList2) {
            try {
                wh.p.f("r1", "TAG");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Context contextD = Kb.d();
                if (contextD != null) {
                    R9 r9 = R9.a;
                    RequestCreator requestCreatorLoad = r9.a(contextD).load(str3);
                    Object objA = r9.a(new o1(countDownLatch, str3, jElapsedRealtime, str));
                    requestCreatorLoad.fetch(objA instanceof Callback ? (Callback) objA : null);
                }
            } catch (Exception unused) {
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
            wh.p.f("r1", "TAG");
        } catch (InterruptedException unused2) {
        }
        r1 r1Var = a;
        r1Var.e();
        r1Var.a((byte) 0);
        for (String str4 : arrayList3) {
            r1 r1Var2 = a;
            wh.p.f("r1", "TAG");
            j jVarA = Db.a().a(str4);
            if (jVarA != null && jVarA.a()) {
                wh.p.f("r1", "TAG");
                r1Var2.b(jVarA);
            } else {
                a(str4);
            }
        }
    }

    public final synchronized void a(j jVar, byte b2) {
        a(jVar);
        k.remove(jVar.b);
        if (b2 == -1) {
            d(jVar.b);
            e();
        } else {
            c(jVar.b);
            a(b2);
        }
    }

    public static final void b(String str) {
        wh.p.g(str, "$remoteUrl");
        j jVarA = Db.a().a(str);
        if (jVarA != null) {
            if (jVarA.a()) {
                a.b(jVarA);
            } else if (a(jVarA, o)) {
                wh.p.f("r1", "TAG");
            } else {
                wh.p.f("r1", "TAG");
            }
        }
    }

    public final synchronized void a(byte b2) {
        ArrayList arrayList = new ArrayList();
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            k kVar = (k) l.get(i2);
            if (kVar.b > 0) {
                try {
                    s1 s1Var = (s1) kVar.d.get();
                    if (s1Var != null) {
                        s1Var.a(kVar, b2);
                    }
                    arrayList.add(kVar);
                } catch (Exception e2) {
                    wh.p.f("r1", "TAG");
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e2, "event"));
                }
            }
        }
        b(arrayList);
    }

    public static void a() {
        if (m.get()) {
            synchronized (b) {
                ArrayList<j> arrayListA = Db.a().a();
                if (arrayListA.isEmpty()) {
                    return;
                }
                for (j jVar : arrayListA) {
                    jVar.getClass();
                    if (System.currentTimeMillis() > jVar.g && m.get()) {
                        k1 k1VarA = Db.a();
                        k1VarA.getClass();
                        wh.p.g(jVar, "asset");
                        k1VarA.a("id = ?", new String[]{String.valueOf(jVar.a)});
                        String str = jVar.c;
                        if (str != null) {
                            File file = new File(str);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                }
                b();
                a(arrayListA);
                ih.s sVar = ih.s.a;
            }
        }
    }

    public static void a(ArrayList arrayList) {
        File[] fileArrListFiles;
        File fileB = Kb.a.b(Kb.d());
        if (!fileB.exists() || (fileArrListFiles = fileB.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    wh.p.f("r1", "TAG");
                    file.getAbsolutePath();
                    file.delete();
                    break;
                }
            } while (!wh.p.b(file.getAbsolutePath(), ((j) it.next()).c));
        }
    }

    public static void a(k kVar) {
        wh.p.g(kVar, "assetBatch");
        if (m.get()) {
            e.execute(new z6.a6(kVar));
        }
    }

    public static void a(k kVar, String str) {
        wh.p.g(kVar, "assetBatch");
        wh.p.g(str, "adType");
        if (m.get()) {
            e.execute(new z6.b6(kVar, str));
        }
    }

    public static void a(String str) {
        j jVar;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (assetCacheConfig != null) {
            int iNextInt = Integer.MAX_VALUE & new Random().nextInt();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int maxRetries = assetCacheConfig.getMaxRetries();
            long timeToLive = assetCacheConfig.getTimeToLive();
            wh.p.g(str, "url");
            jVar = new j(iNextInt, str == null ? "" : str, null, maxRetries, jCurrentTimeMillis, jCurrentTimeMillis2, System.currentTimeMillis() + timeToLive, 0L);
        } else {
            jVar = null;
        }
        if (Db.a().a(str) == null && jVar != null) {
            k1 k1VarA = Db.a();
            synchronized (k1VarA) {
                wh.p.g(jVar, "asset");
                k1VarA.a(jVar, "url = ?", new String[]{jVar.b});
            }
        }
        f.execute(new z6.z5(str));
    }
}
