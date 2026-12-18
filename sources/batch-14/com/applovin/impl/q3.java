package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class q3 {
    private final PriorityBlockingQueue a = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f128b;

    public static class b extends Thread {
        private final BlockingQueue a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f129b;

        private void a() {
            b((c) this.a.take());
        }

        private b(BlockingQueue blockingQueue, int i, com.applovin.impl.sdk.k kVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (kVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.a = blockingQueue;
            this.f129b = kVar;
            setPriority(((Integer) kVar.a(l4.Q)).intValue());
        }

        /* JADX WARN: Code duplicated, block: B:101:0x00db */
        /* JADX WARN: Code duplicated, block: B:57:0x00ce */
        /* JADX WARN: Code duplicated, block: B:62:0x00e7 */
        private void b(c cVar) {
            Throwable th;
            HttpURLConnection httpURLConnectionA;
            byte[] bArrA;
            long jElapsedRealtime;
            InputStream errorStream;
            byte[] bArr;
            Throwable th2;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            byte[] bArrA2 = null;
            int iHttpUrlConnectionGetResponseCode = 0;
            try {
                httpURLConnectionA = a(cVar);
                try {
                    if (cVar.d != null && cVar.d.length > 0) {
                        httpURLConnectionA.setDoOutput(true);
                        httpURLConnectionA.setFixedLengthStreamingMode(cVar.d.length);
                        try {
                            OutputStream outputStreamUrlConnectionGetOutputStream = AppLovinNetworkBridge.urlConnectionGetOutputStream(httpURLConnectionA);
                            try {
                                outputStreamUrlConnectionGetOutputStream.write(cVar.d);
                                outputStreamUrlConnectionGetOutputStream.close();
                            } catch (Throwable th3) {
                                if (outputStreamUrlConnectionGetOutputStream == null) {
                                    throw th3;
                                }
                                try {
                                    outputStreamUrlConnectionGetOutputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            HashMap map = new HashMap();
                            CollectionUtils.putStringIfValid("details", "outputStream", map);
                            this.f129b.E().a("NetworkCommunicationThread", "processRequest", th5, map);
                            throw th5;
                        }
                    }
                    jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionA);
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    if (iHttpUrlConnectionGetResponseCode > 0) {
                        try {
                            InputStream inputStreamUrlConnectionGetInputStream = AppLovinNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                            try {
                                bArrA = n0.a(inputStreamUrlConnectionGetInputStream, this.f129b);
                                if (inputStreamUrlConnectionGetInputStream != null) {
                                    try {
                                        inputStreamUrlConnectionGetInputStream.close();
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        try {
                                            HashMap map2 = new HashMap();
                                            CollectionUtils.putStringIfValid("details", "responseDataInputStream", map2);
                                            this.f129b.E().a("NetworkCommunicationThread", "processRequest", th2, map2);
                                            throw th2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            try {
                                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                                this.f129b.O().a("NetworkCommunicationThread", th);
                                                this.f129b.O();
                                                if (com.applovin.impl.sdk.o.a()) {
                                                    this.f129b.O().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                                }
                                                if (httpURLConnectionA != null) {
                                                    try {
                                                        errorStream = httpURLConnectionA.getErrorStream();
                                                        try {
                                                            bArrA2 = n0.a(errorStream, this.f129b);
                                                            if (errorStream != null) {
                                                                errorStream.close();
                                                            }
                                                        } catch (Throwable th8) {
                                                            if (errorStream == null) {
                                                                throw th8;
                                                            }
                                                            try {
                                                                errorStream.close();
                                                                throw th8;
                                                            } catch (Throwable th9) {
                                                                th8.addSuppressed(th9);
                                                                throw th8;
                                                            }
                                                            bArr = bArrA2;
                                                            bArrA2 = bArrA;
                                                            a7.a(httpURLConnectionA, this.f129b);
                                                            cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                                                        }
                                                    } catch (Throwable th10) {
                                                        this.f129b.O().a("NetworkCommunicationThread", th);
                                                        HashMap map3 = new HashMap();
                                                        CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map3);
                                                        this.f129b.E().a("NetworkCommunicationThread", "processRequest", th10, map3);
                                                    }
                                                }
                                                bArr = bArrA2;
                                                bArrA2 = bArrA;
                                                a7.a(httpURLConnectionA, this.f129b);
                                                cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                                            } catch (Throwable th11) {
                                                a7.a(httpURLConnectionA, this.f129b);
                                                throw th11;
                                            }
                                        }
                                    }
                                }
                                bArr = null;
                                jElapsedRealtime = jElapsedRealtime3;
                                th = null;
                                bArrA2 = bArrA;
                            } catch (Throwable th12) {
                                if (inputStreamUrlConnectionGetInputStream == null) {
                                    throw th12;
                                }
                                try {
                                    inputStreamUrlConnectionGetInputStream.close();
                                    throw th12;
                                } catch (Throwable th13) {
                                    th12.addSuppressed(th13);
                                    throw th12;
                                }
                                try {
                                    HashMap map4 = new HashMap();
                                    CollectionUtils.putStringIfValid("details", "responseDataInputStream", map4);
                                    this.f129b.E().a("NetworkCommunicationThread", "processRequest", th2, map4);
                                    throw th2;
                                } catch (Throwable th14) {
                                    th = th14;
                                    try {
                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                        this.f129b.O().a("NetworkCommunicationThread", th);
                                        this.f129b.O();
                                        if (com.applovin.impl.sdk.o.a()) {
                                            this.f129b.O().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                                        }
                                        if (httpURLConnectionA != null) {
                                            try {
                                                errorStream = httpURLConnectionA.getErrorStream();
                                                try {
                                                    bArrA2 = n0.a(errorStream, this.f129b);
                                                    if (errorStream != null) {
                                                        errorStream.close();
                                                    }
                                                } catch (Throwable th15) {
                                                    if (errorStream == null) {
                                                        throw th15;
                                                    }
                                                    try {
                                                        errorStream.close();
                                                        throw th15;
                                                    } catch (Throwable th16) {
                                                        th15.addSuppressed(th16);
                                                        throw th15;
                                                    }
                                                    bArr = bArrA2;
                                                    bArrA2 = bArrA;
                                                    a7.a(httpURLConnectionA, this.f129b);
                                                    cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                                                }
                                            } catch (Throwable th17) {
                                                this.f129b.O().a("NetworkCommunicationThread", th);
                                                HashMap map5 = new HashMap();
                                                CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map5);
                                                this.f129b.E().a("NetworkCommunicationThread", "processRequest", th17, map5);
                                            }
                                        }
                                        bArr = bArrA2;
                                        bArrA2 = bArrA;
                                        a7.a(httpURLConnectionA, this.f129b);
                                        cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                                    } catch (Throwable th18) {
                                        a7.a(httpURLConnectionA, this.f129b);
                                        throw th18;
                                    }
                                }
                            }
                        } catch (Throwable th19) {
                            th2 = th19;
                            bArrA = null;
                        }
                    } else {
                        bArr = null;
                        jElapsedRealtime = jElapsedRealtime3;
                        th = null;
                    }
                } catch (Throwable th20) {
                    th = th20;
                    bArrA = null;
                    try {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        this.f129b.O().a("NetworkCommunicationThread", th);
                        this.f129b.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f129b.O().d("NetworkCommunicationThread", "Failed to make HTTP request", th);
                        }
                        if (httpURLConnectionA != null) {
                            try {
                                errorStream = httpURLConnectionA.getErrorStream();
                                try {
                                    bArrA2 = n0.a(errorStream, this.f129b);
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                } catch (Throwable th110) {
                                    if (errorStream == null) {
                                        throw th110;
                                    }
                                    try {
                                        errorStream.close();
                                        throw th110;
                                    } catch (Throwable th111) {
                                        th110.addSuppressed(th111);
                                        throw th110;
                                    }
                                    bArr = bArrA2;
                                    bArrA2 = bArrA;
                                    a7.a(httpURLConnectionA, this.f129b);
                                    cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                                }
                            } catch (Throwable th112) {
                                this.f129b.O().a("NetworkCommunicationThread", th);
                                HashMap map6 = new HashMap();
                                CollectionUtils.putStringIfValid("details", "responseErrorDataInputStream", map6);
                                this.f129b.E().a("NetworkCommunicationThread", "processRequest", th112, map6);
                            }
                        }
                        bArr = bArrA2;
                        bArrA2 = bArrA;
                        a7.a(httpURLConnectionA, this.f129b);
                        cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
                    } catch (Throwable th113) {
                        a7.a(httpURLConnectionA, this.f129b);
                        throw th113;
                    }
                }
            } catch (Throwable th21) {
                th = th21;
                httpURLConnectionA = null;
                bArrA = null;
            }
            a7.a(httpURLConnectionA, this.f129b);
            cVar.g.execute(new nc(cVar, d.a().a(iHttpUrlConnectionGetResponseCode).a(bArrA2).b(bArr).a(jElapsedRealtime - jElapsedRealtime2).a(th).a()));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.a).openConnection();
            httpURLConnection.setRequestMethod(cVar.f130b);
            httpURLConnection.setConnectTimeout(cVar.e);
            httpURLConnection.setReadTimeout(cVar.e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.f131c.isEmpty()) {
                for (Map.Entry entry : cVar.f131c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {
        private static final AtomicInteger i = new AtomicInteger();
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f131c;
        private final byte[] d;
        private final int e;
        private final Consumer f;
        private final Executor g;
        private final int h;

        public static class a {
            private String a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f132b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Map f133c = new HashMap();
            private byte[] d;
            private int e;
            private Consumer f;
            private Executor g;

            public a a(String str) {
                this.a = str;
                return this;
            }

            public a b(String str) {
                this.f132b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.f133c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.f133c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public a a(int i) {
                this.e = i;
                return this;
            }

            public a a(Consumer consumer) {
                this.f = consumer;
                return this;
            }

            public a a(Executor executor) {
                this.g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.f130b = aVar.f132b;
            this.f131c = aVar.f133c != null ? aVar.f133c : Collections.emptyMap();
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = i.incrementAndGet();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
        public int compareTo(c cVar) {
            return this.h - cVar.h;
        }
    }

    public static class d {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f135c;
        private final long d;
        private final Throwable e;

        public static class a {
            private int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private byte[] f136b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private byte[] f137c;
            private long d;
            private Throwable e;

            public a a(int i) {
                this.a = i;
                return this;
            }

            public a b(byte[] bArr) {
                this.f137c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.f136b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.e = th;
                return this;
            }

            public a a(long j) {
                this.d = j;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.f134b = aVar.f136b;
            this.f135c = aVar.f137c;
            this.d = aVar.d;
            this.e = aVar.e;
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.a;
        }

        public int c() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.e;
            if (th == null) {
                return this.f134b;
            }
            throw th;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.f135c;
        }
    }

    public void a() {
        for (int i = 0; i < ((Integer) this.f128b.a(l4.P)).intValue(); i++) {
            new b(this.a, i, this.f128b).start();
        }
    }

    public q3(com.applovin.impl.sdk.k kVar) {
        this.f128b = kVar;
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
