package com.bytedance.adsdk.ugeno.Cc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.bytedance.adsdk.ugeno.Bc.Bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Cc extends ViewGroup implements com.bytedance.adsdk.ugeno.Cc.IlO {
    private Drawable Bc;
    private int Cc;
    private int DmF;
    private int EO;
    private int EV;
    private int IlO;
    private int MY;
    private int NV;
    private SparseIntArray bWL;
    private tV.IlO cL;
    private com.bytedance.adsdk.ugeno.tV cl;
    private tV ea;
    private int[] hp;
    private Drawable lEW;
    private int rp;
    private int tV;
    private int vCE;
    private List<EO> zPa;

    public static class IlO extends ViewGroup.MarginLayoutParams implements MY {
        public static final Parcelable.Creator<IlO> CREATOR = new Parcelable.Creator<IlO>() { // from class: com.bytedance.adsdk.ugeno.Cc.Cc.IlO.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public IlO createFromParcel(Parcel parcel) {
                return new IlO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public IlO[] newArray(int i) {
                return new IlO[i];
            }
        };
        private int Bc;
        private float Cc;
        private int DmF;
        private float EO;
        private int IlO;
        private float MY;
        private boolean NV;
        private int lEW;
        private int tV;
        private int vCE;

        public IlO(IlO ilO) {
            super((ViewGroup.MarginLayoutParams) ilO);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = 16777215;
            this.DmF = 16777215;
            this.IlO = ilO.IlO;
            this.MY = ilO.MY;
            this.EO = ilO.EO;
            this.tV = ilO.tV;
            this.Cc = ilO.Cc;
            this.vCE = ilO.vCE;
            this.Bc = ilO.Bc;
            this.lEW = ilO.lEW;
            this.DmF = ilO.DmF;
            this.NV = ilO.NV;
        }

        public int EO() {
            return this.IlO;
        }

        public int IlO() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public int MY() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float tV() {
            return this.MY;
        }

        public int Bc() {
            return this.vCE;
        }

        public float Cc() {
            return this.EO;
        }

        public int DmF() {
            return this.lEW;
        }

        public void EO(int i) {
            this.IlO = i;
        }

        public boolean EV() {
            return this.NV;
        }

        public void IlO(float f) {
            this.MY = f;
        }

        public void MY(float f) {
            this.EO = f;
        }

        public int NV() {
            return this.DmF;
        }

        public int bWL() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        public int ea() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        public int hp() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        public int lEW() {
            return this.Bc;
        }

        public float rp() {
            return this.Cc;
        }

        public void tV(int i) {
            this.tV = i;
        }

        public int vCE() {
            return this.tV;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.IlO);
            parcel.writeFloat(this.MY);
            parcel.writeFloat(this.EO);
            parcel.writeInt(this.tV);
            parcel.writeFloat(this.Cc);
            parcel.writeInt(this.vCE);
            parcel.writeInt(this.Bc);
            parcel.writeInt(this.lEW);
            parcel.writeInt(this.DmF);
            parcel.writeByte(this.NV ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public int zPa() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        public void EO(float f) {
            this.Cc = f;
        }

        public void IlO(int i) {
            this.vCE = i;
        }

        public void MY(int i) {
            this.Bc = i;
        }

        public IlO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = 16777215;
            this.DmF = 16777215;
        }

        public IlO(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = 16777215;
            this.DmF = 16777215;
        }

        public IlO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = 16777215;
            this.DmF = 16777215;
        }

        public IlO(Parcel parcel) {
            super(0, 0);
            this.IlO = 1;
            this.MY = 0.0f;
            this.EO = 0.0f;
            this.tV = -1;
            this.Cc = -1.0f;
            this.vCE = -1;
            this.Bc = -1;
            this.lEW = 16777215;
            this.DmF = 16777215;
            this.IlO = parcel.readInt();
            this.MY = parcel.readFloat();
            this.EO = parcel.readFloat();
            this.tV = parcel.readInt();
            this.Cc = parcel.readFloat();
            this.vCE = parcel.readInt();
            this.Bc = parcel.readInt();
            this.lEW = parcel.readInt();
            this.DmF = parcel.readInt();
            this.NV = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public Cc(Context context) {
        super(context, null);
        this.vCE = -1;
        this.ea = new tV(this);
        this.zPa = new ArrayList();
        this.cL = new tV.IlO();
    }

    private boolean Cc(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewEO = EO(i - i3);
            if (viewEO != null && viewEO.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void IlO(int i, int i2) {
        if (this.bWL == null) {
            this.bWL = new SparseIntArray(getChildCount());
        }
        if (this.ea.MY(this.bWL)) {
            this.hp = this.ea.IlO(this.bWL);
        }
        int i3 = this.IlO;
        if (i3 == 0 || i3 == 1) {
            MY(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            EO(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.IlO);
        }
    }

    private boolean tV(int i, int i2) {
        if (Cc(i, i2)) {
            if (IlO()) {
                return (this.NV & 1) != 0;
            }
            return (this.DmF & 1) != 0;
        }
        if (IlO()) {
            return (this.NV & 2) != 0;
        }
        return (this.DmF & 2) != 0;
    }

    private boolean vCE(int i) {
        if (i >= 0 && i < this.zPa.size()) {
            for (int i2 = i + 1; i2 < this.zPa.size(); i2++) {
                if (this.zPa.get(i2).MY() > 0) {
                    return false;
                }
            }
            if (IlO()) {
                return (this.DmF & 4) != 0;
            }
            if ((this.NV & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    public View EO(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.hp;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    public int IlO(View view) {
        return 0;
    }

    public View MY(int i) {
        return EO(i);
    }

    private void MY(int i, int i2) {
        this.zPa.clear();
        this.cL.IlO();
        this.ea.IlO(this.cL, i, i2);
        this.zPa = this.cL.IlO;
        this.ea.IlO(i, i2);
        if (this.tV == 3) {
            for (EO eo : this.zPa) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < eo.lEW; i3++) {
                    View viewEO = EO(eo.ea + i3);
                    if (viewEO != null && viewEO.getVisibility() != 8) {
                        IlO ilO = (IlO) viewEO.getLayoutParams();
                        iMax = this.MY != 2 ? Math.max(iMax, viewEO.getMeasuredHeight() + Math.max(eo.rp - viewEO.getBaseline(), ((ViewGroup.MarginLayoutParams) ilO).topMargin) + ((ViewGroup.MarginLayoutParams) ilO).bottomMargin) : Math.max(iMax, viewEO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ilO).topMargin + Math.max((eo.rp - viewEO.getMeasuredHeight()) + viewEO.getBaseline(), ((ViewGroup.MarginLayoutParams) ilO).bottomMargin));
                    }
                }
                eo.Bc = iMax;
            }
        }
        this.ea.MY(i, i2, getPaddingTop() + getPaddingBottom());
        this.ea.IlO();
        IlO(this.IlO, i, i2, this.cL.MY);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.bWL == null) {
            this.bWL = new SparseIntArray(getChildCount());
        }
        this.hp = this.ea.IlO(view, i, layoutParams, this.bWL);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof IlO;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof IlO) {
            return new IlO((IlO) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new IlO((ViewGroup.MarginLayoutParams) layoutParams) : new IlO(layoutParams);
    }

    public int getAlignContent() {
        return this.Cc;
    }

    public int getAlignItems() {
        return this.tV;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.Bc;
    }

    public Drawable getDividerDrawableVertical() {
        return this.lEW;
    }

    public int getFlexDirection() {
        return this.IlO;
    }

    public List<EO> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.zPa.size());
        for (EO eo : this.zPa) {
            if (eo.MY() != 0) {
                arrayList.add(eo);
            }
        }
        return arrayList;
    }

    public List<EO> getFlexLinesInternal() {
        return this.zPa;
    }

    public int getFlexWrap() {
        return this.MY;
    }

    public int getJustifyContent() {
        return this.EO;
    }

    public int getLargestMainSize() {
        Iterator<EO> it = this.zPa.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().Cc);
        }
        return iMax;
    }

    public int getMaxLine() {
        return this.vCE;
    }

    public int getShowDividerHorizontal() {
        return this.DmF;
    }

    public int getShowDividerVertical() {
        return this.NV;
    }

    public int getSumOfCrossSize() {
        int size = this.zPa.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            EO eo = this.zPa.get(i2);
            if (tV(i2)) {
                i += IlO() ? this.EV : this.rp;
            }
            if (vCE(i2)) {
                i += IlO() ? this.EV : this.rp;
            }
            i += eo.Bc;
        }
        return i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.lEW == null && this.Bc == null) {
            return;
        }
        if (this.DmF == 0 && this.NV == 0) {
            return;
        }
        int iIlO = Bc.IlO(this);
        int i = this.IlO;
        if (i == 0) {
            IlO(canvas, iIlO == 1, this.MY == 2);
            return;
        }
        if (i == 1) {
            IlO(canvas, iIlO != 1, this.MY == 2);
            return;
        }
        if (i == 2) {
            boolean z = iIlO == 1;
            if (this.MY == 2) {
                z = !z;
            }
            MY(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iIlO == 1;
        if (this.MY == 2) {
            z2 = !z2;
        }
        MY(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        com.bytedance.adsdk.ugeno.tV tVVar = this.cl;
        if (tVVar != null) {
            tVVar.vCE();
        }
        int iIlO = Bc.IlO(this);
        int i5 = this.IlO;
        if (i5 == 0) {
            IlO(iIlO == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            IlO(iIlO != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            z2 = iIlO == 1;
            IlO(this.MY == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else {
            if (i5 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.IlO);
            }
            z2 = iIlO == 1;
            IlO(this.MY == 2 ? !z2 : z2, true, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.cl;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.tV tVVar = this.cl;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            IlO(iArrIlO[0], iArrIlO[1]);
        } else {
            IlO(i, i2);
        }
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.cl;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    public void setAlignContent(int i) {
        if (this.Cc != i) {
            this.Cc = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.tV != i) {
            this.tV = i;
            requestLayout();
        }
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.Bc) {
            return;
        }
        this.Bc = drawable;
        if (drawable != null) {
            this.EV = drawable.getIntrinsicHeight();
        } else {
            this.EV = 0;
        }
        MY();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.lEW) {
            return;
        }
        this.lEW = drawable;
        if (drawable != null) {
            this.rp = drawable.getIntrinsicWidth();
        } else {
            this.rp = 0;
        }
        MY();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.IlO != i) {
            this.IlO = i;
            requestLayout();
        }
    }

    public void setFlexLines(List<EO> list) {
        this.zPa = list;
    }

    public void setFlexWrap(int i) {
        if (this.MY != i) {
            this.MY = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.EO != i) {
            this.EO = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.vCE != i) {
            this.vCE = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.DmF) {
            this.DmF = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.NV) {
            this.NV = i;
            requestLayout();
        }
    }

    private boolean Cc(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.zPa.get(i2).MY() > 0) {
                return false;
            }
        }
        return true;
    }

    private void EO(int i, int i2) {
        this.zPa.clear();
        this.cL.IlO();
        this.ea.MY(this.cL, i, i2);
        this.zPa = this.cL.IlO;
        this.ea.IlO(i, i2);
        this.ea.MY(i, i2, getPaddingLeft() + getPaddingRight());
        this.ea.IlO();
        IlO(this.IlO, i, i2, this.cL.MY);
    }

    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.cl;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.cl;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.tV tVVar = this.cl;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    private boolean tV(int i) {
        if (i >= 0 && i < this.zPa.size()) {
            if (Cc(i)) {
                if (IlO()) {
                    return (this.DmF & 1) != 0;
                }
                return (this.NV & 1) != 0;
            }
            if (IlO()) {
                return (this.DmF & 2) != 0;
            }
            if ((this.NV & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    public View IlO(int i) {
        return getChildAt(i);
    }

    private void IlO(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void MY(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.zPa.size();
        for (int i3 = 0; i3 < size; i3++) {
            EO eo = this.zPa.get(i3);
            for (int i4 = 0; i4 < eo.lEW; i4++) {
                int i5 = eo.ea + i4;
                View viewEO = EO(i5);
                if (viewEO != null && viewEO.getVisibility() != 8) {
                    IlO ilO = (IlO) viewEO.getLayoutParams();
                    if (tV(i5, i4)) {
                        if (z2) {
                            top = viewEO.getBottom() + ((ViewGroup.MarginLayoutParams) ilO).bottomMargin;
                        } else {
                            top = (viewEO.getTop() - ((ViewGroup.MarginLayoutParams) ilO).topMargin) - this.EV;
                        }
                        MY(canvas, eo.IlO, top, eo.Bc);
                    }
                    if (i4 == eo.lEW - 1 && (this.DmF & 4) > 0) {
                        if (z2) {
                            bottom = (viewEO.getTop() - ((ViewGroup.MarginLayoutParams) ilO).topMargin) - this.EV;
                        } else {
                            bottom = viewEO.getBottom() + ((ViewGroup.MarginLayoutParams) ilO).bottomMargin;
                        }
                        MY(canvas, eo.IlO, bottom, eo.Bc);
                    }
                }
            }
            if (tV(i3)) {
                if (z) {
                    i2 = eo.EO;
                } else {
                    i2 = eo.IlO - this.rp;
                }
                IlO(canvas, i2, paddingTop, iMax);
            }
            if (vCE(i3) && (this.NV & 4) > 0) {
                if (z) {
                    i = eo.IlO - this.rp;
                } else {
                    i = eo.EO;
                }
                IlO(canvas, i, paddingTop, iMax);
            }
        }
    }

    public boolean IlO() {
        int i = this.IlO;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:43:0x00da */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:48:0x0101 */
    /* JADX WARN: Code duplicated, block: B:51:0x010a */
    /* JADX WARN: Code duplicated, block: B:53:0x0112 */
    /* JADX WARN: Code duplicated, block: B:54:0x0117 */
    /* JADX WARN: Code duplicated, block: B:58:0x0120 */
    /* JADX WARN: Code duplicated, block: B:59:0x0122 */
    /* JADX WARN: Code duplicated, block: B:60:0x0153 */
    /* JADX WARN: Code duplicated, block: B:61:0x017d */
    /* JADX WARN: Code duplicated, block: B:63:0x018a */
    /* JADX WARN: Code duplicated, block: B:64:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:67:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:68:0x01ed */
    /* JADX WARN: Code duplicated, block: B:70:0x01fc */
    /* JADX WARN: Code duplicated, block: B:71:0x0207 */
    private void IlO(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        float f;
        float f2;
        float fMax;
        int i5;
        int i6;
        View viewEO;
        int i7;
        int i8;
        int i9;
        char c;
        IlO ilO;
        float f3;
        float f4;
        float f5;
        int i10;
        char c2;
        int i11;
        IlO ilO2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.zPa.size();
        int i13 = 0;
        while (i13 < size) {
            EO eo = this.zPa.get(i13);
            if (tV(i13)) {
                int i14 = this.EV;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = this.EO;
            char c4 = 4;
            int i16 = 1;
            if (i15 == 0) {
                measuredWidth = paddingLeft;
                f = i12 - paddingRight;
            } else if (i15 == 1) {
                int i17 = eo.Cc;
                f = i17 - paddingLeft;
                measuredWidth = (i12 - i17) + paddingRight;
            } else {
                if (i15 == 2) {
                    int i18 = eo.Cc;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i15 == 3) {
                    measuredWidth = paddingLeft;
                    int iMY = eo.MY();
                    f2 = (i12 - eo.Cc) / (iMY != 1 ? iMY - 1 : 1.0f);
                    f = i12 - paddingRight;
                } else if (i15 == 4) {
                    int iMY2 = eo.MY();
                    f2 = iMY2 != 0 ? (i12 - eo.Cc) / iMY2 : 0.0f;
                    float f6 = f2 / 2.0f;
                    measuredWidth = paddingLeft + f6;
                    f = (i12 - paddingRight) - f6;
                } else if (i15 == 5) {
                    int iMY3 = eo.MY();
                    f2 = iMY3 != 0 ? (i12 - eo.Cc) / (iMY3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i12 - paddingRight) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.EO);
                }
                fMax = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < eo.lEW) {
                    i6 = eo.ea + i5;
                    viewEO = EO(i6);
                    if (viewEO != null) {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        c = c4;
                    } else if (viewEO.getVisibility() != 8) {
                        ilO = (IlO) viewEO.getLayoutParams();
                        f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) ilO).leftMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) ilO).rightMargin;
                        if (tV(i6, i5)) {
                            int i19 = this.rp;
                            float f7 = i19;
                            f3 += f7;
                            i10 = i19;
                            f5 = f4 - f7;
                        } else {
                            f5 = f4;
                            i10 = 0;
                        }
                        if (i5 == eo.lEW - i16) {
                            c2 = 4;
                            i11 = (this.NV & 4) > 0 ? this.rp : 0;
                            if (this.MY == 2) {
                                i7 = paddingLeft;
                                i8 = i16;
                                i9 = i5;
                                ilO2 = ilO;
                                c = c2;
                                if (z) {
                                    this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewEO.getMeasuredHeight());
                                } else {
                                    this.ea.IlO(viewEO, eo, Math.round(f3), paddingTop, Math.round(f3) + viewEO.getMeasuredWidth(), paddingTop + viewEO.getMeasuredHeight());
                                }
                            } else if (z) {
                                i8 = i16;
                                i9 = i5;
                                i7 = paddingLeft;
                                ilO2 = ilO;
                                c = c2;
                                this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f5), paddingBottom);
                            } else {
                                i7 = paddingLeft;
                                i8 = i16;
                                i9 = i5;
                                ilO2 = ilO;
                                c = c2;
                                this.ea.IlO(viewEO, eo, Math.round(f3), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f3) + viewEO.getMeasuredWidth(), paddingBottom);
                            }
                            measuredWidth = f3 + viewEO.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ilO2).rightMargin;
                            float measuredWidth2 = f5 - ((viewEO.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ilO2).leftMargin);
                            if (z) {
                                eo.IlO(viewEO, i11, 0, i10, 0);
                            } else {
                                eo.IlO(viewEO, i10, 0, i11, 0);
                            }
                            f = measuredWidth2;
                        } else {
                            c2 = 4;
                        }
                        if (this.MY == 2) {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            ilO2 = ilO;
                            c = c2;
                            if (z) {
                                this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewEO.getMeasuredHeight());
                            } else {
                                this.ea.IlO(viewEO, eo, Math.round(f3), paddingTop, Math.round(f3) + viewEO.getMeasuredWidth(), paddingTop + viewEO.getMeasuredHeight());
                            }
                        } else if (z) {
                            i8 = i16;
                            i9 = i5;
                            i7 = paddingLeft;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, Math.round(f3), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f3) + viewEO.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f3 + viewEO.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ilO2).rightMargin;
                        float measuredWidth3 = f5 - ((viewEO.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ilO2).leftMargin);
                        if (z) {
                            eo.IlO(viewEO, i11, 0, i10, 0);
                        } else {
                            eo.IlO(viewEO, i10, 0, i11, 0);
                        }
                        f = measuredWidth3;
                    } else {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        c = 4;
                    }
                    i5 = i9 + 1;
                    paddingLeft = i7;
                    i16 = i8;
                    c4 = c;
                }
                int i20 = paddingLeft;
                int i21 = eo.Bc;
                paddingTop += i21;
                paddingBottom -= i21;
                i13++;
                paddingLeft = i20;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i5 = 0;
            while (i5 < eo.lEW) {
                i6 = eo.ea + i5;
                viewEO = EO(i6);
                if (viewEO != null) {
                    i7 = paddingLeft;
                    i8 = i16;
                    i9 = i5;
                    c = c4;
                } else if (viewEO.getVisibility() != 8) {
                    ilO = (IlO) viewEO.getLayoutParams();
                    f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) ilO).leftMargin;
                    f4 = f - ((ViewGroup.MarginLayoutParams) ilO).rightMargin;
                    if (tV(i6, i5)) {
                        int i110 = this.rp;
                        float f8 = i110;
                        f3 += f8;
                        i10 = i110;
                        f5 = f4 - f8;
                    } else {
                        f5 = f4;
                        i10 = 0;
                    }
                    if (i5 == eo.lEW - i16) {
                        c2 = 4;
                        if ((this.NV & 4) > 0) {
                        }
                        if (this.MY == 2) {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            ilO2 = ilO;
                            c = c2;
                            if (z) {
                                this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewEO.getMeasuredHeight());
                            } else {
                                this.ea.IlO(viewEO, eo, Math.round(f3), paddingTop, Math.round(f3) + viewEO.getMeasuredWidth(), paddingTop + viewEO.getMeasuredHeight());
                            }
                        } else if (z) {
                            i8 = i16;
                            i9 = i5;
                            i7 = paddingLeft;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, Math.round(f3), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f3) + viewEO.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f3 + viewEO.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ilO2).rightMargin;
                        float measuredWidth4 = f5 - ((viewEO.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ilO2).leftMargin);
                        if (z) {
                            eo.IlO(viewEO, i11, 0, i10, 0);
                        } else {
                            eo.IlO(viewEO, i10, 0, i11, 0);
                        }
                        f = measuredWidth4;
                    } else {
                        c2 = 4;
                    }
                    if (this.MY == 2) {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        ilO2 = ilO;
                        c = c2;
                        if (z) {
                            this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewEO.getMeasuredHeight());
                        } else {
                            this.ea.IlO(viewEO, eo, Math.round(f3), paddingTop, Math.round(f3) + viewEO.getMeasuredWidth(), paddingTop + viewEO.getMeasuredHeight());
                        }
                    } else if (z) {
                        i8 = i16;
                        i9 = i5;
                        i7 = paddingLeft;
                        ilO2 = ilO;
                        c = c2;
                        this.ea.IlO(viewEO, eo, Math.round(f5) - viewEO.getMeasuredWidth(), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f5), paddingBottom);
                    } else {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        ilO2 = ilO;
                        c = c2;
                        this.ea.IlO(viewEO, eo, Math.round(f3), paddingBottom - viewEO.getMeasuredHeight(), Math.round(f3) + viewEO.getMeasuredWidth(), paddingBottom);
                    }
                    measuredWidth = f3 + viewEO.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ilO2).rightMargin;
                    float measuredWidth5 = f5 - ((viewEO.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ilO2).leftMargin);
                    if (z) {
                        eo.IlO(viewEO, i11, 0, i10, 0);
                    } else {
                        eo.IlO(viewEO, i10, 0, i11, 0);
                    }
                    f = measuredWidth5;
                } else {
                    i7 = paddingLeft;
                    i8 = i16;
                    i9 = i5;
                    c = 4;
                }
                i5 = i9 + 1;
                paddingLeft = i7;
                i16 = i8;
                c4 = c;
            }
            int i22 = paddingLeft;
            int i23 = eo.Bc;
            paddingTop += i23;
            paddingBottom -= i23;
            i13++;
            paddingLeft = i22;
        }
    }

    private void MY(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.Bc;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.EV + i2);
        this.Bc.draw(canvas);
    }

    public int MY(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void MY() {
        if (this.Bc == null && this.lEW == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00cf */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:49:0x0101 */
    /* JADX WARN: Code duplicated, block: B:52:0x010d */
    /* JADX WARN: Code duplicated, block: B:54:0x0115 */
    /* JADX WARN: Code duplicated, block: B:55:0x011a */
    /* JADX WARN: Code duplicated, block: B:58:0x0120 */
    /* JADX WARN: Code duplicated, block: B:59:0x0122 */
    /* JADX WARN: Code duplicated, block: B:60:0x0151 */
    /* JADX WARN: Code duplicated, block: B:61:0x0179 */
    /* JADX WARN: Code duplicated, block: B:63:0x0183 */
    /* JADX WARN: Code duplicated, block: B:64:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:67:0x01dc */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:70:0x01fa */
    /* JADX WARN: Code duplicated, block: B:71:0x0201 */
    private void IlO(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        View viewEO;
        int i8;
        boolean z3;
        char c;
        IlO ilO;
        float f4;
        float f5;
        float f6;
        float f7;
        int i9;
        char c2;
        int i10;
        IlO ilO2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i11 = i4 - i2;
        int i12 = (i3 - i) - paddingRight;
        int size = this.zPa.size();
        for (int i13 = 0; i13 < size; i13++) {
            EO eo = this.zPa.get(i13);
            if (tV(i13)) {
                int i14 = this.rp;
                paddingLeft += i14;
                i12 -= i14;
            }
            int i15 = this.EO;
            char c4 = 4;
            boolean z4 = true;
            if (i15 != 0) {
                if (i15 == 1) {
                    int i16 = eo.Cc;
                    f = (i11 - i16) + paddingBottom;
                    i5 = i16 - paddingTop;
                } else if (i15 == 2) {
                    int i17 = eo.Cc;
                    f2 = (i11 - paddingBottom) - ((i11 - i17) / 2.0f);
                    f = paddingTop + ((i11 - i17) / 2.0f);
                    f3 = 0.0f;
                } else if (i15 == 3) {
                    f = paddingTop;
                    int iMY = eo.MY();
                    f3 = (i11 - eo.Cc) / (iMY != 1 ? iMY - 1 : 1.0f);
                    f2 = i11 - paddingBottom;
                } else if (i15 == 4) {
                    int iMY2 = eo.MY();
                    f3 = iMY2 != 0 ? (i11 - eo.Cc) / iMY2 : 0.0f;
                    float f8 = f3 / 2.0f;
                    f = paddingTop + f8;
                    f2 = (i11 - paddingBottom) - f8;
                } else if (i15 == 5) {
                    int iMY3 = eo.MY();
                    f3 = iMY3 != 0 ? (i11 - eo.Cc) / (iMY3 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i11 - paddingBottom) - f3;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.EO);
                }
                fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < eo.lEW) {
                    i7 = eo.ea + i6;
                    viewEO = EO(i7);
                    if (viewEO != null) {
                        i8 = i6;
                        z3 = z4;
                        c = c4;
                    } else if (viewEO.getVisibility() != 8) {
                        ilO = (IlO) viewEO.getLayoutParams();
                        f4 = f + ((ViewGroup.MarginLayoutParams) ilO).topMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) ilO).bottomMargin;
                        if (tV(i7, i6)) {
                            int i18 = this.EV;
                            float f9 = i18;
                            f6 = f4 + f9;
                            i9 = i18;
                            f7 = f5 - f9;
                        } else {
                            f6 = f4;
                            f7 = f5;
                            i9 = 0;
                        }
                        if (i6 == eo.lEW - 1) {
                            c2 = 4;
                            i10 = (this.DmF & 4) > 0 ? this.EV : 0;
                            if (z) {
                                i8 = i6;
                                z3 = true;
                                ilO2 = ilO;
                                c = c2;
                                if (z2) {
                                    this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f7) - viewEO.getMeasuredHeight(), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f7));
                                } else {
                                    this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f6), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f6) + viewEO.getMeasuredHeight());
                                }
                            } else if (z2) {
                                i8 = i6;
                                z3 = true;
                                ilO2 = ilO;
                                c = c2;
                                this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f7) - viewEO.getMeasuredHeight(), i12, Math.round(f7));
                            } else {
                                i8 = i6;
                                z3 = true;
                                ilO2 = ilO;
                                c = c2;
                                this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewEO.getMeasuredHeight());
                            }
                            IlO ilO3 = ilO2;
                            float measuredHeight = f6 + viewEO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ilO3).bottomMargin;
                            float measuredHeight2 = f7 - ((viewEO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ilO3).topMargin);
                            if (z2) {
                                eo.IlO(viewEO, 0, i10, 0, i9);
                            } else {
                                eo.IlO(viewEO, 0, i9, 0, i10);
                            }
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        } else {
                            c2 = 4;
                        }
                        if (z) {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            if (z2) {
                                this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f7) - viewEO.getMeasuredHeight(), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f6), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f6) + viewEO.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f7) - viewEO.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewEO.getMeasuredHeight());
                        }
                        IlO ilO4 = ilO2;
                        float measuredHeight3 = f6 + viewEO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ilO4).bottomMargin;
                        float measuredHeight4 = f7 - ((viewEO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ilO4).topMargin);
                        if (z2) {
                            eo.IlO(viewEO, 0, i10, 0, i9);
                        } else {
                            eo.IlO(viewEO, 0, i9, 0, i10);
                        }
                        f = measuredHeight3;
                        f2 = measuredHeight4;
                    } else {
                        i8 = i6;
                        z3 = true;
                        c = 4;
                    }
                    i6 = i8 + 1;
                    z4 = z3;
                    c4 = c;
                }
                int i19 = eo.Bc;
                paddingLeft += i19;
                i12 -= i19;
            } else {
                f = paddingTop;
                i5 = i11 - paddingBottom;
            }
            f2 = i5;
            f3 = 0.0f;
            fMax = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < eo.lEW) {
                i7 = eo.ea + i6;
                viewEO = EO(i7);
                if (viewEO != null) {
                    i8 = i6;
                    z3 = z4;
                    c = c4;
                } else if (viewEO.getVisibility() != 8) {
                    ilO = (IlO) viewEO.getLayoutParams();
                    f4 = f + ((ViewGroup.MarginLayoutParams) ilO).topMargin;
                    f5 = f2 - ((ViewGroup.MarginLayoutParams) ilO).bottomMargin;
                    if (tV(i7, i6)) {
                        int i110 = this.EV;
                        float f10 = i110;
                        f6 = f4 + f10;
                        i9 = i110;
                        f7 = f5 - f10;
                    } else {
                        f6 = f4;
                        f7 = f5;
                        i9 = 0;
                    }
                    if (i6 == eo.lEW - 1) {
                        c2 = 4;
                        if ((this.DmF & 4) > 0) {
                        }
                        if (z) {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            if (z2) {
                                this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f7) - viewEO.getMeasuredHeight(), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f6), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f6) + viewEO.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f7) - viewEO.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i8 = i6;
                            z3 = true;
                            ilO2 = ilO;
                            c = c2;
                            this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewEO.getMeasuredHeight());
                        }
                        IlO ilO5 = ilO2;
                        float measuredHeight5 = f6 + viewEO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ilO5).bottomMargin;
                        float measuredHeight6 = f7 - ((viewEO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ilO5).topMargin);
                        if (z2) {
                            eo.IlO(viewEO, 0, i10, 0, i9);
                        } else {
                            eo.IlO(viewEO, 0, i9, 0, i10);
                        }
                        f = measuredHeight5;
                        f2 = measuredHeight6;
                    } else {
                        c2 = 4;
                    }
                    if (z) {
                        i8 = i6;
                        z3 = true;
                        ilO2 = ilO;
                        c = c2;
                        if (z2) {
                            this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f7) - viewEO.getMeasuredHeight(), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f7));
                        } else {
                            this.ea.IlO(viewEO, eo, false, paddingLeft, Math.round(f6), paddingLeft + viewEO.getMeasuredWidth(), Math.round(f6) + viewEO.getMeasuredHeight());
                        }
                    } else if (z2) {
                        i8 = i6;
                        z3 = true;
                        ilO2 = ilO;
                        c = c2;
                        this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f7) - viewEO.getMeasuredHeight(), i12, Math.round(f7));
                    } else {
                        i8 = i6;
                        z3 = true;
                        ilO2 = ilO;
                        c = c2;
                        this.ea.IlO(viewEO, eo, true, i12 - viewEO.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewEO.getMeasuredHeight());
                    }
                    IlO ilO6 = ilO2;
                    float measuredHeight7 = f6 + viewEO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ilO6).bottomMargin;
                    float measuredHeight8 = f7 - ((viewEO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ilO6).topMargin);
                    if (z2) {
                        eo.IlO(viewEO, 0, i10, 0, i9);
                    } else {
                        eo.IlO(viewEO, 0, i9, 0, i10);
                    }
                    f = measuredHeight7;
                    f2 = measuredHeight8;
                } else {
                    i8 = i6;
                    z3 = true;
                    c = 4;
                }
                i6 = i8 + 1;
                z4 = z3;
                c4 = c;
            }
            int i111 = eo.Bc;
            paddingLeft += i111;
            i12 -= i111;
        }
    }

    private void IlO(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.zPa.size();
        for (int i3 = 0; i3 < size; i3++) {
            EO eo = this.zPa.get(i3);
            for (int i4 = 0; i4 < eo.lEW; i4++) {
                int i5 = eo.ea + i4;
                View viewEO = EO(i5);
                if (viewEO != null && viewEO.getVisibility() != 8) {
                    IlO ilO = (IlO) viewEO.getLayoutParams();
                    if (tV(i5, i4)) {
                        if (z) {
                            left = viewEO.getRight() + ((ViewGroup.MarginLayoutParams) ilO).rightMargin;
                        } else {
                            left = (viewEO.getLeft() - ((ViewGroup.MarginLayoutParams) ilO).leftMargin) - this.rp;
                        }
                        IlO(canvas, left, eo.MY, eo.Bc);
                    }
                    if (i4 == eo.lEW - 1 && (this.NV & 4) > 0) {
                        if (z) {
                            right = (viewEO.getLeft() - ((ViewGroup.MarginLayoutParams) ilO).leftMargin) - this.rp;
                        } else {
                            right = viewEO.getRight() + ((ViewGroup.MarginLayoutParams) ilO).rightMargin;
                        }
                        IlO(canvas, right, eo.MY, eo.Bc);
                    }
                }
            }
            if (tV(i3)) {
                if (z2) {
                    i2 = eo.tV;
                } else {
                    i2 = eo.MY - this.EV;
                }
                MY(canvas, paddingLeft, i2, iMax);
            }
            if (vCE(i3) && (this.DmF & 4) > 0) {
                if (z2) {
                    i = eo.MY - this.EV;
                } else {
                    i = eo.tV;
                }
                MY(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void IlO(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.lEW;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.rp + i, i3 + i2);
        this.lEW.draw(canvas);
    }

    public int IlO(View view, int i, int i2) {
        int i3;
        int i4;
        if (IlO()) {
            i3 = tV(i, i2) ? 0 + this.rp : 0;
            if ((this.NV & 4) <= 0) {
                return i3;
            }
            i4 = this.rp;
        } else {
            i3 = tV(i, i2) ? 0 + this.EV : 0;
            if ((this.DmF & 4) <= 0) {
                return i3;
            }
            i4 = this.EV;
        }
        return i3 + i4;
    }

    public void IlO(EO eo) {
        if (IlO()) {
            if ((this.NV & 4) > 0) {
                int i = eo.Cc;
                int i2 = this.rp;
                eo.Cc = i + i2;
                eo.vCE += i2;
                return;
            }
            return;
        }
        if ((this.DmF & 4) > 0) {
            int i3 = eo.Cc;
            int i4 = this.EV;
            eo.Cc = i3 + i4;
            eo.vCE += i4;
        }
    }

    public int IlO(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    public void IlO(View view, int i, int i2, EO eo) {
        if (tV(i, i2)) {
            if (IlO()) {
                int i3 = eo.Cc;
                int i4 = this.rp;
                eo.Cc = i3 + i4;
                eo.vCE += i4;
                return;
            }
            int i5 = eo.Cc;
            int i6 = this.EV;
            eo.Cc = i5 + i6;
            eo.vCE += i6;
        }
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.cl = eo;
    }
}
