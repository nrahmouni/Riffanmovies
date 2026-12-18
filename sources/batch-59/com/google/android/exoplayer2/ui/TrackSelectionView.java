package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import b5.d;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class TrackSelectionView extends LinearLayout {
    public final int a;
    public final LayoutInflater b;
    public final CheckedTextView c;
    public final CheckedTextView d;
    public final b e;
    public final SparseArray<DefaultTrackSelector.SelectionOverride> f;
    public boolean g;
    public boolean h;
    public d i;
    public CheckedTextView[][] j;
    public com.google.android.exoplayer2.trackselection.b.a k;
    public int l;
    public TrackGroupArray m;
    public boolean n;

    @Nullable
    public c o;

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.e(view);
        }
    }

    public interface c {
        void b(boolean z, List<DefaultTrackSelector.SelectionOverride> list);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int[] b(int[] iArr, int i) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArrCopyOf.length - 1] = i;
        return iArrCopyOf;
    }

    public static int[] c(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != i) {
                iArr2[i2] = i3;
                i2++;
            }
        }
        return iArr2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void f() {
        this.n = false;
        this.f.clear();
    }

    public final void g() {
        this.n = true;
        this.f.clear();
    }

    public final void h(View view) {
        this.n = false;
        Pair pair = (Pair) view.getTag();
        int iIntValue = ((Integer) pair.first).intValue();
        int iIntValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f.get(iIntValue);
        e5.a.e(this.k);
        if (selectionOverride == null) {
            if (!this.h && this.f.size() > 0) {
                this.f.clear();
            }
            this.f.put(iIntValue, new DefaultTrackSelector.SelectionOverride(iIntValue, new int[]{iIntValue2}));
            return;
        }
        int i = selectionOverride.c;
        int[] iArr = selectionOverride.b;
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zI = i(iIntValue);
        boolean z = zI || j();
        if (zIsChecked && z) {
            if (i == 1) {
                this.f.remove(iIntValue);
                return;
            } else {
                this.f.put(iIntValue, new DefaultTrackSelector.SelectionOverride(iIntValue, c(iArr, iIntValue2)));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (zI) {
            this.f.put(iIntValue, new DefaultTrackSelector.SelectionOverride(iIntValue, b(iArr, iIntValue2)));
        } else {
            this.f.put(iIntValue, new DefaultTrackSelector.SelectionOverride(iIntValue, new int[]{iIntValue2}));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.b = layoutInflaterFrom;
        b bVar = new b();
        this.e = bVar;
        this.i = new b5.a(getResources());
        this.m = TrackGroupArray.d;
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(chuangyuan.ycj.videolibrary.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(chuangyuan.ycj.videolibrary.R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(chuangyuan.ycj.videolibrary.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }

    public void d(com.google.android.exoplayer2.trackselection.b.a aVar, int i, boolean z, List<DefaultTrackSelector.SelectionOverride> list, @Nullable c cVar) {
        this.k = aVar;
        this.l = i;
        this.n = z;
        this.o = cVar;
        int size = this.h ? list.size() : Math.min(list.size(), 1);
        for (int i2 = 0; i2 < size; i2++) {
            DefaultTrackSelector.SelectionOverride selectionOverride = list.get(i2);
            this.f.put(selectionOverride.a, selectionOverride);
        }
        l();
    }

    public final void e(View view) {
        if (view == this.c) {
            g();
        } else if (view == this.d) {
            f();
        } else {
            h(view);
        }
        k();
        c cVar = this.o;
        if (cVar != null) {
            cVar.b(getIsDisabled(), getOverrides());
        }
    }

    public boolean getIsDisabled() {
        return this.n;
    }

    public List<DefaultTrackSelector.SelectionOverride> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f.size());
        for (int i = 0; i < this.f.size(); i++) {
            arrayList.add(this.f.valueAt(i));
        }
        return arrayList;
    }

    public final boolean i(int i) {
        return this.g && this.m.a(i).a > 1 && this.k.a(this.l, i, false) != 0;
    }

    public final boolean j() {
        return this.h && this.m.a > 1;
    }

    public final void k() {
        this.c.setChecked(this.n);
        this.d.setChecked(!this.n && this.f.size() == 0);
        for (int i = 0; i < this.j.length; i++) {
            DefaultTrackSelector.SelectionOverride selectionOverride = this.f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.j[i];
                if (i2 < checkedTextViewArr.length) {
                    checkedTextViewArr[i2].setChecked(selectionOverride != null && selectionOverride.a(i2));
                    i2++;
                }
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.g != z) {
            this.g = z;
            l();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.h != z) {
            this.h = z;
            if (!z && this.f.size() > 1) {
                for (int size = this.f.size() - 1; size > 0; size--) {
                    this.f.remove(size);
                }
            }
            l();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }

    public final void l() {
        int i;
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.k == null) {
            this.c.setEnabled(false);
            this.d.setEnabled(false);
            return;
        }
        this.c.setEnabled(true);
        this.d.setEnabled(true);
        TrackGroupArray trackGroupArrayE = this.k.e(this.l);
        this.m = trackGroupArrayE;
        this.j = new CheckedTextView[trackGroupArrayE.a][];
        boolean zJ = j();
        int i2 = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.m;
            if (i2 < trackGroupArray.a) {
                TrackGroup trackGroupA = trackGroupArray.a(i2);
                boolean zI = i(i2);
                this.j[i2] = new CheckedTextView[trackGroupA.a];
                for (int i3 = 0; i3 < trackGroupA.a; i3++) {
                    if (i3 == 0) {
                        addView(this.b.inflate(chuangyuan.ycj.videolibrary.R.layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    if (!zI && !zJ) {
                        i = R.layout.simple_list_item_single_choice;
                    } else {
                        i = R.layout.simple_list_item_multiple_choice;
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.b.inflate(i, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.a);
                    checkedTextView.setText(this.i.a(trackGroupA.a(i3)));
                    if (this.k.f(this.l, i2, i3) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setTag(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
                        checkedTextView.setOnClickListener(this.e);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.j[i2][i3] = checkedTextView;
                    addView(checkedTextView);
                }
                i2++;
            } else {
                k();
                return;
            }
        }
    }

    public void setTrackNameProvider(d dVar) {
        this.i = (d) e5.a.e(dVar);
        l();
    }
}
