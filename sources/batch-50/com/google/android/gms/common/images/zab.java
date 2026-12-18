package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zab implements Runnable {
    public final /* synthetic */ ImageManager zaa;
    private final zag zab;

    public zab(ImageManager imageManager, zag zagVar) {
        this.zaa = imageManager;
        this.zab = zagVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.zag(this.zaa).get(this.zab);
        if (imageReceiver != null) {
            ImageManager.zag(this.zaa).remove(this.zab);
            imageReceiver.zac(this.zab);
        }
        zag zagVar = this.zab;
        zad zadVar = zagVar.zaa;
        Uri uri = zadVar.zaa;
        if (uri == null) {
            ImageManager imageManager = this.zaa;
            zagVar.zab(ImageManager.zaa(imageManager), ImageManager.zac(imageManager), true);
            return;
        }
        Long l = (Long) ImageManager.zaf(this.zaa).get(uri);
        if (l != null) {
            if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                zag zagVar2 = this.zab;
                ImageManager imageManager2 = this.zaa;
                zagVar2.zab(ImageManager.zaa(imageManager2), ImageManager.zac(imageManager2), true);
                return;
            }
            ImageManager.zaf(this.zaa).remove(zadVar.zaa);
        }
        this.zab.zaa(null, false, true, false);
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) ImageManager.zah(this.zaa).get(zadVar.zaa);
        if (imageReceiver2 == null) {
            imageReceiver2 = new ImageManager.ImageReceiver(this.zaa, zadVar.zaa);
            ImageManager.zah(this.zaa).put(zadVar.zaa, imageReceiver2);
        }
        imageReceiver2.zab(this.zab);
        zag zagVar3 = this.zab;
        if (!(zagVar3 instanceof zaf)) {
            ImageManager.zag(this.zaa).put(zagVar3, imageReceiver2);
        }
        synchronized (ImageManager.zad()) {
            if (!ImageManager.zae().contains(zadVar.zaa)) {
                ImageManager.zae().add(zadVar.zaa);
                imageReceiver2.zad();
            }
        }
    }
}
