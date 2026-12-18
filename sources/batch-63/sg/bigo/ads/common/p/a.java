package sg.bigo.ads.common.p;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.media3.extractor.ts.DtsReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a {

    @NonNull
    public sg.bigo.ads.common.h.a.a b;
    public final Map<String, C0014a> a = new ConcurrentHashMap();
    private final List<C0014a> e = new CopyOnWriteArrayList();
    private long f = -1L;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final byte[] d = new byte[0];

    /* JADX INFO: renamed from: sg.bigo.ads.common.p.a$a, reason: collision with other inner class name */
    public class C0014a {
        public final String a;

        @Nullable
        public final String b;
        public volatile boolean c;
        private final boolean e;
        private final List<g> f;

        private C0014a(@NonNull String str, @Nullable String str2, boolean z, g gVar) {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            this.c = false;
            this.a = str;
            this.b = str2;
            this.e = z;
            arrayList.add(gVar);
        }

        public /* synthetic */ C0014a(a aVar, String str, String str2, boolean z, g gVar, byte b) {
            this(str, str2, z, gVar);
        }

        public static /* synthetic */ void a(C0014a c0014a, Context context, int i, String str, String str2) {
            synchronized (a.this.d) {
                sg.bigo.ads.common.t.a.a(0, 5, a.this.a(), "Failed to download image: " + c0014a.a);
                Iterator<g> it = c0014a.f.iterator();
                while (it.hasNext()) {
                    it.next().a(i, str, str2);
                }
                a.this.a.remove(c0014a.a);
                a.this.c(context);
            }
        }

        public static /* synthetic */ void a(C0014a c0014a, Context context, final Bitmap bitmap, final String str, final long j2, final String str2) {
            synchronized (a.this.d) {
                sg.bigo.ads.common.t.a.a(0, 4, a.this.a(), "Succeed to download image: " + c0014a.a);
                for (final g gVar : c0014a.f) {
                    a.this.c.post(new Runnable() { // from class: sg.bigo.ads.common.p.a.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            gVar.a(bitmap, new f(1, str, j2, str2, C0014a.this.a));
                        }
                    });
                }
                a.this.a.remove(c0014a.a);
                a.this.c(context);
            }
        }

        public final void a(@Nullable Executor executor, final Context context) {
            if (this.c) {
                return;
            }
            this.c = true;
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(sg.bigo.ads.common.y.a.a(), new sg.bigo.ads.common.u.b.d(this.a), this.e, context);
            if (executor == null) {
                executor = sg.bigo.ads.common.u.a.e.h();
            }
            ((sg.bigo.ads.common.u.b.c) aVar).k = executor;
            sg.bigo.ads.common.u.g.a(aVar, new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.a>() { // from class: sg.bigo.ads.common.p.a.a.2
                public final /* bridge */ /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar2) {
                    return aVar2;
                }

                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
                    sg.bigo.ads.common.u.c.a aVar2 = (sg.bigo.ads.common.u.c.a) cVar2;
                    C0014a.this.c = false;
                    String strA = aVar2.a("Content-Type");
                    sg.bigo.ads.common.t.a.a(0, 4, a.this.a(), "Content-Type:".concat(String.valueOf(strA)));
                    if (Build.VERSION.SDK_INT == 28 && "image/webp".equalsIgnoreCase(strA)) {
                        C0014a.a(C0014a.this, context, 1303, "Not support parsing webp images in Android P.", strA);
                        return;
                    }
                    C0014a c0014a = C0014a.this;
                    String strA2 = a.a(c0014a.a, c0014a.b);
                    a aVar3 = a.this;
                    Context context2 = context;
                    InputStream inputStream = aVar2.b;
                    sg.bigo.ads.common.c cVarA = inputStream == null ? null : aVar3.a(aVar3.a(inputStream, strA2, context2).getPath(), context2);
                    if (cVarA == null) {
                        C0014a.a(C0014a.this, context, 1304, "Failed to parse image.", strA);
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, 4, a.this.a(), "mimeType:" + cVarA.b);
                    if (q.a(cVarA.b)) {
                        cVarA.b = strA;
                    }
                    a.this.a(context, strA2, cVarA);
                    C0014a.a(C0014a.this, context, cVarA.a, cVarA.b, sg.bigo.ads.common.utils.f.a(a.this.c(context, strA2), 2), cVarA.c);
                    a.this.d(context);
                }

                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
                    C0014a.this.c = false;
                    C0014a.a(C0014a.this, context, hVar.a, hVar.getMessage(), kf.b.ANONYMOUS_REGION_ID);
                }
            });
        }

        public final void a(g gVar) {
            synchronized (a.this.d) {
                this.f.add(gVar);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0014a.class != obj.getClass()) {
                return false;
            }
            return this.a.equals(((C0014a) obj).a);
        }
    }

    public static String a(String str, String str2) {
        return !TextUtils.isEmpty(str2) ? str2 : String.valueOf(str.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, @Nullable Executor executor, @NonNull String str, @Nullable String str2, boolean z, g gVar) {
        int i;
        String str3;
        if (!URLUtil.isNetworkUrl(str)) {
            i = 1301;
            str3 = "Unknown scheme.";
        } else {
            if (!this.b.b()) {
                sg.bigo.ads.common.t.a.a(0, 3, a(), "Obtain the bitmap through network.");
                synchronized (this.d) {
                    if (this.a.containsKey(str)) {
                        sg.bigo.ads.common.t.a.a(0, 3, a(), "The target url is already in the requesting list: ".concat(String.valueOf(str)));
                        C0014a c0014a = this.a.get(str);
                        if (c0014a != null) {
                            c0014a.a(gVar);
                        }
                    } else {
                        C0014a c0014a2 = new C0014a(this, str, str2, z, gVar, (byte) 0);
                        int iIndexOf = this.e.indexOf(c0014a2);
                        if (iIndexOf >= 0) {
                            sg.bigo.ads.common.t.a.a(0, 3, a(), "The target url is already in the waiting list: ".concat(String.valueOf(str)));
                            C0014a c0014a3 = this.e.get(iIndexOf);
                            c0014a3.a(gVar);
                            if (executor != null) {
                                this.e.remove(c0014a3);
                                a(context, executor, c0014a3);
                            }
                        } else if (executor != null) {
                            a(context, executor, c0014a2);
                        } else {
                            this.e.add(c0014a2);
                            c(context);
                        }
                    }
                }
                return;
            }
            i = 1302;
            str3 = "Unable to download image.";
        }
        gVar.a(i, str3, kf.b.ANONYMOUS_REGION_ID);
    }

    private synchronized void a(final Context context, @NonNull final Executor executor, final C0014a c0014a) {
        if (executor == null || c0014a == null) {
            return;
        }
        this.a.put(c0014a.a, c0014a);
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.common.p.a.3
            @Override // java.lang.Runnable
            public final void run() {
                c0014a.a(executor, context);
            }
        });
    }

    public static /* synthetic */ void a(a aVar, Context context) {
        File[] fileArrListFiles;
        if (sg.bigo.ads.common.n.d.b()) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, aVar.a(), "Start check and delete expired images.");
        File file = new File(aVar.b(context));
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: sg.bigo.ads.common.p.a.6
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(File file2, File file3) {
                long jLastModified = file2.lastModified() - file3.lastModified();
                if (jLastModified > 0) {
                    return -1;
                }
                return jLastModified == 0 ? 0 : 1;
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis() - aVar.b.d;
        for (int i = 0; i < fileArrListFiles.length; i++) {
            File file2 = fileArrListFiles[i];
            if (i >= aVar.b() || file2.lastModified() <= jCurrentTimeMillis) {
                file2.delete();
            }
        }
    }

    @NonNull
    public final File a(@NonNull InputStream inputStream, String str, Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        String strB = b(context);
        sg.bigo.ads.common.utils.f.a(strB, str);
        File file = new File(strB, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[DtsReader.EXTSS_HEADER_SIZE_MAX];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                sg.bigo.ads.common.utils.g.a(inputStream);
                sg.bigo.ads.common.utils.g.a(fileOutputStream);
            } catch (IOException unused) {
                fileOutputStream2 = fileOutputStream;
                sg.bigo.ads.common.utils.g.a(inputStream);
                sg.bigo.ads.common.utils.g.a(fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                sg.bigo.ads.common.utils.g.a(inputStream);
                sg.bigo.ads.common.utils.g.a(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
        }
        return file;
    }

    public abstract String a();

    public abstract sg.bigo.ads.common.c a(Context context, String str);

    public final sg.bigo.ads.common.c a(String str, Context context) {
        return this instanceof d ? sg.bigo.ads.common.utils.d.b(str) : sg.bigo.ads.common.utils.d.b(str, context);
    }

    public abstract void a(Context context);

    public abstract void a(Context context, String str, sg.bigo.ads.common.c cVar);

    public final void a(final Context context, @Nullable final Executor executor, @NonNull final String str, final boolean z, final g gVar) {
        String strA = a(str, (String) null);
        final sg.bigo.ads.common.c cVarA = a(context, strA);
        if (cVarA != null) {
            if (!cVarA.a.isRecycled()) {
                sg.bigo.ads.common.t.a.a(0, 3, a(), "Get bitmap from cache, mimeType=" + cVarA.b);
                this.c.post(new Runnable() { // from class: sg.bigo.ads.common.p.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        g gVar2 = gVar;
                        sg.bigo.ads.common.c cVar = cVarA;
                        gVar2.a(cVar.a, new f(2, cVar.b, 0L, cVar.c, str));
                    }
                });
                return;
            }
            b(context, strA);
        }
        if (!sg.bigo.ads.common.utils.f.b(c(context, strA))) {
            a(context, executor, str, null, z, gVar);
            return;
        }
        final String strA2 = a(str, (String) null);
        final String strC = c(context, strA2);
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.common.p.a.2
            public final /* synthetic */ String g = null;

            @Override // java.lang.Runnable
            public final void run() {
                final sg.bigo.ads.common.c cVarA2 = a.this.a(strC, context);
                if (cVarA2 == null) {
                    a.this.a(context, executor, str, this.g, z, gVar);
                    return;
                }
                a.this.a(context, strA2, cVarA2);
                final long jA = sg.bigo.ads.common.utils.f.a(strC, 2);
                sg.bigo.ads.common.t.a.a(0, 3, a.this.a(), "Obtain the bitmap from local file, mimeType=" + cVarA2.b);
                a.this.c.post(new Runnable() { // from class: sg.bigo.ads.common.p.a.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        g gVar2 = gVar;
                        sg.bigo.ads.common.c cVar = cVarA2;
                        gVar2.a(cVar.a, new f(0, cVar.b, jA, cVar.c, str));
                    }
                });
                new File(strC).setLastModified(System.currentTimeMillis());
                a.this.d(context);
            }
        });
    }

    public final void a(sg.bigo.ads.common.h.a.a aVar) {
        this.b = aVar;
    }

    public final boolean a(String str) {
        boolean zContainsKey;
        synchronized (this.d) {
            zContainsKey = this.a.containsKey(str);
            if (!zContainsKey) {
                Iterator<C0014a> it = this.e.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().a, str)) {
                        zContainsKey = true;
                        break;
                    }
                }
            }
        }
        return zContainsKey;
    }

    public abstract int b();

    public abstract String b(Context context);

    public abstract void b(Context context, String str);

    public abstract String c(Context context, String str);

    public final synchronized void c(final Context context) {
        if (this.e.isEmpty()) {
            return;
        }
        sg.bigo.ads.common.t.a.a(0, 3, a(), "scheduleDownload");
        while (true) {
            if (!(this.a.size() < this.b.a)) {
                sg.bigo.ads.common.t.a.a(0, 3, a(), "Current size of waiting list: " + this.e.size());
                return;
            }
            if (this.e.isEmpty()) {
                return;
            }
            final C0014a c0014aRemove = this.e.remove(0);
            this.a.put(c0014aRemove.a, c0014aRemove);
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.common.p.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    c0014aRemove.a(null, context);
                }
            });
        }
    }

    public final synchronized void d(final Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f > 3600000) {
            this.f = jCurrentTimeMillis;
            sg.bigo.ads.common.n.d.a(0, new Runnable() { // from class: sg.bigo.ads.common.p.a.5
                @Override // java.lang.Runnable
                public final void run() {
                    a.a(a.this, context);
                }
            });
        }
    }

    public final boolean d(Context context, String str) {
        String strA = a(str, (String) null);
        return a(context, strA) != null || sg.bigo.ads.common.utils.f.b(c(context, strA));
    }

    public final void e(Context context) {
        synchronized (this.d) {
            this.e.clear();
            this.a.clear();
            a(context);
        }
    }
}
