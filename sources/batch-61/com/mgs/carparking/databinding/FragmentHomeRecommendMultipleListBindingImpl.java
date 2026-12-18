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
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListAdapter;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import com.mgs.carparking.widgets.FeedRootRecyclerView;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import mj.e;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class FragmentHomeRecommendMultipleListBindingImpl extends FragmentHomeRecommendMultipleListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final Button j;

    @NonNull
    public final RelativeLayout k;
    public long l;

    public FragmentHomeRecommendMultipleListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, m, n));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.l = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (3 == i) {
            d((HomeRecommendMultipleListAdapter) obj);
        } else {
            if (7 != i) {
                return false;
            }
            e((HomeRecommendMultipleListViewModel) obj);
        }
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(R.id.refresh_layout, 5);
        sparseIntArray.put(R.id.header, 6);
        sparseIntArray.put(R.id.tv_empty, 7);
        sparseIntArray.put(R.id.img_loading, 8);
    }

    public FragmentHomeRecommendMultipleListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (WaterDropHeader) objArr[6], (ImageView) objArr[8], (SmartRefreshLayout) objArr[5], (FeedRootRecyclerView) objArr[1], (TextView) objArr[7]);
        this.l = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.h = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.i = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[3];
        this.j = button;
        button.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.k = relativeLayout3;
        relativeLayout3.setTag(null);
        ((FragmentHomeRecommendMultipleListBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public final boolean c(ObservableList<e> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public void d(@Nullable HomeRecommendMultipleListAdapter homeRecommendMultipleListAdapter) {
        ((FragmentHomeRecommendMultipleListBinding) this).g = homeRecommendMultipleListAdapter;
    }

    public void e(@Nullable HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel) {
        ((FragmentHomeRecommendMultipleListBinding) this).f = homeRecommendMultipleListViewModel;
        synchronized (this) {
            this.l |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a */
    /* JADX WARN: Code duplicated, block: B:32:0x0063 */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        Boolean bool2;
        c cVar;
        ObservableList observableList;
        c cVar2;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel = ((FragmentHomeRecommendMultipleListBinding) this).f;
        if ((55 & j) != 0) {
            if ((j & 49) != 0) {
                if (homeRecommendMultipleListViewModel != null) {
                    observableList = homeRecommendMultipleListViewModel.r;
                    cVar2 = homeRecommendMultipleListViewModel.s;
                } else {
                    observableList = null;
                    cVar2 = null;
                }
                updateRegistration(0, observableList);
            } else {
                observableList = null;
                cVar2 = null;
            }
            if ((j & 50) == 0) {
                bool = null;
            } else {
                ObservableField observableField = homeRecommendMultipleListViewModel != null ? homeRecommendMultipleListViewModel.j : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 52) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField2 = homeRecommendMultipleListViewModel != null ? homeRecommendMultipleListViewModel.i : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.get();
                } else {
                    bool2 = null;
                }
            }
            bVar = ((j & 48) == 0 || homeRecommendMultipleListViewModel == null) ? null : homeRecommendMultipleListViewModel.t;
            cVar = cVar2;
        } else {
            bVar = null;
            bool = null;
            bool2 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 50) != 0) {
            a.a(this.i, bool);
        }
        if ((48 & j) != 0) {
            a.b(this.j, bVar, false);
        }
        if ((j & 52) != 0) {
            a.a(this.k, bool2);
        }
        if ((32 & j) != 0) {
            ViewAdapter.a(((FragmentHomeRecommendMultipleListBinding) this).d, null);
            ViewAdapter.b(((FragmentHomeRecommendMultipleListBinding) this).d, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.d(2, 1));
        }
        if ((j & 49) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentHomeRecommendMultipleListBinding) this).d, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableList) obj, i2);
        }
        if (i == 1) {
            return b((ObservableField) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
