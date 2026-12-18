package fj;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import ej.m;

/* JADX INFO: compiled from: BaseCacheStuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b {
    public abstract void a();

    public abstract void c(ej.c cVar, Canvas canvas, float f2, float f3, boolean z, a.C0006a c0006a);

    public abstract void d(ej.c cVar, TextPaint textPaint, boolean z);

    public void e(ej.c cVar, boolean z) {
    }

    public void f(ej.c cVar) {
    }

    public boolean b(ej.c cVar, Canvas canvas, float f2, float f3, Paint paint, TextPaint textPaint) {
        g gVar;
        m mVarE = cVar.e();
        if (mVarE != null && (gVar = (g) mVarE.get()) != null) {
            return gVar.b(canvas, f2, f3, paint);
        }
        return false;
    }
}
