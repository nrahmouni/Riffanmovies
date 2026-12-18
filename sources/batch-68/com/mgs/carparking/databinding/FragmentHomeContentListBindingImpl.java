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
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.homecontent.HomeContentListViewModel;
import com.mgs.carparking.util.DotView;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.mgs.carparking.widgets.cardbanner.CardBanner;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import n9.e0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class FragmentHomeContentListBindingImpl extends FragmentHomeContentListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts n = null;

    @Nullable
    public static final SparseIntArray o;

    @NonNull
    public final RelativeLayout i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f19j;

    @NonNull
    public final Button k;

    @NonNull
    public final RelativeLayout l;
    public long m;

    public FragmentHomeContentListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, n, o));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.m = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((HomeContentListViewModel) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(R.id.refresh_layout, 5);
        sparseIntArray.put(R.id.header, 6);
        sparseIntArray.put(R.id.homeCardBanner, 7);
        sparseIntArray.put(R.id.dotView, 8);
        sparseIntArray.put(R.id.tv_empty, 9);
        sparseIntArray.put(R.id.img_loading, 10);
    }

    public FragmentHomeContentListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (DotView) objArr[8], (WaterDropHeader) objArr[6], (CardBanner) objArr[7], (ImageView) objArr[10], (SmartRefreshLayout) objArr[5], (RecyclerView) objArr[1], (TextView) objArr[9]);
        this.m = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.f19j = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[3];
        this.k = button;
        button.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.l = relativeLayout3;
        relativeLayout3.setTag(null);
        ((FragmentHomeContentListBinding) this).f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 2;
        }
        return true;
    }

    public final boolean c(ObservableList<e0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.m |= 1;
        }
        return true;
    }

    public void d(@Nullable HomeContentListViewModel homeContentListViewModel) {
        ((FragmentHomeContentListBinding) this).h = homeContentListViewModel;
        synchronized (this) {
            this.m |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050 */
    /* JADX WARN: Code duplicated, block: B:32:0x006b */
    public void executeBindings() {
        long j2;
        b bVar;
        Boolean bool;
        Boolean bool2;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        synchronized (this) {
            j2 = this.m;
            this.m = 0L;
        }
        HomeContentListViewModel homeContentListViewModel = ((FragmentHomeContentListBinding) this).h;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                if (homeContentListViewModel != null) {
                    observableList2 = homeContentListViewModel.o;
                    cVar2 = homeContentListViewModel.p;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(0, observableList2);
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            if ((j2 & 26) == 0) {
                bool = null;
            } else {
                ObservableField observableField = homeContentListViewModel != null ? homeContentListViewModel.i : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.get();
                } else {
                    bool = null;
                }
            }
            if ((j2 & 28) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField2 = homeContentListViewModel != null ? homeContentListViewModel.h : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & 24) == 0 || homeContentListViewModel == null) {
                observableList = observableList2;
                cVar = cVar2;
                bVar = null;
            } else {
                bVar = homeContentListViewModel.r;
                observableList = observableList2;
                cVar = cVar2;
            }
        } else {
            bVar = null;
            bool = null;
            bool2 = null;
            cVar = null;
            observableList = null;
        }
        if ((26 & j2) != 0) {
            a.a(this.f19j, bool);
        }
        if ((24 & j2) != 0) {
            a.b(this.k, bVar, false);
        }
        if ((j2 & 28) != 0) {
            a.a(this.l, bool2);
        }
        if ((16 & j2) != 0) {
            ViewAdapter.b(((FragmentHomeContentListBinding) this).f, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(2));
        }
        if ((j2 & 25) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentHomeContentListBinding) this).f, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i3) {
        if (i == 0) {
            return c((ObservableList) obj, i3);
        }
        if (i == 1) {
            return b((ObservableField) obj, i3);
        }
        if (i != 2) {
            return false;
        }
        return a((ObservableField) obj, i3);
    }
}
