package sg.bigo.ads.core.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.f;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements sg.bigo.ads.common.h.b.a, sg.bigo.ads.core.player.a.c {
    public static b a = new b();

    @NonNull
    public Context c;
    public List<o> d;
    public List<o> e;
    public Map<String, a> f;
    public sg.bigo.ads.common.h.b g;
    public sg.bigo.ads.core.player.a h;
    public sg.bigo.ads.common.h.a.a i;
    private sg.bigo.ads.core.player.a.d k;
    public final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f82j = 0L;

    public interface a {
        void a();

        void a(int i);

        void a(String str, sg.bigo.ads.common.h.a aVar);

        void b(int i);
    }

    private b() {
    }

    private static sg.bigo.ads.api.a.d a(@NonNull o oVar) {
        h hVar;
        if (!oVar.aQ() || oVar.aR() || (hVar = i.a) == null || hVar.r() == null) {
            return null;
        }
        return hVar.r();
    }

    private static sg.bigo.ads.common.h.a a(Context context, String str, String str2, @NonNull o oVar, sg.bigo.ads.api.a.d dVar) {
        if (dVar == null) {
            return new sg.bigo.ads.common.h.a(str, oVar.a(context), str2, oVar.aQ(), oVar.al(), oVar.aR(), null);
        }
        return new sg.bigo.ads.common.h.a(str, oVar.a(context), str2, oVar.aQ(), oVar.al(), false, new sg.bigo.ads.common.h.c(dVar.a(oVar.v(), oVar.x()), dVar.c(oVar.x()), dVar.a(oVar.x()), dVar.b(oVar.x()), dVar.d(oVar.x())));
    }

    public static b a() {
        return a;
    }

    private void a(File file) {
        sg.bigo.ads.common.h.b.a("filterAdFiles dir = " + file.getAbsolutePath(), null);
        if (file.exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strD = sg.bigo.ads.common.o.d(this.c);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: sg.bigo.ads.core.player.b.4
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file2, File file3) {
                    long jLastModified = file2.lastModified() - file3.lastModified();
                    if (jLastModified > 0) {
                        return -1;
                    }
                    return jLastModified == 0 ? 0 : 1;
                }
            });
            for (int i = 0; i < fileArrListFiles.length; i++) {
                File file2 = fileArrListFiles[i];
                sg.bigo.ads.common.h.a.a aVar = this.i;
                long jLastModified = file2.lastModified();
                int iA = aVar.a();
                boolean z = true;
                if (!(aVar.d + jLastModified < jCurrentTimeMillis) && i < iA) {
                    z = false;
                }
                sg.bigo.ads.common.t.a.a(0, 3, "DownloadConfig", "needDelete lastModifiedTs=" + jLastModified + ", numTmp=" + iA);
                if (z) {
                    sg.bigo.ads.common.h.b.a("delete expired file name = " + file2.getName(), null);
                    File file3 = new File(strD, file2.getName());
                    if (file3.exists()) {
                        sg.bigo.ads.common.h.b.a("delete expired cover name = " + file2.getName(), null);
                        file3.delete();
                    }
                    file2.delete();
                }
            }
        }
    }

    private boolean a(o oVar, sg.bigo.ads.common.h.a aVar) {
        return TextUtils.equals(oVar.b(this.c), aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, @NonNull o oVar, a aVar) {
        String strAO = oVar.aO();
        String strAP = oVar.aP();
        sg.bigo.ads.common.h.a aVarA = a(context, strAO, strAP, oVar, a(oVar));
        if (aVarA.c()) {
            sg.bigo.ads.common.t.a.a(0, 3, "DownloadInfo", "info SupportFillTime: " + aVarA.toString());
            this.e.add(oVar);
        }
        boolean z = i.a.n().a(9) && URLUtil.isHttpUrl(strAO);
        if (z) {
            sg.bigo.ads.core.d.b.a(oVar, strAO, "Invalid http url", 0L, 0L, 2, "", false);
        }
        if (!z && !q.a((CharSequence) strAO) && !q.a((CharSequence) strAP)) {
            this.d.add(oVar);
            this.f.put(oVar.aI(), aVar);
            sg.bigo.ads.common.h.b.a("downloadMedia", aVarA);
            this.g.a(aVarA, false);
            this.h.a(aVarA);
            return;
        }
        oVar.i(5);
        if (!aVarA.c()) {
            aVar.b(z ? 10118 : 10103);
            return;
        }
        aVar.a();
        this.f.put(oVar.aI(), aVar);
        this.h.c(aVarA);
    }

    public static /* synthetic */ void b(b bVar) {
        bVar.a(new File(sg.bigo.ads.common.o.b(bVar.c)));
        bVar.a(new File(sg.bigo.ads.common.o.c(bVar.c)));
    }

    private static sg.bigo.ads.core.player.a.d d() {
        sg.bigo.ads.common.h.b.a("start HttpProxyCacheServer ServerSocket", null);
        return new sg.bigo.ads.core.player.a.d();
    }

    private void e() {
        if (System.currentTimeMillis() - this.f82j > 3600000) {
            c();
        }
    }

    public final void a(final Context context, @NonNull final o oVar, final a aVar) {
        if (!this.b.get()) {
            sg.bigo.ads.common.h.b.a("please execute initAdResource first", null);
        } else if (sg.bigo.ads.common.n.d.a()) {
            b(context, oVar, aVar);
        } else {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(context, oVar, aVar);
                }
            });
        }
    }

    public final void a(final String str, final ValueCallback<Boolean> valueCallback) {
        if (this.b.get()) {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    ValueCallback valueCallback2 = valueCallback;
                    sg.bigo.ads.common.h.b bVar = b.this.g;
                    String str2 = str;
                    valueCallback2.onReceiveValue(Boolean.valueOf(sg.bigo.ads.common.h.b.a(bVar.a, str2) || sg.bigo.ads.common.h.b.a(bVar.c, str2)));
                }
            });
        } else {
            valueCallback.onReceiveValue(Boolean.FALSE);
        }
    }

    public final void a(sg.bigo.ads.common.h.a aVar) {
        Iterator<o> it = this.d.iterator();
        boolean z = !q.a((CharSequence) aVar.p);
        while (z && it.hasNext()) {
            o next = it.next();
            if (a(next, aVar)) {
                next.d(aVar.p);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f5 */
    public final void a(sg.bigo.ads.common.h.a aVar, int i, long j4) {
        String strExtractMetadata;
        int i2;
        int i3 = i;
        sg.bigo.ads.common.h.b.a("callback download completed source=".concat(String.valueOf(i)), aVar);
        int i4 = 2;
        int i5 = 1;
        boolean z = i3 == 2;
        n nVar = new n();
        if (!sg.bigo.ads.common.o.a(this.c, aVar.c)) {
            strExtractMetadata = "";
        } else if ((aVar.e == 1) && (!aVar.f)) {
            File file = new File(sg.bigo.ads.common.o.d(this.c), aVar.d);
            if ((!file.exists() || file.length() < 0) && aVar.a() != null && !TextUtils.isEmpty(aVar.d)) {
                String strA = aVar.a();
                if (z) {
                    strA = f.d(strA);
                }
                Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, 1);
                if (bitmapCreateVideoThumbnail != null) {
                    String strD = sg.bigo.ads.common.o.d(this.c);
                    f.a(strD + File.separator, aVar.d);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(strD, aVar.d));
                        bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                }
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(z ? f.d(aVar.a()) : aVar.a());
                nVar.a = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                nVar.b = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                nVar.c = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused4) {
                }
                strExtractMetadata = "";
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused5) {
                }
                throw th;
            }
        } else {
            strExtractMetadata = "";
        }
        String str = strExtractMetadata;
        boolean zA = b().a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (o oVar : this.d) {
            if (a(oVar, aVar)) {
                if (i3 == 0) {
                    oVar.h(i5);
                    oVar.i(4);
                } else if (i3 == i5) {
                    oVar.h(4);
                    oVar.i(4);
                } else if (i3 == i4) {
                    oVar.h(3);
                    oVar.i(3);
                }
                if (oVar.aN() && z) {
                    long j5 = aVar.i;
                    long j6 = j5 > 0 ? (aVar.g * 100) / j5 : 0L;
                    if (zA && !oVar.aV() && oVar.c(j6)) {
                        sg.bigo.ads.common.h.b.a("Video partial download done, target callback.", aVar);
                        arrayList.add(oVar);
                        i2 = 1;
                        sg.bigo.ads.core.d.b.a(oVar, aVar.b, i, j4, aVar.g / 1024, aVar.k, 2, "video", aVar.o);
                    } else {
                        i2 = 1;
                    }
                    i5 = i2;
                } else {
                    ArrayList arrayList3 = arrayList;
                    ArrayList arrayList4 = arrayList2;
                    int i6 = i5;
                    if (!z) {
                        arrayList3.add(oVar);
                        arrayList4.add(oVar);
                        sg.bigo.ads.core.d.b.a(oVar, aVar.b, i, j4, aVar.g / 1024, aVar.k, 2, "video", aVar.o);
                    }
                    i5 = i6;
                }
                i4 = 2;
                i3 = i;
            } else {
                sg.bigo.ads.common.h.b.a("not match addata=" + oVar.aJ(), aVar);
            }
        }
        ArrayList<o> arrayList5 = arrayList;
        String str2 = str;
        n nVar2 = nVar;
        boolean z2 = z;
        this.d.removeAll(arrayList2);
        boolean z3 = !q.a((CharSequence) str2);
        if (z3) {
            aVar.p = str2;
        }
        for (o oVar2 : arrayList5) {
            if (!oVar2.aV()) {
                if (z3) {
                    oVar2.d(str2);
                }
                nVar2.d = aVar.i;
                nVar2.e = aVar.h();
                oVar2.a(nVar2);
                a aVarRemove = this.f.remove(oVar2.aI());
                this.e.remove(oVar2);
                if (aVarRemove != null) {
                    sg.bigo.ads.common.h.b.a("listener is valid, execute AdProxy successful callback", aVar);
                    o.d dVarAA = oVar2.aA();
                    if (dVarAA != null) {
                        dVarAA.a(z2);
                    }
                    sg.bigo.ads.core.player.a aVar2 = this.h;
                    if (aVar2.b.containsKey(aVar.a)) {
                        sg.bigo.ads.common.n.d.a((Runnable) aVar2.b.get(aVar.a));
                        aVar2.b.remove(aVar.a);
                        sg.bigo.ads.common.t.a.a(0, 3, "AdFillStrategyManager", "stopFillTime: " + aVar.a);
                    }
                    aVar2.b(aVar);
                    aVarRemove.a(i);
                } else {
                    sg.bigo.ads.common.h.b.a("Not found target listener.", aVar);
                }
                oVar2.aW();
            }
        }
        if (z2) {
            return;
        }
        e();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x010f */
    public final void a(sg.bigo.ads.common.h.a aVar, String str, long j4, long j5) {
        String str2;
        o oVar;
        String str3;
        int i;
        sg.bigo.ads.common.h.b.a("callback download failed error= ".concat(String.valueOf(str)), aVar);
        this.h.b(aVar);
        Iterator<o> it = this.d.iterator();
        int i2 = 1;
        boolean z = !q.a((CharSequence) aVar.p);
        while (it.hasNext()) {
            o next = it.next();
            if (a(next, aVar)) {
                if (z) {
                    next.d(aVar.p);
                }
                if (next != null) {
                    if ("Unable to download media file.".equals(str) || "internal storage is not enough".equals(str)) {
                        i = 5;
                    } else {
                        i = j5 == 0 ? 0 : i2;
                    }
                    next.i(i);
                }
                if (!aVar.c() || "internal storage is not enough".equalsIgnoreCase(str)) {
                    str2 = "internal storage is not enough";
                    oVar = next;
                    a aVarRemove = this.f.remove(oVar.aI());
                    if (aVarRemove != null) {
                        sg.bigo.ads.core.d.b.a(oVar, aVar.b, str, j4, aVar.g / 1024, 2, "video", aVar.o);
                        sg.bigo.ads.common.h.b.a("listener is valid, execute AdProxy failure callback", aVar);
                        aVarRemove.b(q.a(str, -1));
                        this.f.remove(oVar.aI());
                    }
                    if (str2.equalsIgnoreCase(str)) {
                        this.e.remove(oVar);
                    }
                    it.remove();
                } else {
                    a aVar2 = this.f.get(next.aI());
                    if (aVar2 != null) {
                        str2 = "internal storage is not enough";
                        oVar = next;
                        sg.bigo.ads.core.d.b.a(next, aVar.b, str, j4, aVar.g / 1024, 2, "video", aVar.o);
                        if (oVar.bc() != 2) {
                            str3 = "video download failed when support fillStrategy, so download backupImg";
                        } else if (aVar.d()) {
                            str3 = "video download failed but filled success, so download backupImg";
                        } else {
                            sg.bigo.ads.common.h.b.a("video download failed and filled fail, so don't download backupImg", aVar);
                        }
                        sg.bigo.ads.common.h.b.a(str3, aVar);
                        aVar2.a();
                    } else {
                        str2 = "internal storage is not enough";
                        oVar = next;
                    }
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.e.remove(oVar);
                }
                it.remove();
            } else {
                z = z;
            }
            z = z;
            i2 = 1;
        }
        e();
    }

    public final sg.bigo.ads.core.player.a.d b() {
        sg.bigo.ads.core.player.a.d dVar = this.k;
        if (dVar != null) {
            return dVar;
        }
        sg.bigo.ads.core.player.a.d dVarD = d();
        this.k = dVarD;
        return dVarD;
    }

    public final void b(sg.bigo.ads.common.h.a aVar) {
        sg.bigo.ads.common.h.b.a("callback download fill time source=", aVar);
        sg.bigo.ads.common.h.b.a("callback download fill time", aVar);
        Iterator<o> it = this.e.iterator();
        boolean z = !q.a((CharSequence) aVar.p);
        while (it.hasNext()) {
            o next = it.next();
            if (a(next, aVar)) {
                if (z) {
                    next.d(aVar.p);
                }
                next.i(2);
                a aVar2 = this.f.get(next.aI());
                if (aVar2 != null) {
                    aVar2.a("", aVar);
                    if (aVar.b == null) {
                        this.f.remove(next.aI());
                    }
                }
                it.remove();
            }
        }
        e();
    }

    public final void c() {
        this.f82j = System.currentTimeMillis();
        sg.bigo.ads.common.h.b.a("start resource delete task", null);
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.3
            @Override // java.lang.Runnable
            public final void run() {
                b.b(b.this);
            }
        }, 30000L);
    }

    public final void c(sg.bigo.ads.common.h.a aVar) {
        sg.bigo.ads.common.h.b.a("callback download check Process source=", aVar);
        int iG = aVar.g();
        long j4 = aVar.i;
        if (j4 > 0 && aVar.g * 100 >= j4 * ((long) iG)) {
            sg.bigo.ads.common.h.b.a("video download process is enough. download percent: " + aVar.g + ", total size:" + aVar.i, aVar);
            return;
        }
        sg.bigo.ads.common.h.b.a("video download process is not enough. download size: " + aVar.g + ", total size:" + aVar.i + ", begin to download backup", aVar);
        boolean zA = q.a((CharSequence) aVar.p) ^ true;
        for (o oVar : this.d) {
            if (a(oVar, aVar)) {
                if (zA) {
                    oVar.d(aVar.p);
                }
                a aVar2 = this.f.get(oVar.aI());
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        }
    }
}
