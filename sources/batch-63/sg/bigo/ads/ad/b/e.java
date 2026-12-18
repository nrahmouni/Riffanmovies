package sg.bigo.ads.ad.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.net.URI;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class e<T extends Ad, U extends sg.bigo.ads.api.core.c> extends sg.bigo.ads.ad.d<T, U> {
    public boolean L;
    public Integer M;
    private boolean w;
    private Integer x;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.b.e$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ sg.bigo.ads.core.a.a a;

        public AnonymousClass1(sg.bigo.ads.core.a.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String strB = o.b(((sg.bigo.ads.ad.c) e.this).b.e, this.a.aM());
                if (TextUtils.isEmpty(strB)) {
                    return;
                }
                File file = new File(URI.create(strB));
                if (!file.exists() || file.length() <= 0) {
                    return;
                }
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                e.this.x = sg.bigo.ads.common.w.b.a(bitmapDecodeFile);
            } catch (Throwable unused) {
            }
        }
    }

    public e(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.w = false;
        this.L = false;
    }

    @Nullable
    public final Integer F() {
        if (G()) {
            return null;
        }
        return this.x;
    }

    public final boolean G() {
        return !this.w;
    }

    public final void a(final Bitmap bitmap, final int i) {
        if (G() || this.L || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.L = true;
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.e.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (i == 1) {
                        e.this.M = sg.bigo.ads.common.w.b.a(bitmap);
                    } else {
                        e.this.x = sg.bigo.ads.common.w.b.a(bitmap);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void b(boolean z) {
        this.w = z;
    }
}
