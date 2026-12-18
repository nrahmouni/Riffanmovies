package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import db.c;
import fi.b0;
import ih.s;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SVGAParser.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SVGAParser {
    public Context a;
    public volatile int b;
    public volatile int c;
    public FileDownloader d;
    public static final b h = new b(null);
    public static final AtomicInteger e = new AtomicInteger(0);
    public static SVGAParser f = new SVGAParser(null);
    public static ExecutorService g = Executors.newCachedThreadPool(a.a);

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static class FileDownloader {
        public boolean a;

        /* JADX INFO: compiled from: SVGAParser.kt */
        public static final class a implements Runnable {
            public final /* synthetic */ URL b;
            public final /* synthetic */ Ref.BooleanRef c;
            public final /* synthetic */ l d;
            public final /* synthetic */ l e;

            public a(URL url, Ref.BooleanRef booleanRef, l lVar, l lVar2) {
                this.b = url;
                this.c = booleanRef;
                this.d = lVar;
                this.e = lVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    db.c cVar = db.c.a;
                    cVar.d("SVGAParser", "================ svga file download start ================");
                    if (HttpResponseCache.getInstalled() == null && !FileDownloader.this.a()) {
                        cVar.b("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                        cVar.b("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                    }
                    URLConnection uRLConnectionOpenConnection = this.b.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        uRLConnectionOpenConnection = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    if (this.c.element) {
                                        db.c.a.e("SVGAParser", "================ svga file download canceled ================");
                                        break;
                                    }
                                    int i = inputStream.read(bArr, 0, 4096);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                }
                                if (this.c.element) {
                                    db.c.a.e("SVGAParser", "================ svga file download canceled ================");
                                    th.b.a(byteArrayOutputStream, null);
                                    th.b.a(inputStream, null);
                                    return;
                                }
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                try {
                                    db.c.a.d("SVGAParser", "================ svga file download complete ================");
                                    this.d.invoke(byteArrayInputStream);
                                    s sVar = s.a;
                                    th.b.a(byteArrayInputStream, null);
                                    th.b.a(byteArrayOutputStream, null);
                                    th.b.a(inputStream, null);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.b.a(byteArrayInputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    th.b.a(byteArrayOutputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                th.b.a(inputStream, th5);
                                throw th6;
                            }
                        }
                        try {
                            throw th5;
                        } catch (Throwable th7) {
                            th.b.a(inputStream, th5);
                            throw th7;
                        }
                    }
                } catch (Exception e) {
                    db.c cVar2 = db.c.a;
                    cVar2.b("SVGAParser", "================ svga file download fail ================");
                    cVar2.b("SVGAParser", "error: " + e.getMessage());
                    e.printStackTrace();
                    this.e.invoke(e);
                }
            }
        }

        public final boolean a() {
            return this.a;
        }

        public vh.a<s> b(URL url, l<? super InputStream, s> lVar, l<? super Exception, s> lVar2) {
            p.h(url, VideoLookHistoryEntry.URL);
            p.h(lVar, "complete");
            p.h(lVar2, "failure");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            vh.a<s> aVar = new vh.a<s>() { // from class: com.opensource.svgaplayer.SVGAParser$FileDownloader$resume$cancelBlock$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m4invoke();
                    return s.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m4invoke() {
                    booleanRef.element = true;
                }
            };
            SVGAParser.h.a().execute(new a(url, booleanRef, lVar, lVar2));
            return aVar;
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class a implements ThreadFactory {
        public static final a a = new a();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SVGAParser-Thread-" + SVGAParser.e.getAndIncrement());
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public interface c {
        void a(SVGAVideoEntity sVGAVideoEntity);

        void onError();
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class d implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ c c;

        public d(String str, c cVar) {
            this.b = str;
            this.c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AssetManager assets;
            InputStream inputStreamOpen;
            Context context = SVGAParser.this.a;
            if (context == null || (assets = context.getAssets()) == null || (inputStreamOpen = assets.open(this.b)) == null) {
                return;
            }
            SVGAParser.this.p(inputStreamOpen, SVGACache.c.c("file:///assets/" + this.b), this.c, true);
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class e implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ c c;

        public e(String str, c cVar) {
            this.b = str;
            this.c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SVGACache.c.g()) {
                SVGAParser.this.o(this.b, this.c);
            } else {
                SVGAParser.this.a(this.b, this.c);
            }
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class f implements Runnable {
        public final /* synthetic */ c a;
        public final /* synthetic */ SVGAVideoEntity b;

        public f(c cVar, SVGAVideoEntity sVGAVideoEntity) {
            this.a = cVar;
            this.b = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            db.c.a.d("SVGAParser", "================ parser complete ================");
            c cVar = this.a;
            if (cVar != null) {
                cVar.a(this.b);
            }
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class g implements Runnable {
        public final /* synthetic */ c a;

        public g(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = this.a;
            if (cVar != null) {
                cVar.onError();
            }
        }
    }

    /* JADX INFO: compiled from: SVGAParser.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final ExecutorService a() {
            return SVGAParser.g;
        }
    }

    public static /* synthetic */ void q(SVGAParser sVGAParser, InputStream inputStream, String str, c cVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.p(inputStream, str, cVar, z);
    }

    public final void a(final String str, final c cVar) {
        FileInputStream fileInputStream;
        p.h(str, "cacheKey");
        File fileE = SVGACache.c.e(str);
        try {
            try {
                db.c cVar2 = db.c.a;
                cVar2.d("SVGAParser", "cache.binary change to entity");
                fileInputStream = new FileInputStream(fileE);
                try {
                    try {
                        byte[] bArrW = w(fileInputStream);
                        if (bArrW != null) {
                            cVar2.d("SVGAParser", "cache.inflate start");
                            byte[] bArrT = t(bArrW);
                            if (bArrT != null) {
                                cVar2.d("SVGAParser", "cache.inflate success");
                                Object objF = MovieEntity.ADAPTER.f(bArrT);
                                p.c(objF, "MovieEntity.ADAPTER.decode(inflateBytes)");
                                final SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity((MovieEntity) objF, new File(str), this.b, this.c);
                                sVGAVideoEntity.t(new vh.a<s>() { // from class: com.opensource.svgaplayer.SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m5invoke();
                                        return s.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m5invoke() {
                                        c.a.d("SVGAParser", "cache.prepare success");
                                        this.u(sVGAVideoEntity, cVar);
                                    }
                                });
                            } else {
                                s("cache.inflate(bytes) cause exception", cVar);
                            }
                        } else {
                            s("cache.readAsBytes(inputStream) cause exception", cVar);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th.b.a(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    v(e2, cVar);
                }
                fileInputStream.close();
                s sVar = s.a;
                th.b.a(fileInputStream, null);
            } catch (Throwable th3) {
                fileInputStream.close();
                throw th3;
            }
        } catch (Exception e3) {
            db.c.a.c("SVGAParser", "cache.binary change to entity fail", e3);
            if (!fileE.exists()) {
                fileE = null;
            }
            if (fileE != null) {
                fileE.delete();
            }
            v(e3, cVar);
        }
    }

    public final void b(InputStream inputStream, String str, c cVar) {
        p.h(inputStream, "inputStream");
        p.h(str, "cacheKey");
        g.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, cVar));
    }

    public final void n(String str, c cVar) {
        p.h(str, VideoLookHistoryEntry.NAME);
        if (this.a == null) {
            db.c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            db.c.a.d("SVGAParser", "================ decode from assets ================");
            g.execute(new d(str, cVar));
        } catch (Exception e2) {
            v(e2, cVar);
        }
    }

    public final void o(String str, c cVar) {
        File cacheDir;
        db.c cVar2 = db.c.a;
        cVar2.d("SVGAParser", "================ decode from cache ================");
        cVar2.a("SVGAParser", "decodeFromCacheKey called with cacheKey : " + str);
        if (this.a == null) {
            cVar2.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.a;
            sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath());
            sb.append("/");
            sb.append(str);
            sb.append("/");
            File file = new File(sb.toString());
            File file2 = new File(file, "movie.binary");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                try {
                    cVar2.d("SVGAParser", "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        cVar2.d("SVGAParser", "binary change to entity success");
                        Object objC = MovieEntity.ADAPTER.c(fileInputStream);
                        p.c(objC, "MovieEntity.ADAPTER.decode(it)");
                        u(new SVGAVideoEntity((MovieEntity) objC, file, this.b, this.c), cVar);
                        s sVar = s.a;
                        th.b.a(fileInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th.b.a(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    db.c.a.c("SVGAParser", "binary change to entity fail", e2);
                    file.delete();
                    file2.delete();
                    throw e2;
                }
            }
            File file3 = new File(file, "movie.spec");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 != null) {
                try {
                    cVar2.d("SVGAParser", "spec change to entity");
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i = fileInputStream2.read(bArr, 0, 2048);
                                if (i == -1) {
                                    JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                                    db.c.a.d("SVGAParser", "spec change to entity success");
                                    u(new SVGAVideoEntity(jSONObject, file, this.b, this.c), cVar);
                                    s sVar2 = s.a;
                                    th.b.a(byteArrayOutputStream, null);
                                    th.b.a(fileInputStream2, null);
                                    return;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th.b.a(fileInputStream2, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                th.b.a(byteArrayOutputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            th.b.a(fileInputStream2, th6);
                            throw th7;
                        }
                    }
                } catch (Exception e3) {
                    db.c.a.c("SVGAParser", "spec change to entity fail", e3);
                    file.delete();
                    file3.delete();
                    throw e3;
                }
            }
        } catch (Exception e4) {
            v(e4, cVar);
        }
    }

    public final void p(InputStream inputStream, String str, c cVar, boolean z) {
        p.h(inputStream, "inputStream");
        p.h(str, "cacheKey");
        if (this.a == null) {
            db.c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        } else {
            db.c.a.d("SVGAParser", "================ decode from input stream ================");
            g.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, cVar, z));
        }
    }

    public final vh.a<s> r(URL url, final c cVar) {
        p.h(url, VideoLookHistoryEntry.URL);
        if (this.a == null) {
            db.c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        db.c cVar2 = db.c.a;
        cVar2.d("SVGAParser", "================ decode from url ================");
        SVGACache sVGACache = SVGACache.c;
        final String strD = sVGACache.d(url);
        if (!sVGACache.f(strD)) {
            cVar2.d("SVGAParser", "no cached, prepare to download");
            return this.d.b(url, new l<InputStream, s>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromURL$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((InputStream) obj);
                    return s.a;
                }

                public final void invoke(InputStream inputStream) {
                    p.h(inputStream, "it");
                    if (SVGACache.c.g()) {
                        SVGAParser.q(this.this$0, inputStream, strD, cVar, false, 8, null);
                    } else {
                        this.this$0.b(inputStream, strD, cVar);
                    }
                }
            }, new l<Exception, s>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromURL$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Exception) obj);
                    return s.a;
                }

                public final void invoke(Exception exc) {
                    p.h(exc, "it");
                    this.this$0.v(exc, cVar);
                }
            });
        }
        cVar2.d("SVGAParser", "this url cached");
        g.execute(new e(strD, cVar));
        return null;
    }

    public final void s(String str, c cVar) {
        p.h(str, MRAIDPresenter.ERROR);
        db.c.a.d("SVGAParser", str);
        v(new Exception(str), cVar);
    }

    public final byte[] t(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int iInflate = inflater.inflate(bArr2, 0, 2048);
                if (iInflate <= 0) {
                    inflater.end();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    th.b.a(byteArrayOutputStream, null);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr2, 0, iInflate);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th.b.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    public final void u(SVGAVideoEntity sVGAVideoEntity, c cVar) {
        new Handler(Looper.getMainLooper()).post(new f(cVar, sVGAVideoEntity));
    }

    public final byte[] w(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr, 0, 2048);
                if (i <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    th.b.a(byteArrayOutputStream, null);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                th.b.a(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public final void x(InputStream inputStream, String str) throws Exception {
        db.c.a.d("SVGAParser", "================ unzip prepare ================");
        File fileB = SVGACache.c.b(str);
        fileB.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            s sVar = s.a;
                            th.b.a(zipInputStream, null);
                            th.b.a(bufferedInputStream, null);
                            return;
                        }
                        String name = nextEntry.getName();
                        p.c(name, "zipItem.name");
                        if (!b0.U(name, "../", false, 2, null)) {
                            String name2 = nextEntry.getName();
                            p.c(name2, "zipItem.name");
                            if (!b0.U(name2, "/", false, 2, null)) {
                                FileOutputStream fileOutputStream = new FileOutputStream(new File(fileB, nextEntry.getName()));
                                try {
                                    byte[] bArr = new byte[2048];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i <= 0) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    s sVar2 = s.a;
                                    th.b.a(fileOutputStream, null);
                                    db.c.a.b("SVGAParser", "================ unzip complete ================");
                                    zipInputStream.closeEntry();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.b.a(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            th.b.a(zipInputStream, th3);
                            throw th4;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        th.b.a(bufferedInputStream, th);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    th.b.a(bufferedInputStream, th6);
                    throw th7;
                }
            }
        } catch (Exception e2) {
            db.c cVar = db.c.a;
            cVar.b("SVGAParser", "================ unzip error ================");
            cVar.c("SVGAParser", MRAIDPresenter.ERROR, e2);
            fileB.delete();
            throw e2;
        }
    }

    public SVGAParser(Context context) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        this.a = applicationContext;
        SVGACache.c.i(context);
        this.d = new FileDownloader();
    }

    public final void v(Exception exc, c cVar) {
        exc.printStackTrace();
        db.c cVar2 = db.c.a;
        cVar2.b("SVGAParser", "================ parser error ================");
        cVar2.c("SVGAParser", MRAIDPresenter.ERROR, exc);
        new Handler(Looper.getMainLooper()).post(new g(cVar));
    }
}
