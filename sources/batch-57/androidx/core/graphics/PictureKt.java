package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;

/* JADX INFO: compiled from: Picture.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PictureKt {
    public static final Picture record(Picture picture, int i, int i2, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(picture, "<this>");
        wh.p.g(lVar, "block");
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        wh.p.f(canvasBeginRecording, "beginRecording(width, height)");
        try {
            lVar.invoke(canvasBeginRecording);
            return picture;
        } finally {
            wh.n.b(1);
            picture.endRecording();
            wh.n.a(1);
        }
    }
}
