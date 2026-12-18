package com.bytedance.adsdk.MY.EO.EO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bytedance.adsdk.MY.AXM;
import com.bytedance.adsdk.MY.EO.IlO.EV;
import com.bytedance.adsdk.MY.EO.MY.zPa;
import com.bytedance.adsdk.MY.IlO.MY.ea;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DmF extends com.bytedance.adsdk.MY.EO.EO.IlO {
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> AXM;
    private final StringBuilder Bc;
    private final Matrix DmF;
    private final Paint EV;
    private final Paint NV;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Typeface, Typeface> OOq;
    private final List<IlO> bWL;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> cL;
    private final com.bytedance.adsdk.MY.Bc cl;
    private final ea ea;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> es;
    private final LongSparseArray<String> hp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> kBB;
    private final RectF lEW;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> oeT;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> pP;
    private final Map<com.bytedance.adsdk.MY.EO.tV, List<com.bytedance.adsdk.MY.IlO.IlO.tV>> rp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> tl;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> vAh;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> xF;
    private final com.bytedance.adsdk.MY.DmF zPa;

    public static class IlO {
        private String IlO;
        private float MY;

        private IlO() {
            this.IlO = "";
            this.MY = 0.0f;
        }

        public void IlO(String str, float f) {
            this.IlO = str;
            this.MY = f;
        }
    }

    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        super.IlO(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.cl.tV().width(), this.cl.tV().height());
    }

    public void MY(Canvas canvas, Matrix matrix, int i) {
        super.MY(canvas, matrix, i);
        com.bytedance.adsdk.MY.EO.MY my = (com.bytedance.adsdk.MY.EO.MY) this.ea.Bc();
        com.bytedance.adsdk.MY.EO.EO eo = (com.bytedance.adsdk.MY.EO.EO) this.cl.ea().get(my.MY);
        if (eo == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        IlO(my, matrix);
        if (this.zPa.pP()) {
            IlO(my, matrix, eo, canvas);
        } else {
            IlO(my, eo, canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.EO.EO.DmF$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.MY.EO.MY.IlO.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.MY.EO.MY.IlO.IlO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.MY.EO.MY.IlO.MY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[com.bytedance.adsdk.MY.EO.MY.IlO.EO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public DmF(com.bytedance.adsdk.MY.DmF dmF, Cc cc) {
        com.bytedance.adsdk.MY.EO.IlO.MY my;
        com.bytedance.adsdk.MY.EO.IlO.MY my2;
        com.bytedance.adsdk.MY.EO.IlO.IlO ilO;
        com.bytedance.adsdk.MY.EO.IlO.IlO ilO2;
        super(dmF, cc);
        this.Bc = new StringBuilder(2);
        this.lEW = new RectF();
        this.DmF = new Matrix();
        int i = 1;
        this.NV = new Paint(i) { // from class: com.bytedance.adsdk.MY.EO.EO.DmF.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.EV = new Paint(i) { // from class: com.bytedance.adsdk.MY.EO.EO.DmF.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.rp = new HashMap();
        this.hp = new LongSparseArray<>();
        this.bWL = new ArrayList();
        this.zPa = dmF;
        this.cl = cc.IlO();
        ea eaVarTV = cc.es().tV();
        this.ea = eaVarTV;
        eaVarTV.IlO(this);
        IlO(eaVarTV);
        EV evXF = cc.xF();
        if (evXF != null && (ilO2 = evXF.IlO) != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> IlO2 = ilO2.IlO();
            this.cL = IlO2;
            IlO2.IlO(this);
            IlO(this.cL);
        }
        if (evXF != null && (ilO = evXF.MY) != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> IlO3 = ilO.IlO();
            this.xF = IlO3;
            IlO3.IlO(this);
            IlO(this.xF);
        }
        if (evXF != null && (my2 = evXF.EO) != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO4 = my2.IlO();
            this.oeT = IlO4;
            IlO4.IlO(this);
            IlO(this.oeT);
        }
        if (evXF != null && (my = evXF.tV) != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO5 = my.IlO();
            this.kBB = IlO5;
            IlO5.IlO(this);
            IlO(this.kBB);
        }
    }

    private boolean EO(int i) {
        if (Character.getType(i) != 16 && Character.getType(i) != 27 && Character.getType(i) != 6 && Character.getType(i) != 28 && Character.getType(i) != 8 && Character.getType(i) != 19) {
            return false;
        }
        return true;
    }

    private void IlO(com.bytedance.adsdk.MY.EO.MY my, Matrix matrix) {
        com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO = this.es;
        if (ilO != null) {
            this.NV.setColor(((Integer) ilO.Bc()).intValue());
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO2 = this.cL;
            if (ilO2 != null) {
                this.NV.setColor(((Integer) ilO2.Bc()).intValue());
            } else {
                this.NV.setColor(my.lEW);
            }
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO3 = this.AXM;
        if (ilO3 != null) {
            this.EV.setColor(((Integer) ilO3.Bc()).intValue());
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Integer, Integer> ilO4 = this.xF;
            if (ilO4 != null) {
                this.EV.setColor(((Integer) ilO4.Bc()).intValue());
            } else {
                this.EV.setColor(my.DmF);
            }
        }
        int iIntValue = ((((com.bytedance.adsdk.MY.EO.EO.IlO) this).tV.IlO() == null ? 100 : ((Integer) ((com.bytedance.adsdk.MY.EO.EO.IlO) this).tV.IlO().Bc()).intValue()) * DefaultImageHeaderParser.SEGMENT_START_ID) / 100;
        this.NV.setAlpha(iIntValue);
        this.EV.setAlpha(iIntValue);
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO5 = this.vAh;
        if (ilO5 != null) {
            this.EV.setStrokeWidth(((Float) ilO5.Bc()).floatValue());
            return;
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO6 = this.oeT;
        if (ilO6 != null) {
            this.EV.setStrokeWidth(((Float) ilO6.Bc()).floatValue());
        } else {
            this.EV.setStrokeWidth(my.NV * com.bytedance.adsdk.MY.vCE.vCE.IlO());
        }
    }

    private IlO MY(int i) {
        for (int size = this.bWL.size(); size < i; size++) {
            this.bWL.add(new IlO());
        }
        return this.bWL.get(i - 1);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053 */
    /* JADX WARN: Code duplicated, block: B:17:0x005e */
    /* JADX WARN: Code duplicated, block: B:18:0x0060 */
    /* JADX WARN: Code duplicated, block: B:22:0x007a */
    private void IlO(com.bytedance.adsdk.MY.EO.MY my, Matrix matrix, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float f;
        int i;
        int i2;
        PointF pointF;
        float f2;
        List<IlO> listIlO;
        int i3;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO = this.tl;
        if (ilO != null) {
            fFloatValue = ((Float) ilO.Bc()).floatValue();
        } else {
            fFloatValue = my.EO;
        }
        float f3 = fFloatValue / 100.0f;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix);
        List<String> listIlO2 = IlO(my.IlO);
        int size = listIlO2.size();
        float f4 = my.Cc / 10.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = this.pP;
        if (ilO2 != null) {
            fFloatValue2 = ((Float) ilO2.Bc()).floatValue();
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO3 = this.kBB;
            if (ilO3 != null) {
                fFloatValue2 = ((Float) ilO3.Bc()).floatValue();
            }
            f = f4;
            i = -1;
            i2 = 0;
            while (i2 < size) {
                String str = listIlO2.get(i2);
                pointF = my.hp;
                if (pointF == null) {
                    f2 = 0.0f;
                } else {
                    f2 = pointF.x;
                }
                int i5 = i2;
                listIlO = IlO(str, f2, eo, f3, f, true);
                i3 = 0;
                while (i3 < listIlO.size()) {
                    IlO ilO4 = listIlO.get(i3);
                    int i6 = i + 1;
                    canvas.save();
                    IlO(canvas, my, i6, ilO4.MY);
                    IlO(ilO4.IlO, my, eo, canvas, fIlO, f3, f);
                    canvas.restore();
                    i3++;
                    listIlO = listIlO;
                    i = i6;
                }
                i2 = i5 + 1;
            }
        }
        f4 += fFloatValue2;
        f = f4;
        i = -1;
        i2 = 0;
        while (i2 < size) {
            String str2 = listIlO2.get(i2);
            pointF = my.hp;
            if (pointF == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF.x;
            }
            int i7 = i2;
            listIlO = IlO(str2, f2, eo, f3, f, true);
            i3 = 0;
            while (i3 < listIlO.size()) {
                IlO ilO5 = listIlO.get(i3);
                int i8 = i + 1;
                canvas.save();
                IlO(canvas, my, i8, ilO5.MY);
                IlO(ilO5.IlO, my, eo, canvas, fIlO, f3, f);
                canvas.restore();
                i3++;
                listIlO = listIlO;
                i = i8;
            }
            i2 = i7 + 1;
        }
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.MY.EO.tV tVVar = (com.bytedance.adsdk.MY.EO.tV) this.cl.bWL().get(com.bytedance.adsdk.MY.EO.tV.IlO(str.charAt(i), eo.IlO(), eo.EO()));
            if (tVVar != null) {
                IlO(tVVar, f2, my, canvas);
                canvas.translate((((float) tVVar.MY()) * f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094 */
    /* JADX WARN: Code duplicated, block: B:23:0x009f */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb */
    private void IlO(com.bytedance.adsdk.MY.EO.MY my, com.bytedance.adsdk.MY.EO.EO eo, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float fIlO;
        List<String> listIlO;
        int size;
        int i;
        int i2;
        PointF pointF;
        float f;
        List<IlO> listIlO2;
        int i3;
        Typeface typefaceIlO = IlO(eo);
        if (typefaceIlO == null) {
            return;
        }
        String strMY = my.IlO;
        AXM axmKBB = this.zPa.kBB();
        if (axmKBB != null) {
            strMY = axmKBB.MY(DmF(), strMY);
        }
        this.NV.setTypeface(typefaceIlO);
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO = this.tl;
        if (ilO != null) {
            fFloatValue = ((Float) ilO.Bc()).floatValue();
        } else {
            fFloatValue = my.EO;
        }
        this.NV.setTextSize(com.bytedance.adsdk.MY.vCE.vCE.IlO() * fFloatValue);
        this.EV.setTypeface(this.NV.getTypeface());
        this.EV.setTextSize(this.NV.getTextSize());
        float f2 = my.Cc / 10.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = this.pP;
        if (ilO2 != null) {
            fFloatValue2 = ((Float) ilO2.Bc()).floatValue();
        } else {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO3 = this.kBB;
            if (ilO3 != null) {
                fFloatValue2 = ((Float) ilO3.Bc()).floatValue();
            }
            fIlO = ((f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO()) * fFloatValue) / 100.0f;
            listIlO = IlO(strMY);
            size = listIlO.size();
            i = -1;
            i2 = 0;
            while (i2 < size) {
                String str = listIlO.get(i2);
                pointF = my.hp;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                int i5 = i2;
                listIlO2 = IlO(str, f, eo, 0.0f, fIlO, false);
                for (i3 = 0; i3 < listIlO2.size(); i3++) {
                    IlO ilO4 = listIlO2.get(i3);
                    i++;
                    canvas.save();
                    IlO(canvas, my, i, ilO4.MY);
                    IlO(ilO4.IlO, my, canvas, fIlO);
                    canvas.restore();
                }
                i2 = i5 + 1;
            }
        }
        f2 += fFloatValue2;
        fIlO = ((f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO()) * fFloatValue) / 100.0f;
        listIlO = IlO(strMY);
        size = listIlO.size();
        i = -1;
        i2 = 0;
        while (i2 < size) {
            String str2 = listIlO.get(i2);
            pointF = my.hp;
            if (pointF == null) {
                f = 0.0f;
            } else {
                f = pointF.x;
            }
            int i6 = i2;
            listIlO2 = IlO(str2, f, eo, 0.0f, fIlO, false);
            while (i3 < listIlO2.size()) {
                IlO ilO5 = listIlO2.get(i3);
                i++;
                canvas.save();
                IlO(canvas, my, i, ilO5.MY);
                IlO(ilO5.IlO, my, canvas, fIlO);
                canvas.restore();
            }
            i2 = i6 + 1;
        }
    }

    private void IlO(Canvas canvas, com.bytedance.adsdk.MY.EO.MY my, int i, float f) {
        PointF pointF = my.rp;
        PointF pointF2 = my.hp;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
        float f2 = (i * my.vCE * fIlO) + (pointF == null ? 0.0f : (my.vCE * 0.6f * fIlO) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.IlO[my.tV.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface IlO(com.bytedance.adsdk.MY.EO.EO eo) {
        Typeface typeface;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Typeface, Typeface> ilO = this.OOq;
        if (ilO != null && (typeface = (Typeface) ilO.Bc()) != null) {
            return typeface;
        }
        Typeface typefaceIlO = this.zPa.IlO(eo);
        return typefaceIlO != null ? typefaceIlO : eo.tV();
    }

    private List<String> IlO(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strIlO = IlO(str, length);
            length += strIlO.length();
            IlO(strIlO, my, canvas);
            canvas.translate(this.NV.measureText(strIlO) + f, 0.0f);
        }
    }

    private List<IlO> IlO(String str, float f, com.bytedance.adsdk.MY.EO.EO eo, float f2, float f3, boolean z) {
        float fMeasureText;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (z) {
                com.bytedance.adsdk.MY.EO.tV tVVar = (com.bytedance.adsdk.MY.EO.tV) this.cl.bWL().get(com.bytedance.adsdk.MY.EO.tV.IlO(cCharAt, eo.IlO(), eo.EO()));
                if (tVVar != null) {
                    fMeasureText = ((float) tVVar.MY()) * f2 * com.bytedance.adsdk.MY.vCE.vCE.IlO();
                }
            } else {
                fMeasureText = this.NV.measureText(str.substring(i5, i5 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i3 = i5;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                IlO ilOMY = MY(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i5);
                    String strTrim = strSubstring.trim();
                    ilOMY.IlO(strTrim, (f4 - f7) - ((strTrim.length() - strSubstring.length()) * f6));
                    i2 = i5;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    ilOMY.IlO(strTrim2, ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            MY(i).IlO(str.substring(i2), f4);
        }
        return this.bWL.subList(0, i);
    }

    private void IlO(com.bytedance.adsdk.MY.EO.tV tVVar, float f, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas) {
        List<com.bytedance.adsdk.MY.IlO.IlO.tV> listIlO = IlO(tVVar);
        for (int i = 0; i < listIlO.size(); i++) {
            Path pathTV = listIlO.get(i).tV();
            pathTV.computeBounds(this.lEW, false);
            this.DmF.reset();
            this.DmF.preTranslate(0.0f, (-my.Bc) * com.bytedance.adsdk.MY.vCE.vCE.IlO());
            this.DmF.preScale(f, f);
            pathTV.transform(this.DmF);
            if (my.EV) {
                IlO(pathTV, this.NV, canvas);
                IlO(pathTV, this.EV, canvas);
            } else {
                IlO(pathTV, this.EV, canvas);
                IlO(pathTV, this.NV, canvas);
            }
        }
    }

    private void IlO(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void IlO(String str, com.bytedance.adsdk.MY.EO.MY my, Canvas canvas) {
        if (my.EV) {
            IlO(str, this.NV, canvas);
            IlO(str, this.EV, canvas);
        } else {
            IlO(str, this.EV, canvas);
            IlO(str, this.NV, canvas);
        }
    }

    private void IlO(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.MY.IlO.IlO.tV> IlO(com.bytedance.adsdk.MY.EO.tV tVVar) {
        if (this.rp.containsKey(tVVar)) {
            return this.rp.get(tVVar);
        }
        List listIlO = tVVar.IlO();
        int size = listIlO.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.MY.IlO.IlO.tV(this.zPa, this, (zPa) listIlO.get(i), this.cl));
        }
        this.rp.put(tVVar, arrayList);
        return arrayList;
    }

    private String IlO(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!EO(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.hp.indexOfKey(j) >= 0) {
            return this.hp.get(j);
        }
        this.Bc.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.Bc.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.Bc.toString();
        this.hp.put(j, string);
        return string;
    }
}
