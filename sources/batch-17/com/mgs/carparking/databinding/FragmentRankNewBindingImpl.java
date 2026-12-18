package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.ui.ranklist.RankNumberNewViewModel;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class FragmentRankNewBindingImpl extends FragmentRankNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts n = null;

    @Nullable
    public static final SparseIntArray o;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final RelativeLayout j;

    @NonNull
    public final Button k;

    @NonNull
    public final RelativeLayout l;
    public long m;

    public FragmentRankNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, n, o));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.m = 8L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        c((RankNumberNewViewModel) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(R.id.view_top, 4);
        sparseIntArray.put(R.id.tab_layout, 5);
        sparseIntArray.put(R.id.tabLine, 6);
        sparseIntArray.put(R.id.mRv, 7);
        sparseIntArray.put(R.id.vp_content, 8);
        sparseIntArray.put(R.id.tv_empty, 9);
        sparseIntArray.put(R.id.img_loading, 10);
    }

    public FragmentRankNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[10], (RecyclerView) objArr[7], (TabLayout) objArr[5], (View) objArr[6], (TextView) objArr[9], (View) objArr[4], (ViewPager) objArr[8]);
        this.m = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[1];
        this.j = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[2];
        this.k = button;
        button.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[3];
        this.l = relativeLayout3;
        relativeLayout3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 1;
        }
        return true;
    }

    public void c(@Nullable RankNumberNewViewModel rankNumberNewViewModel) {
        ((FragmentRankNewBinding) this).h = rankNumberNewViewModel;
        synchronized (this) {
            this.m |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 */
    /* JADX WARN: Code duplicated, block: B:25:0x004c */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        synchronized (this) {
            j = this.m;
            this.m = 0L;
        }
        RankNumberNewViewModel rankNumberNewViewModel = ((FragmentRankNewBinding) this).h;
        if ((15 & j) != 0) {
            if ((j & 13) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField = rankNumberNewViewModel != null ? rankNumberNewViewModel.h : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool3 = (Boolean) observableField.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 14) == 0) {
                bool4 = null;
            } else {
                ObservableField observableField2 = rankNumberNewViewModel != null ? rankNumberNewViewModel.g : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    bool4 = (Boolean) observableField2.get();
                } else {
                    bool4 = null;
                }
            }
            bVar = ((j & 12) == 0 || rankNumberNewViewModel == null) ? null : rankNumberNewViewModel.k;
            Boolean bool5 = bool4;
            bool2 = bool3;
            bool = bool5;
        } else {
            bVar = null;
            bool = null;
            bool2 = null;
        }
        if ((13 & j) != 0) {
            a.a(this.j, bool2);
        }
        if ((12 & j) != 0) {
            a.b(this.k, bVar, false);
        }
        if ((j & 14) != 0) {
            a.a(this.l, bool);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
