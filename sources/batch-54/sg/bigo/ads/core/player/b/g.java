package sg.bigo.ads.core.player.b;

import android.content.Context;
import android.view.TextureView;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class g extends TextureView {
    public int a;
    public int b;
    private int c;

    public g(Context context, int i, int i2, int i3) {
        super(context);
        this.a = i;
        this.b = i2;
        this.c = i3;
        setLayoutParams((i3 == 1 || i3 == 4) ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-1, -2, 17));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (RuntimeException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008f */
    /* JADX WARN: Code duplicated, block: B:39:0x0095 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r12 != 4) goto L40;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r11, int r12) {
        /*
            r10 = this;
            super.onMeasure(r11, r12)
            int r12 = r10.a
            if (r12 <= 0) goto La4
            int r12 = r10.b
            if (r12 > 0) goto Ld
            goto La4
        Ld:
            int r12 = android.view.View.MeasureSpec.getMode(r11)
            int r11 = android.view.View.MeasureSpec.getSize(r11)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r12 == r0) goto L20
            if (r12 == 0) goto L20
            r0 = 1073741824(0x40000000, float:2.0)
            if (r12 == r0) goto L20
            return
        L20:
            int r12 = r10.c
            r0 = 4
            r1 = 2
            r2 = 1
            if (r12 == r2) goto L3d
            if (r12 == r1) goto L3d
            if (r12 != r0) goto L2c
            goto L3d
        L2c:
            r12 = 1065353216(0x3f800000, float:1.0)
            int r0 = r10.b
            float r0 = (float) r0
            float r0 = r0 * r12
            float r12 = (float) r11
            float r0 = r0 * r12
            int r12 = r10.a
            float r12 = (float) r12
            float r0 = r0 / r12
            int r12 = (int) r0
            r10.setMeasuredDimension(r11, r12)
            return
        L3d:
            int r11 = r10.getMeasuredWidth()
            double r3 = (double) r11
            int r11 = r10.getMeasuredHeight()
            double r5 = (double) r11
            android.content.Context r11 = r10.getContext()
            sg.bigo.ads.common.utils.e.c(r11)
            r7 = 0
            int r11 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r11 > 0) goto L5f
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 > 0) goto L5f
            int r11 = r10.a
            double r3 = (double) r11
            int r11 = r10.b
            double r5 = (double) r11
            goto L9e
        L5f:
            if (r11 <= 0) goto L95
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 > 0) goto L6f
            int r11 = r10.b
            double r11 = (double) r11
            double r11 = r11 * r3
            int r0 = r10.a
            double r0 = (double) r0
            double r5 = r11 / r0
            goto L9e
        L6f:
            if (r12 == r2) goto L83
            if (r12 == r1) goto L76
            if (r12 == r0) goto L83
            goto L9e
        L76:
            int r11 = r10.a
            double r0 = (double) r11
            double r0 = r0 * r5
            int r12 = r10.b
            double r7 = (double) r12
            double r7 = r7 * r3
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L95
            goto L8f
        L83:
            int r11 = r10.a
            double r0 = (double) r11
            double r0 = r0 * r5
            int r12 = r10.b
            double r7 = (double) r12
            double r7 = r7 * r3
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 < 0) goto L95
        L8f:
            double r0 = (double) r12
            double r0 = r0 * r3
            double r11 = (double) r11
            double r5 = r0 / r11
            goto L9e
        L95:
            int r11 = r10.a
            double r11 = (double) r11
            double r11 = r11 * r5
            int r0 = r10.b
            double r0 = (double) r0
            double r3 = r11 / r0
        L9e:
            int r11 = (int) r3
            int r12 = (int) r5
            r10.setMeasuredDimension(r11, r12)
            return
        La4:
            r11 = 0
            java.lang.String r12 = "VideoTextureView"
            java.lang.String r0 = "video width or height is invalidate"
            sg.bigo.ads.common.t.a.a(r11, r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.b.g.onMeasure(int, int):void");
    }
}
