package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import fi.y;
import ih.s;
import java.util.concurrent.Executor;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ImageLoader {
    private static final String FILE_SCHEME = "file://";
    private Executor ioExecutor;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = ImageLoader.class.getSimpleName();
    private static final ImageLoader instance = new ImageLoader();

    private ImageLoader() {
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ImageLoader getInstance() {
            return ImageLoader.instance;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: displayImage$lambda-0, reason: not valid java name */
    public static final void m18displayImage$lambda0(String str, l lVar) {
        p.g(lVar, "$onImageLoaded");
        if (y.O(str, FILE_SCHEME, false, 2, null)) {
            String strSubstring = str.substring(7);
            p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strSubstring);
            if (bitmapDecodeFile != null) {
                lVar.invoke(bitmapDecodeFile);
                return;
            }
            Logger.Companion companion = Logger.Companion;
            String str2 = TAG;
            p.f(str2, "TAG");
            companion.w(str2, "decode bitmap failed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getImageSize$lambda-1, reason: not valid java name */
    public static final void m19getImageSize$lambda1(String str, vh.p pVar) {
        p.g(pVar, "$onImageSizeLoaded");
        if (y.O(str, FILE_SCHEME, false, 2, null)) {
            String strSubstring = str.substring(7);
            p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(strSubstring, options);
            pVar.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        }
    }

    public final void displayImage(String str, l<? super Bitmap, s> lVar) {
        p.g(lVar, "onImageLoaded");
        if (this.ioExecutor == null) {
            Logger.Companion companion = Logger.Companion;
            String str2 = TAG;
            p.f(str2, "TAG");
            companion.w(str2, "ImageLoader not initialized.");
            return;
        }
        if (str == null || str.length() == 0) {
            Logger.Companion companion2 = Logger.Companion;
            String str3 = TAG;
            p.f(str3, "TAG");
            companion2.w(str3, "the uri is required.");
            return;
        }
        Executor executor = this.ioExecutor;
        if (executor != null) {
            executor.execute(new b(str, lVar));
        }
    }

    public final void getImageSize(String str, vh.p<? super Integer, ? super Integer, s> pVar) {
        p.g(pVar, "onImageSizeLoaded");
        if (this.ioExecutor == null) {
            Logger.Companion companion = Logger.Companion;
            String str2 = TAG;
            p.f(str2, "TAG");
            companion.w(str2, "ImageLoader not initialized.");
            return;
        }
        if (str == null || str.length() == 0) {
            Logger.Companion companion2 = Logger.Companion;
            String str3 = TAG;
            p.f(str3, "TAG");
            companion2.w(str3, "the uri is required.");
            return;
        }
        Executor executor = this.ioExecutor;
        if (executor != null) {
            executor.execute(new c(str, pVar));
        }
    }

    public final void init(Executor executor) {
        p.g(executor, "ioExecutor");
        this.ioExecutor = executor;
    }
}
