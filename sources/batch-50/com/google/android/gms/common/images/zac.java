package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zac implements Runnable {
    public final /* synthetic */ ImageManager zaa;
    private final Uri zab;

    @Nullable
    private final Bitmap zac;
    private final CountDownLatch zad;

    public zac(ImageManager imageManager, @Nullable Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
        this.zaa = imageManager;
        this.zab = uri;
        this.zac = bitmap;
        this.zad = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("OnBitmapLoadedRunnable must be executed in the main thread");
        Bitmap bitmap = this.zac;
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.zah(this.zaa).remove(this.zab);
        if (imageReceiver != null) {
            ArrayList arrayListZaa = ImageManager.ImageReceiver.zaa(imageReceiver);
            int size = arrayListZaa.size();
            for (int i = 0; i < size; i++) {
                zag zagVar = (zag) arrayListZaa.get(i);
                Bitmap bitmap2 = this.zac;
                if (bitmap2 == null || bitmap == null) {
                    ImageManager.zaf(this.zaa).put(this.zab, Long.valueOf(SystemClock.elapsedRealtime()));
                    ImageManager imageManager = this.zaa;
                    zagVar.zab(ImageManager.zaa(imageManager), ImageManager.zac(imageManager), false);
                } else {
                    zagVar.zac(ImageManager.zaa(this.zaa), bitmap2, false);
                }
                if (!(zagVar instanceof zaf)) {
                    ImageManager.zag(this.zaa).remove(zagVar);
                }
            }
        }
        this.zad.countDown();
        synchronized (ImageManager.zad()) {
            ImageManager.zae().remove(this.zab);
        }
    }
}
