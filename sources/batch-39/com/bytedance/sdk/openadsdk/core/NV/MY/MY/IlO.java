package com.bytedance.sdk.openadsdk.core.NV.MY.MY;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.MY.EO;
import com.bytedance.adsdk.ugeno.tV;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO extends FrameLayout {
    private final C0010IlO EO;
    private final RecyclerView IlO;
    private final List<EO> MY;
    private tV tV;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NV.MY.MY.IlO$IlO, reason: collision with other inner class name */
    public class C0010IlO extends RecyclerView.Adapter<MY> {
        private C0010IlO() {
        }

        @NonNull
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public MY onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.MY.EO eo = new com.bytedance.adsdk.ugeno.yoga.MY.EO(viewGroup.getContext());
            EO eo2 = (EO) IlO.this.MY.get(i);
            eo.setLayoutParams(new ViewGroup.LayoutParams(eo2.nvX(), eo2.YA()));
            return new MY(eo);
        }

        public int getItemViewType(int i) {
            return i;
        }

        public int getItemCount() {
            return IlO.this.MY.size();
        }

        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull MY my, int i) {
            my.IlO((EO) IlO.this.MY.get(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            this.IlO.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.IlO.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public static class MY extends RecyclerView.ViewHolder {
        private final ViewGroup IlO;

        public MY(@NonNull View view) {
            super(view);
            this.IlO = (ViewGroup) view;
        }

        public void IlO(EO eo) {
            View viewEV = eo.EV();
            ViewParent parent = viewEV.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewEV);
            }
            this.IlO.removeAllViews();
            this.IlO.addView(viewEV, new com.bytedance.adsdk.ugeno.yoga.MY.EO.IlO(eo.nvX(), eo.YA()));
        }
    }

    public void IlO(EO<View> eo) {
        if (eo == null) {
            return;
        }
        this.MY.add(eo);
        C0010IlO c0010IlO = this.EO;
        if (c0010IlO != null) {
            c0010IlO.notifyDataSetChanged();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.vCE();
        }
        super.onLayout(z, i, i2, i3, i4);
        tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        tV tVVar = this.tV;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
        tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    public IlO(@NonNull Context context) {
        super(context);
        this.MY = new CopyOnWriteArrayList();
        C0010IlO c0010IlO = new C0010IlO();
        this.EO = c0010IlO;
        RecyclerView recyclerView = new RecyclerView(context);
        this.IlO = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0010IlO);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void IlO(tV tVVar) {
        this.tV = tVVar;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.NV.MY.MY.MY my) {
        ViewGroup.LayoutParams layoutParams = this.IlO.getLayoutParams();
        layoutParams.width = my.nvX();
        layoutParams.height = my.YA();
        this.IlO.setLayoutParams(layoutParams);
    }
}
