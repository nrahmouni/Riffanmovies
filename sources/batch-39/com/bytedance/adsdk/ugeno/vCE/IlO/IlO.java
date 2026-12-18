package com.bytedance.adsdk.ugeno.vCE.IlO;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.vCE.tV;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class IlO extends LinearLayout {
    private int Bc;
    private int Cc;
    private int DmF;
    public int EO;
    private float EV;
    public Context IlO;
    public int MY;
    private float NV;
    private boolean lEW;
    private String rp;
    private List<View> tV;
    private int vCE;

    public abstract Drawable MY(int i);

    public void EO() {
        this.tV.clear();
        removeAllViews();
    }

    public void IlO(int i, int i2) {
        Iterator<View> it = this.tV.iterator();
        while (it.hasNext()) {
            it.next().setBackground(MY(this.vCE));
        }
        if (i < 0 || i >= this.tV.size()) {
            i = 0;
        }
        if (this.tV.size() > 0) {
            this.tV.get(i).setBackground(MY(this.Cc));
            this.DmF = i2;
        }
    }

    public void MY() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof MY) {
            this.EO = this.MY;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.MY, this.EO);
        if (getOrientation() == 1) {
            int i = this.Bc;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.Bc;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(MY(this.vCE));
        this.tV.add(view);
    }

    public int getSize() {
        return this.tV.size();
    }

    public void setIndicatorDirection(String str) {
        this.rp = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.EO = i;
    }

    public void setIndicatorWidth(int i) {
        this.MY = i;
    }

    public void setIndicatorX(float f) {
        this.NV = f;
    }

    public void setIndicatorY(float f) {
        this.EV = f;
    }

    public void setLoop(boolean z) {
        this.lEW = z;
    }

    public void setSelectedColor(int i) {
        this.Cc = i;
    }

    public void setUnSelectedColor(int i) {
        this.vCE = i;
    }

    public IlO(Context context) {
        super(context);
        this.Cc = -65536;
        this.vCE = -16776961;
        this.Bc = 5;
        this.MY = 40;
        this.EO = 20;
        this.rp = "row";
        this.IlO = context;
        this.tV = new ArrayList();
        setOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        float height2 = getHeight();
        float f = this.EV;
        layoutParams.topMargin = (int) (((int) ((height * f) / 100.0f)) - ((height2 * f) / 100.0f));
        float f2 = this.NV;
        layoutParams.leftMargin = (int) (((int) ((width * f2) / 100.0f)) - ((width2 * f2) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public void IlO() {
        post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.vCE.IlO.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.tV();
            }
        });
    }

    public void IlO(int i) {
        if (this instanceof MY) {
            this.EO = this.MY;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.MY, this.EO);
        if (getOrientation() == 1) {
            int i2 = this.Bc;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.Bc;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.MY, this.EO);
        if (getOrientation() == 1) {
            int i4 = this.Bc;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.Bc;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int iIlO = tV.IlO(this.lEW, this.DmF, this.tV.size());
        int iIlO2 = tV.IlO(this.lEW, i, this.tV.size());
        if (this.tV.size() == 0) {
            iIlO2 = 0;
        }
        if (!this.tV.isEmpty() && tV.IlO(iIlO, this.tV) && tV.IlO(iIlO2, this.tV)) {
            this.tV.get(iIlO).setBackground(MY(this.vCE));
            this.tV.get(iIlO).setLayoutParams(layoutParams2);
            this.tV.get(iIlO2).setBackground(MY(this.Cc));
            this.tV.get(iIlO2).setLayoutParams(layoutParams);
            this.DmF = i;
        }
    }
}
