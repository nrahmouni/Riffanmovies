package ab;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.SoundPool;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import fi.y;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import jh.s;
import kotlin.TypeCastException;
import vh.r;
import wh.p;
import ya.e;

/* JADX INFO: compiled from: SVGACanvasDrawer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b extends ab.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0000b f0c;
    public final HashMap<String, Bitmap> d;
    public final a e;
    public Boolean[] f;
    public Boolean[] g;
    public final float[] h;
    public final e i;

    /* JADX INFO: compiled from: SVGACanvasDrawer.kt */
    public static final class a {
        public int a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap<SVGAVideoShapeEntity, Path> f1c = new HashMap<>();

        public final Path a(SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            p.h(sVGAVideoShapeEntity, "shape");
            if (!this.f1c.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                path.set(sVGAVideoShapeEntity.b());
                this.f1c.put(sVGAVideoShapeEntity, path);
            }
            Path path2 = this.f1c.get(sVGAVideoShapeEntity);
            if (path2 == null) {
                p.s();
            }
            return path2;
        }

        public final void b(Canvas canvas) {
            p.h(canvas, "canvas");
            if (this.a != canvas.getWidth() || this.b != canvas.getHeight()) {
                this.f1c.clear();
            }
            this.a = canvas.getWidth();
            this.b = canvas.getHeight();
        }
    }

    /* JADX INFO: renamed from: ab.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVGACanvasDrawer.kt */
    public static final class C0000b {
        public final Paint a = new Paint();
        public final Path b = new Path();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Path f2c = new Path();
        public final Matrix d = new Matrix();
        public final Matrix e = new Matrix();
        public final Paint f = new Paint();
        public Canvas g;
        public Bitmap h;

        public final Canvas a(int i, int i2) {
            if (this.g == null) {
                this.h = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            }
            return new Canvas(this.h);
        }

        public final Paint b() {
            this.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f;
        }

        public final Matrix c() {
            this.d.reset();
            return this.d;
        }

        public final Matrix d() {
            this.e.reset();
            return this.e;
        }

        public final Bitmap e() {
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        public final Paint f() {
            this.a.reset();
            return this.a;
        }

        public final Path g() {
            this.b.reset();
            return this.b;
        }

        public final Path h() {
            this.f2c.reset();
            return this.f2c;
        }
    }

    public final void i(Canvas canvas, Bitmap bitmap, ab.a.a aVar, Matrix matrix) {
        int i;
        TextPaint textPaint;
        if (this.i.k()) {
            this.d.clear();
            this.i.l(false);
        }
        String strB = aVar.b();
        if (strB != null) {
            Bitmap bitmapCreateBitmap = null;
            String str = (String) this.i.h().get(strB);
            if (str != null && (textPaint = (TextPaint) this.i.i().get(strB)) != null && (bitmapCreateBitmap = this.d.get(strB)) == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                p.c(textPaint, "drawingTextPaint");
                textPaint.setAntiAlias(true);
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setTextAlign(Paint.Align.CENTER);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                float f = 2;
                canvas2.drawText(str, rect.centerX(), (rect.centerY() - (fontMetrics.top / f)) - (fontMetrics.bottom / f), textPaint);
                HashMap<String, Bitmap> map = this.d;
                if (bitmapCreateBitmap == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
                map.put(strB, bitmapCreateBitmap);
            }
            BoringLayout boringLayout = (BoringLayout) this.i.a().get(strB);
            if (boringLayout != null && (bitmapCreateBitmap = this.d.get(strB)) == null) {
                p.c(boringLayout, "it");
                TextPaint paint = boringLayout.getPaint();
                p.c(paint, "it.paint");
                paint.setAntiAlias(true);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                canvas3.translate(0.0f, (bitmap.getHeight() - boringLayout.getHeight()) / 2);
                boringLayout.draw(canvas3);
                HashMap<String, Bitmap> map2 = this.d;
                if (bitmapCreateBitmap == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
                map2.put(strB, bitmapCreateBitmap);
            }
            StaticLayout staticLayout = (StaticLayout) this.i.g().get(strB);
            if (staticLayout != null && (bitmapCreateBitmap = this.d.get(strB)) == null) {
                p.c(staticLayout, "it");
                TextPaint paint2 = staticLayout.getPaint();
                p.c(paint2, "it.paint");
                paint2.setAntiAlias(true);
                try {
                    Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                    p.c(declaredField, "field");
                    declaredField.setAccessible(true);
                    i = declaredField.getInt(staticLayout);
                } catch (Exception unused) {
                    i = Integer.MAX_VALUE;
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(staticLayout.getText(), 0, staticLayout.getText().length(), staticLayout.getPaint(), bitmap.getWidth()).setAlignment(staticLayout.getAlignment()).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).build();
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas4 = new Canvas(bitmapCreateBitmap);
                int height = bitmap.getHeight();
                p.c(staticLayoutBuild, "layout");
                canvas4.translate(0.0f, (height - staticLayoutBuild.getHeight()) / 2);
                staticLayoutBuild.draw(canvas4);
                HashMap<String, Bitmap> map3 = this.d;
                if (bitmapCreateBitmap == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                }
                map3.put(strB, bitmapCreateBitmap);
            }
            if (bitmapCreateBitmap != null) {
                Paint paintF = this.f0c.f();
                paintF.setAntiAlias(c().j());
                paintF.setAlpha((int) (aVar.a().a() * ((double) 255)));
                if (aVar.a().c() == null) {
                    paintF.setFilterBitmap(c().j());
                    canvas.drawBitmap(bitmapCreateBitmap, matrix, paintF);
                    return;
                }
                bb.b bVarC = aVar.a().c();
                if (bVarC != null) {
                    canvas.save();
                    canvas.concat(matrix);
                    canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                    paintF.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
                    Path pathG = this.f0c.g();
                    bVarC.a(pathG);
                    canvas.drawPath(pathG, paintF);
                    canvas.restore();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        super(sVGAVideoEntity);
        p.h(sVGAVideoEntity, "videoItem");
        p.h(eVar, "dynamicItem");
        this.i = eVar;
        this.f0c = new C0000b();
        this.d = new HashMap<>();
        this.e = new a();
        this.h = new float[16];
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0 */
    public void a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        int i2;
        ab.a.a aVar;
        p.h(canvas, "canvas");
        p.h(scaleType, "scaleType");
        super.a(canvas, i, scaleType);
        m(i);
        this.e.b(canvas);
        List listD = d(i);
        if (listD.size() <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = null;
        this.f = null;
        this.g = null;
        boolean z = false;
        String strB = ((ab.a.a) listD.get(0)).b();
        int i3 = 2;
        boolean zA = strB != null ? y.A(strB, ".matte", false, 2, null) : false;
        int i4 = 0;
        int iSaveLayer = -1;
        for (Object obj2 : listD) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                s.q();
            }
            ab.a.a aVar2 = (ab.a.a) obj2;
            String strB2 = aVar2.b();
            if (strB2 == null) {
                if (j(i4, listD)) {
                    i2 = -1;
                    iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                } else {
                    i2 = -1;
                }
                h(aVar2, canvas, i);
                if (!k(i4, listD) && (aVar = (ab.a.a) linkedHashMap.get(aVar2.c())) != null) {
                    h(aVar, this.f0c.a(canvas.getWidth(), canvas.getHeight()), i);
                    canvas.drawBitmap(this.f0c.e(), 0.0f, 0.0f, this.f0c.b());
                    if (iSaveLayer != i2) {
                        canvas.restoreToCount(iSaveLayer);
                    } else {
                        canvas.restore();
                    }
                }
            } else if (!zA) {
                h(aVar2, canvas, i);
            } else if (y.A(strB2, ".matte", z, i3, obj)) {
                linkedHashMap.put(strB2, aVar2);
            } else {
                if (j(i4, listD)) {
                    i2 = -1;
                    iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                } else {
                    i2 = -1;
                }
                h(aVar2, canvas, i);
                if (!k(i4, listD)) {
                }
            }
            i4 = i5;
            obj = null;
            z = false;
            i3 = 2;
        }
    }

    public final void g(ab.a.a aVar, Canvas canvas) {
        float[] fArrC;
        String strD;
        String strB;
        int iA;
        Matrix matrixN = n(aVar.a().e());
        for (SVGAVideoShapeEntity sVGAVideoShapeEntity : aVar.a().d()) {
            sVGAVideoShapeEntity.a();
            if (sVGAVideoShapeEntity.b() != null) {
                Paint paintF = this.f0c.f();
                paintF.reset();
                paintF.setAntiAlias(c().j());
                double d = 255;
                paintF.setAlpha((int) (aVar.a().a() * d));
                Path pathG = this.f0c.g();
                pathG.reset();
                pathG.addPath(this.e.a(sVGAVideoShapeEntity));
                Matrix matrixD = this.f0c.d();
                matrixD.reset();
                Matrix matrixD2 = sVGAVideoShapeEntity.d();
                if (matrixD2 != null) {
                    matrixD.postConcat(matrixD2);
                }
                matrixD.postConcat(matrixN);
                pathG.transform(matrixD);
                SVGAVideoShapeEntity.a aVarC = sVGAVideoShapeEntity.c();
                if (aVarC != null && (iA = aVarC.a()) != 0) {
                    paintF.setStyle(Paint.Style.FILL);
                    paintF.setColor(iA);
                    paintF.setAlpha(Math.min(255, Math.max(0, (int) (aVar.a().a() * d))));
                    if (aVar.a().c() != null) {
                        canvas.save();
                    }
                    bb.b bVarC = aVar.a().c();
                    if (bVarC != null) {
                        Path pathH = this.f0c.h();
                        bVarC.a(pathH);
                        pathH.transform(matrixN);
                        canvas.clipPath(pathH);
                    }
                    canvas.drawPath(pathG, paintF);
                    if (aVar.a().c() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.a aVarC2 = sVGAVideoShapeEntity.c();
                if (aVarC2 != null) {
                    float f = 0;
                    if (aVarC2.g() > f) {
                        paintF.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.a aVarC3 = sVGAVideoShapeEntity.c();
                        if (aVarC3 != null) {
                            paintF.setColor(aVarC3.f());
                            paintF.setAlpha(Math.min(255, Math.max(0, (int) (aVar.a().a() * d))));
                        }
                        float fL = l(matrixN);
                        SVGAVideoShapeEntity.a aVarC4 = sVGAVideoShapeEntity.c();
                        if (aVarC4 != null) {
                            paintF.setStrokeWidth(aVarC4.g() * fL);
                        }
                        SVGAVideoShapeEntity.a aVarC5 = sVGAVideoShapeEntity.c();
                        if (aVarC5 != null && (strB = aVarC5.b()) != null) {
                            if (y.B(strB, "butt", true)) {
                                paintF.setStrokeCap(Paint.Cap.BUTT);
                            } else if (y.B(strB, "round", true)) {
                                paintF.setStrokeCap(Paint.Cap.ROUND);
                            } else if (y.B(strB, "square", true)) {
                                paintF.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.a aVarC6 = sVGAVideoShapeEntity.c();
                        if (aVarC6 != null && (strD = aVarC6.d()) != null) {
                            if (y.B(strD, "miter", true)) {
                                paintF.setStrokeJoin(Paint.Join.MITER);
                            } else if (y.B(strD, "round", true)) {
                                paintF.setStrokeJoin(Paint.Join.ROUND);
                            } else if (y.B(strD, "bevel", true)) {
                                paintF.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        SVGAVideoShapeEntity.a aVarC7 = sVGAVideoShapeEntity.c();
                        if (aVarC7 != null) {
                            paintF.setStrokeMiter(aVarC7.e() * fL);
                        }
                        SVGAVideoShapeEntity.a aVarC8 = sVGAVideoShapeEntity.c();
                        if (aVarC8 != null && (fArrC = aVarC8.c()) != null && fArrC.length == 3 && (fArrC[0] > f || fArrC[1] > f)) {
                            float[] fArr = new float[2];
                            float f2 = fArrC[0];
                            if (f2 < 1.0f) {
                                f2 = 1.0f;
                            }
                            fArr[0] = f2 * fL;
                            float f3 = fArrC[1];
                            if (f3 < 0.1f) {
                                f3 = 0.1f;
                            }
                            fArr[1] = f3 * fL;
                            paintF.setPathEffect(new DashPathEffect(fArr, fArrC[2] * fL));
                        }
                        if (aVar.a().c() != null) {
                            canvas.save();
                        }
                        bb.b bVarC2 = aVar.a().c();
                        if (bVarC2 != null) {
                            Path pathH2 = this.f0c.h();
                            bVarC2.a(pathH2);
                            pathH2.transform(matrixN);
                            canvas.clipPath(pathH2);
                        }
                        canvas.drawPath(pathG, paintF);
                        if (aVar.a().c() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    public final boolean j(int i, List<ab.a.a> list) {
        Boolean bool;
        String strC;
        ab.a.a aVar;
        if (this.f == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    s.q();
                }
                ab.a.a aVar2 = (ab.a.a) obj;
                String strB = aVar2.b();
                if ((strB == null || !y.A(strB, ".matte", false, 2, null)) && (strC = aVar2.c()) != null && strC.length() > 0 && (aVar = list.get(i3 - 1)) != null) {
                    if (aVar.c() == null || aVar.c().length() == 0) {
                        boolArr[i3] = Boolean.TRUE;
                    } else if (!p.b(aVar.c(), aVar2.c())) {
                        boolArr[i3] = Boolean.TRUE;
                    }
                }
                i3 = i4;
            }
            this.f = boolArr;
        }
        Boolean[] boolArr2 = this.f;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean k(int i, List<ab.a.a> list) {
        Boolean bool;
        String strC;
        if (this.g == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    s.q();
                }
                ab.a.a aVar = (ab.a.a) obj;
                String strB = aVar.b();
                if ((strB == null || !y.A(strB, ".matte", false, 2, null)) && (strC = aVar.c()) != null && strC.length() > 0) {
                    if (i3 == list.size() - 1) {
                        boolArr[i3] = Boolean.TRUE;
                    } else {
                        ab.a.a aVar2 = list.get(i4);
                        if (aVar2 != null) {
                            if (aVar2.c() == null || aVar2.c().length() == 0) {
                                boolArr[i3] = Boolean.TRUE;
                            } else if (!p.b(aVar2.c(), aVar.c())) {
                                boolArr[i3] = Boolean.TRUE;
                            }
                        }
                    }
                }
                i3 = i4;
            }
            this.g = boolArr;
        }
        Boolean[] boolArr2 = this.g;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final float l(Matrix matrix) {
        matrix.getValues(this.h);
        float[] fArr = this.h;
        float f = fArr[0];
        if (f == 0.0f) {
            return 0.0f;
        }
        double d = f;
        double d2 = fArr[3];
        double d3 = fArr[1];
        double d4 = fArr[4];
        if (d * d4 == d2 * d3) {
            return 0.0f;
        }
        double dSqrt = Math.sqrt((d * d) + (d2 * d2));
        double d5 = d / dSqrt;
        double d6 = d2 / dSqrt;
        double d7 = (d5 * d3) + (d6 * d4);
        double d8 = d3 - (d5 * d7);
        double d9 = d4 - (d7 * d6);
        double dSqrt2 = Math.sqrt((d8 * d8) + (d9 * d9));
        if (d5 * (d9 / dSqrt2) < d6 * (d8 / dSqrt2)) {
            dSqrt = -dSqrt;
        }
        return Math.abs(b().a() ? (float) dSqrt : (float) dSqrt2);
    }

    public final Matrix n(Matrix matrix) {
        Matrix matrixC = this.f0c.c();
        matrixC.postScale(b().b(), b().c());
        matrixC.postTranslate(b().d(), b().e());
        matrixC.preConcat(matrix);
        return matrixC;
    }

    public final void e(ab.a.a aVar, Canvas canvas, int i) {
        String strB = aVar.b();
        if (strB != null) {
            vh.p pVar = (vh.p) this.i.b().get(strB);
            if (pVar != null) {
                Matrix matrixN = n(aVar.a().e());
                canvas.save();
                canvas.concat(matrixN);
                pVar.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            r rVar = (r) this.i.c().get(strB);
            if (rVar != null) {
                Matrix matrixN2 = n(aVar.a().e());
                canvas.save();
                canvas.concat(matrixN2);
                rVar.invoke(canvas, Integer.valueOf(i), Integer.valueOf((int) aVar.a().b().b()), Integer.valueOf((int) aVar.a().b().a()));
                canvas.restore();
            }
        }
    }

    public final void f(ab.a.a aVar, Canvas canvas) {
        String strB = aVar.b();
        if (strB == null || p.b((Boolean) this.i.d().get(strB), Boolean.TRUE)) {
            return;
        }
        String strK = y.K(strB, ".matte", "", false, 4, null);
        Bitmap bitmap = (Bitmap) this.i.f().get(strK);
        if (bitmap == null) {
            bitmap = (Bitmap) c().n().get(strK);
        }
        Bitmap bitmap2 = bitmap;
        if (bitmap2 != null) {
            Matrix matrixN = n(aVar.a().e());
            Paint paintF = this.f0c.f();
            paintF.setAntiAlias(c().j());
            paintF.setFilterBitmap(c().j());
            paintF.setAlpha((int) (aVar.a().a() * ((double) 255)));
            if (aVar.a().c() != null) {
                bb.b bVarC = aVar.a().c();
                if (bVarC != null) {
                    canvas.save();
                    Path pathG = this.f0c.g();
                    bVarC.a(pathG);
                    pathG.transform(matrixN);
                    canvas.clipPath(pathG);
                    matrixN.preScale((float) (aVar.a().b().b() / ((double) bitmap2.getWidth())), (float) (aVar.a().b().b() / ((double) bitmap2.getWidth())));
                    if (!bitmap2.isRecycled()) {
                        canvas.drawBitmap(bitmap2, matrixN, paintF);
                    }
                    canvas.restore();
                } else {
                    return;
                }
            } else {
                matrixN.preScale((float) (aVar.a().b().b() / ((double) bitmap2.getWidth())), (float) (aVar.a().b().b() / ((double) bitmap2.getWidth())));
                if (!bitmap2.isRecycled()) {
                    canvas.drawBitmap(bitmap2, matrixN, paintF);
                }
            }
            ya.a aVar2 = (ya.a) this.i.e().get(strB);
            if (aVar2 != null) {
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                matrixN.getValues(fArr);
                aVar2.a(strB, (int) fArr[2], (int) fArr[5], (int) ((bitmap2.getWidth() * fArr[0]) + fArr[2]), (int) ((bitmap2.getHeight() * fArr[4]) + fArr[5]));
            }
            i(canvas, bitmap2, aVar, matrixN);
        }
    }

    public final void h(ab.a.a aVar, Canvas canvas, int i) {
        f(aVar, canvas);
        g(aVar, canvas);
        e(aVar, canvas, i);
    }

    public final void m(int i) {
        SoundPool soundPoolO;
        Integer numC;
        for (bb.a aVar : c().k()) {
            if (aVar.d() == i && (soundPoolO = c().o()) != null && (numC = aVar.c()) != null) {
                aVar.e(Integer.valueOf(soundPoolO.play(numC.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
            }
            if (aVar.a() <= i) {
                Integer numB = aVar.b();
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    SoundPool soundPoolO2 = c().o();
                    if (soundPoolO2 != null) {
                        soundPoolO2.stop(iIntValue);
                    }
                }
                aVar.e(null);
            }
        }
    }
}
