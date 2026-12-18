package com.bytedance.adsdk.MY.EO.EO;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.MY.AXM;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EO extends tV {
    private final LinearLayout.LayoutParams DmF;
    private final List<TextView> EV;
    private final List<String> NV;
    private LinearLayout lEW;
    private String rp;

    private void IlO(TextView textView, com.bytedance.adsdk.MY.NV.IlO ilO, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(ilO.EO)) {
            textView.setTextColor(Color.parseColor(ilO.EO));
        }
        if (!TextUtils.isEmpty(ilO.tV)) {
            textView.setBackgroundColor(Color.parseColor(ilO.tV));
        }
        textView.setGravity(17);
        textView.setTextSize(ilO.Cc);
    }

    private void MY(String str) {
        if (TextUtils.isEmpty(str)) {
            this.lEW.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals("left")) {
            this.lEW.setGravity(3);
        } else if (str.equals("right")) {
            this.lEW.setGravity(5);
        } else {
            this.lEW.setGravity(17);
        }
    }

    private void EO(float f) {
        List listEO;
        com.bytedance.adsdk.MY.NV nv = ((tV) this).Bc;
        if (nv == null || (listEO = nv.EO()) == null || listEO.size() <= 0) {
            return;
        }
        this.lEW.setOrientation(0);
        this.lEW.setGravity(17);
        if (this.lEW.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.lEW.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.lEW.removeAllViews();
        if (linearLayout.getChildCount() != listEO.size()) {
            return;
        }
        List<String> listRp = rp();
        this.EV.clear();
        int i = 0;
        while (i < listEO.size()) {
            com.bytedance.adsdk.MY.NV.IlO ilO = (com.bytedance.adsdk.MY.NV.IlO) listEO.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.EV.add(textView);
            IlO(textView, ilO, (listRp == null || i >= listRp.size()) ? "" : listRp.get(i));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listEO.size(); i2++) {
            com.bytedance.adsdk.MY.NV.IlO ilO2 = (com.bytedance.adsdk.MY.NV.IlO) listEO.get(i2);
            TextView textView2 = this.EV.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = ilO2.vCE;
            if (i3 != 0) {
                this.DmF.bottomMargin = (int) (i3 * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                linearLayout.addView(textView2, this.DmF);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.lEW.setAlpha(f);
        this.lEW.addView(linearLayout);
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
        IlO(this.lEW, (int) (((tV) this).Bc.IlO() * fIlO), (int) (((tV) this).Bc.MY() * fIlO));
    }

    private List<String> rp() {
        com.bytedance.adsdk.MY.DmF dmF;
        AXM axmKBB;
        List listEO;
        if (((tV) this).Bc == null || (dmF = ((IlO) this).MY) == null || (axmKBB = dmF.kBB()) == null) {
            return null;
        }
        String strTV = ((tV) this).Bc.tV();
        if ((!TextUtils.isEmpty(strTV) || !TextUtils.isEmpty(this.rp)) && (listEO = ((tV) this).Bc.EO()) != null) {
            String strIlO = this.rp;
            if (TextUtils.isEmpty(strIlO)) {
                strIlO = axmKBB.IlO(strTV);
            }
            if (!TextUtils.isEmpty(strIlO)) {
                int length = strIlO.length();
                this.NV.clear();
                for (int i = 0; i < listEO.size(); i++) {
                    com.bytedance.adsdk.MY.NV.IlO ilO = (com.bytedance.adsdk.MY.NV.IlO) listEO.get(i);
                    int iMax = ilO.IlO;
                    int iMax2 = ilO.MY;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.NV.add("");
                    } else {
                        if (listEO.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.NV.add(strIlO.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.NV;
            }
        }
        return null;
    }

    public EO(com.bytedance.adsdk.MY.DmF dmF, Cc cc, Context context) {
        List listEO;
        String str;
        super(dmF, cc);
        this.DmF = new LinearLayout.LayoutParams(-2, -2);
        this.NV = new ArrayList();
        this.EV = new ArrayList();
        com.bytedance.adsdk.MY.NV nv = ((tV) this).Bc;
        if (nv != null && (listEO = nv.EO()) != null && listEO.size() > 0) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.lEW = linearLayout;
            linearLayout.setOrientation(0);
            MY(((com.bytedance.adsdk.MY.NV.IlO) listEO.get(0)).Bc);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(80);
            this.lEW.addView(linearLayout2);
            List<String> listRp = rp();
            for (int i = 0; i < listEO.size(); i++) {
                com.bytedance.adsdk.MY.NV.IlO ilO = (com.bytedance.adsdk.MY.NV.IlO) listEO.get(i);
                TextView textView = new TextView(context);
                if (listRp != null && i < listRp.size()) {
                    str = listRp.get(i);
                } else {
                    str = "";
                }
                IlO(textView, ilO, str);
                int i2 = ilO.vCE;
                if (i2 != 0) {
                    this.DmF.bottomMargin = (int) (i2 * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                    linearLayout2.addView(textView, this.DmF);
                } else {
                    linearLayout2.addView(textView);
                }
            }
            float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
            IlO(this.lEW, (int) (((tV) this).Bc.IlO() * fIlO), (int) (((tV) this).Bc.MY() * fIlO));
        }
    }

    public void MY(Canvas canvas, Matrix matrix, int i) {
        if (this.lEW != null) {
            canvas.save();
            canvas.concat(matrix);
            IlO(i);
            EO(vCE());
            this.lEW.draw(canvas);
            canvas.restore();
            return;
        }
        super.MY(canvas, matrix, i);
    }

    private static void IlO(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void IlO(String str) {
        this.rp = str;
    }
}
