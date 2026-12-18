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
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListAdapter;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;
import com.mgs.carparking.widgets.FeedRootRecyclerView;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import mj.e;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FragmentHomeContentMultipleListBindingImpl extends FragmentHomeContentMultipleListBinding {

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

    public FragmentHomeContentMultipleListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
            d((HomeContentMultipleListAdapter) obj);
        } else {
            if (7 != i) {
                return false;
            }
            e((HomeContentMultipleListViewModel) obj);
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

    public FragmentHomeContentMultipleListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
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
        ((FragmentHomeContentMultipleListBinding) this).d.setTag(null);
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

    public void d(@Nullable HomeContentMultipleListAdapter homeContentMultipleListAdapter) {
        ((FragmentHomeContentMultipleListBinding) this).g = homeContentMultipleListAdapter;
    }

    public void e(@Nullable HomeContentMultipleListViewModel homeContentMultipleListViewModel) {
        ((FragmentHomeContentMultipleListBinding) this).f = homeContentMultipleListViewModel;
        synchronized (this) {
            this.l |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 */
    /* JADX WARN: Code duplicated, block: B:32:0x0062 */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        Boolean bool2;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        HomeContentMultipleListViewModel homeContentMultipleListViewModel = ((FragmentHomeContentMultipleListBinding) this).f;
        if ((55 & j) != 0) {
            if ((j & 49) != 0) {
                if (homeContentMultipleListViewModel != null) {
                    observableList2 = homeContentMultipleListViewModel.o;
                    cVar2 = homeContentMultipleListViewModel.p;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(0, observableList2);
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            if ((j & 50) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField = homeContentMultipleListViewModel != null ? homeContentMultipleListViewModel.h : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    bool2 = (Boolean) observableField.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 52) == 0) {
                bool = null;
            } else {
                ObservableField observableField2 = homeContentMultipleListViewModel != null ? homeContentMultipleListViewModel.g : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool = (Boolean) observableField2.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 48) == 0 || homeContentMultipleListViewModel == null) {
                observableList = observableList2;
                cVar = cVar2;
                bVar = null;
            } else {
                bVar = homeContentMultipleListViewModel.q;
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
        if ((j & 50) != 0) {
            a.a(this.i, bool2);
        }
        if ((48 & j) != 0) {
            a.b(this.j, bVar, false);
        }
        if ((j & 52) != 0) {
            a.a(this.k, bool);
        }
        if ((32 & j) != 0) {
            ViewAdapter.a(((FragmentHomeContentMultipleListBinding) this).d, null);
            ViewAdapter.b(((FragmentHomeContentMultipleListBinding) this).d, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((j & 49) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentHomeContentMultipleListBinding) this).d, cVar, observableList, null, null, null, null);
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
