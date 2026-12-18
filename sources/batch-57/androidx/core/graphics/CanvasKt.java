package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CanvasKt {
    public static final void withClip(Canvas canvas, Rect rect, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(rect, "clipRect");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        wh.p.g(canvas, "<this>");
        wh.p.g(matrix, "matrix");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(matrix, "matrix");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withRotation(Canvas canvas, float f, float f2, float f3, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f, float f2, float f3, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withSave(Canvas canvas, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withScale(Canvas canvas, float f, float f2, float f3, float f4, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f, float f2, float f3, float f4, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withSkew(Canvas canvas, float f, float f2, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f, float f2, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withTranslation(Canvas canvas, float f, float f2, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f, float f2, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withClip(Canvas canvas, RectF rectF, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(rectF, "clipRect");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withClip(Canvas canvas, int i, int i2, int i3, int i4, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withClip(Canvas canvas, float f, float f2, float f3, float f4, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }

    public static final void withClip(Canvas canvas, Path path, vh.l<? super Canvas, ih.s> lVar) {
        wh.p.g(canvas, "<this>");
        wh.p.g(path, "clipPath");
        wh.p.g(lVar, "block");
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            lVar.invoke(canvas);
        } finally {
            wh.n.b(1);
            canvas.restoreToCount(iSave);
            wh.n.a(1);
        }
    }
}
