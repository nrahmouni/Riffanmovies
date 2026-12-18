package com.bytedance.sdk.openadsdk.EO;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class vCE extends ScrollView {
    private final NV IlO;
    private final com.bytedance.sdk.openadsdk.core.Cc.Cc MY;

    private void IlO() {
        if (this.IlO.lEW() != 0) {
            return;
        }
        this.IlO.IlO(BS.EO(getContext()), BS.Cc(getContext()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private static List<FilterWord> EO(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (list.get(i3).hasSecondOptions()) {
                i2 = i3;
            }
        }
        if (i2 != -1 && i2 <= list.size()) {
            i = i2;
        }
        FilterWord filterWord = list.get(i);
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            FilterWord next = it.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it.remove();
            }
        }
        return list;
    }

    private void MY(List<FilterWord> list) {
        this.MY.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            FilterWord filterWord = list.get(i);
            if (filterWord != null) {
                this.MY.addView(new Bc(getContext(), filterWord, this.IlO));
            }
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iMY = BS.MY(getContext(), this.IlO.DmF() ? 16.0f : 8.0f);
                layoutParams.topMargin = iMY;
                layoutParams.bottomMargin = iMY;
                this.MY.addView(new EV(getContext()), layoutParams);
            }
        }
    }

    public vCE(Context context, NV nv) {
        super(context);
        this.IlO = nv;
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
        this.MY = cc;
        cc.setOrientation(1);
        addView(cc, new FrameLayout.LayoutParams(-1, -2));
        if (nv.lEW() == 0) {
            IlO();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    public void IlO(List<FilterWord> list) {
        List<FilterWord> listEO = EO(list);
        if (listEO == null) {
            return;
        }
        MY(listEO);
    }
}
