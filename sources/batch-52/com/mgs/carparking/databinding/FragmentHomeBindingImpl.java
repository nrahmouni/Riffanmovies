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
import com.esmoviecine.movie_es.R;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.ui.homecontent.HomePageViewModel;
import com.mgs.carparking.util.ScrollTextView;
import com.mgs.carparking.widgets.viewpager.SuperViewPager;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FragmentHomeBindingImpl extends FragmentHomeBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts t = null;

    @Nullable
    public static final SparseIntArray u;

    @NonNull
    public final TextView n;

    @NonNull
    public final View o;

    @NonNull
    public final RelativeLayout p;

    @NonNull
    public final RelativeLayout q;

    @NonNull
    public final Button r;
    public long s;

    public FragmentHomeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, t, u));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.s = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((HomePageViewModel) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 10);
        sparseIntArray.put(R.id.iv_home_search, 11);
        sparseIntArray.put(R.id.marqueeText, 12);
        sparseIntArray.put(R.id.tab_layout, 13);
        sparseIntArray.put(R.id.vp_content, 14);
        sparseIntArray.put(R.id.img_loading, 15);
        sparseIntArray.put(R.id.tv_empty, 16);
    }

    public FragmentHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[15], (ImageView) objArr[3], (ImageView) objArr[11], (ImageView) objArr[4], (RelativeLayout) objArr[0], (ScrollTextView) objArr[12], (RelativeLayout) objArr[1], (RelativeLayout) objArr[10], (TabLayout) objArr[13], (TextView) objArr[16], (TextView) objArr[5], (SuperViewPager) objArr[14]);
        this.s = -1L;
        ((FragmentHomeBinding) this).b.setTag(null);
        ((FragmentHomeBinding) this).d.setTag(null);
        ((FragmentHomeBinding) this).e.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.n = textView;
        textView.setTag(null);
        View view2 = (View) objArr[6];
        this.o = view2;
        view2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[7];
        this.p = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[8];
        this.q = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[9];
        this.r = button;
        button.setTag(null);
        ((FragmentHomeBinding) this).g.setTag(null);
        ((FragmentHomeBinding) this).k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.s |= 2;
        }
        return true;
    }

    public void d(@Nullable HomePageViewModel homePageViewModel) {
        ((FragmentHomeBinding) this).m = homePageViewModel;
        synchronized (this) {
            this.s |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e */
    /* JADX WARN: Code duplicated, block: B:30:0x006a */
    public void executeBindings() {
        long j;
        Boolean bool;
        b bVar;
        Boolean bool2;
        b bVar2;
        b bVar3;
        Boolean bool3;
        long j2;
        b bVar4;
        b bVar5;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        HomePageViewModel homePageViewModel = ((FragmentHomeBinding) this).m;
        Boolean bool4 = null;
        if ((31 & j) != 0) {
            if ((j & 24) == 0 || homePageViewModel == null) {
                bVar = null;
                bVar2 = null;
                bVar3 = null;
                bVar4 = null;
                bVar5 = null;
            } else {
                bVar = homePageViewModel.o;
                bVar4 = homePageViewModel.p;
                bVar5 = homePageViewModel.n;
                bVar2 = homePageViewModel.m;
                bVar3 = homePageViewModel.l;
            }
            if ((j & 25) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField = homePageViewModel != null ? homePageViewModel.g : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool3 = (Boolean) observableField.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 26) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField2 = homePageViewModel != null ? homePageViewModel.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 28) != 0) {
                ObservableField observableField3 = homePageViewModel != null ? homePageViewModel.e : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    bool4 = (Boolean) observableField3.get();
                }
            }
            bool = bool4;
            j2 = 24;
        } else {
            bool = null;
            bVar = null;
            bool2 = null;
            bVar2 = null;
            bVar3 = null;
            bool3 = null;
            j2 = 24;
            bVar4 = null;
            bVar5 = null;
        }
        if ((j & j2) != 0) {
            a.b(((FragmentHomeBinding) this).b, bVar5, false);
            a.b(((FragmentHomeBinding) this).d, bVar, false);
            a.b(this.n, bVar3, false);
            a.b(this.r, bVar4, false);
            a.b(((FragmentHomeBinding) this).g, bVar3, false);
            a.b(((FragmentHomeBinding) this).k, bVar2, false);
        }
        if ((25 & j) != 0) {
            a.a(this.o, bool3);
        }
        if ((28 & j) != 0) {
            a.a(this.p, bool);
        }
        if ((j & 26) != 0) {
            a.a(this.q, bool2);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
