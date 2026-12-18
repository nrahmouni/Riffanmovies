package wm;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import top.zibin.luban.io.BufferedInputStreamWrap;

/* JADX INFO: compiled from: ArrayPoolProvide.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    public static b d;
    public final HashSet<String> a = new HashSet<>();
    public final ConcurrentHashMap<String, BufferedInputStreamWrap> b = new ConcurrentHashMap<>();
    public final g c = new g(4194304);

    public final BufferedInputStreamWrap h(ContentResolver contentResolver, Uri uri) {
        Exception e;
        BufferedInputStreamWrap bufferedInputStreamWrap = null;
        try {
            BufferedInputStreamWrap bufferedInputStreamWrap2 = new BufferedInputStreamWrap(contentResolver.openInputStream(uri));
            try {
                int iAvailable = bufferedInputStreamWrap2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                bufferedInputStreamWrap2.mark(iAvailable);
                this.b.put(uri.toString(), bufferedInputStreamWrap2);
                this.a.add(uri.toString());
                return bufferedInputStreamWrap2;
            } catch (Exception e2) {
                e = e2;
                bufferedInputStreamWrap = bufferedInputStreamWrap2;
                e.printStackTrace();
                return bufferedInputStreamWrap;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final BufferedInputStreamWrap i(String str) {
        Exception e;
        BufferedInputStreamWrap bufferedInputStreamWrap = null;
        try {
            BufferedInputStreamWrap bufferedInputStreamWrap2 = new BufferedInputStreamWrap(new FileInputStream(str));
            try {
                int iAvailable = bufferedInputStreamWrap2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                bufferedInputStreamWrap2.mark(iAvailable);
                this.b.put(str, bufferedInputStreamWrap2);
                this.a.add(str);
                return bufferedInputStreamWrap2;
            } catch (Exception e2) {
                e = e2;
                bufferedInputStreamWrap = bufferedInputStreamWrap2;
                e.printStackTrace();
                return bufferedInputStreamWrap;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static void b(Closeable closeable) {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static b d() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    public void a() {
        for (String str : this.a) {
            b(this.b.get(str));
            this.b.remove(str);
        }
        this.a.clear();
        this.c.a();
    }

    public byte[] c(int i) {
        return (byte[]) this.c.e(i, byte[].class);
    }

    public InputStream e(ContentResolver contentResolver, Uri uri) {
        try {
            BufferedInputStreamWrap bufferedInputStreamWrapH = this.b.get(uri.toString());
            if (bufferedInputStreamWrapH != null) {
                bufferedInputStreamWrapH.reset();
            } else {
                bufferedInputStreamWrapH = h(contentResolver, uri);
            }
            return bufferedInputStreamWrapH;
        } catch (Exception unused) {
            try {
                return contentResolver.openInputStream(uri);
            } catch (Exception e) {
                e.printStackTrace();
                return h(contentResolver, uri);
            }
        }
    }

    public InputStream f(String str) {
        try {
            BufferedInputStreamWrap bufferedInputStreamWrapI = this.b.get(str);
            if (bufferedInputStreamWrapI != null) {
                bufferedInputStreamWrapI.reset();
            } else {
                bufferedInputStreamWrapI = i(str);
            }
            return bufferedInputStreamWrapI;
        } catch (Exception unused) {
            return i(str);
        }
    }

    public void g(byte[] bArr) {
        this.c.n(bArr);
    }
}
