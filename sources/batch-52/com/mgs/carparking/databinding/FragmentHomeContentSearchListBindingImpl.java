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
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.HOMECONTENTSEARCHLISTVIEWMODEL;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import i9.w1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import mj.e;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FragmentHomeContentSearchListBindingImpl extends FragmentHomeContentSearchListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts s = null;

    @Nullable
    public static final SparseIntArray t;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final RelativeLayout j;

    @NonNull
    public final ImageView k;

    @NonNull
    public final RelativeLayout l;

    @NonNull
    public final Button m;

    @NonNull
    public final RelativeLayout n;

    @NonNull
    public final RelativeLayout o;

    @NonNull
    public final RecyclerView p;

    @NonNull
    public final RelativeLayout q;
    public long r;

    public FragmentHomeContentSearchListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, s, t));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.r = 64L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        f((HOMECONTENTSEARCHLISTVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.refresh_layout, 10);
        sparseIntArray.put(R.id.header, 11);
        sparseIntArray.put(R.id.tv2, 12);
        sparseIntArray.put(R.id.tv_empty, 13);
        sparseIntArray.put(R.id.tv1, 14);
        sparseIntArray.put(R.id.img_loading, 15);
    }

    public FragmentHomeContentSearchListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (WaterDropHeader) objArr[11], (ImageView) objArr[15], (SmartRefreshLayout) objArr[10], (RecyclerView) objArr[1], (TextView) objArr[14], (TextView) objArr[12], (TextView) objArr[13]);
        this.r = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.j = relativeLayout2;
        relativeLayout2.setTag(null);
        ImageView imageView = (ImageView) objArr[3];
        this.k = imageView;
        imageView.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.l = relativeLayout3;
        relativeLayout3.setTag(null);
        Button button = (Button) objArr[5];
        this.m = button;
        button.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[6];
        this.n = relativeLayout4;
        relativeLayout4.setTag(null);
        RelativeLayout relativeLayout5 = (RelativeLayout) objArr[7];
        this.o = relativeLayout5;
        relativeLayout5.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[8];
        this.p = recyclerView;
        recyclerView.setTag(null);
        RelativeLayout relativeLayout6 = (RelativeLayout) objArr[9];
        this.q = relativeLayout6;
        relativeLayout6.setTag(null);
        ((FragmentHomeContentSearchListBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 16;
        }
        return true;
    }

    public final boolean b(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 4;
        }
        return true;
    }

    public final boolean c(ObservableList<e> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 2;
        }
        return true;
    }

    public final boolean d(ObservableList<w1> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 1;
        }
        return true;
    }

    public final boolean e(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0078 */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6 */
    public void executeBindings() {
        long j;
        b bVar;
        b bVar2;
        b bVar3;
        c cVar;
        ObservableList observableList;
        c cVar2;
        ObservableList observableList2;
        boolean z;
        int i;
        boolean z2;
        c cVar3;
        ObservableList observableList3;
        synchronized (this) {
            j = this.r;
            this.r = 0L;
        }
        HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel = ((FragmentHomeContentSearchListBinding) this).h;
        if ((127 & j) != 0) {
            if ((j & 96) == 0 || homecontentsearchlistviewmodel == null) {
                bVar = null;
                bVar2 = null;
                bVar3 = null;
            } else {
                bVar = homecontentsearchlistviewmodel.w;
                bVar2 = homecontentsearchlistviewmodel.x;
                bVar3 = homecontentsearchlistviewmodel.y;
            }
            if ((j & 98) != 0) {
                if (homecontentsearchlistviewmodel != null) {
                    cVar = homecontentsearchlistviewmodel.t;
                    observableList = homecontentsearchlistviewmodel.s;
                } else {
                    cVar = null;
                    observableList = null;
                }
                updateRegistration(1, observableList);
            } else {
                cVar = null;
                observableList = null;
            }
            if ((j & 97) != 0) {
                if (homecontentsearchlistviewmodel != null) {
                    observableList3 = homecontentsearchlistviewmodel.u;
                    cVar3 = homecontentsearchlistviewmodel.v;
                } else {
                    cVar3 = null;
                    observableList3 = null;
                }
                updateRegistration(0, observableList3);
            } else {
                cVar3 = null;
                observableList3 = null;
            }
            if ((j & 100) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = homecontentsearchlistviewmodel != null ? homecontentsearchlistviewmodel.g : null;
                updateRegistration(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.get();
                } else {
                    z2 = false;
                }
            }
            long j2 = j & 104;
            if (j2 == 0) {
                i = 0;
            } else {
                ObservableBoolean observableBoolean2 = homecontentsearchlistviewmodel != null ? homecontentsearchlistviewmodel.f : null;
                updateRegistration(3, observableBoolean2);
                boolean z3 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j2 != 0) {
                    j |= z3 ? 256L : 128L;
                }
                if (z3) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j & 112) == 0) {
                cVar2 = cVar3;
                observableList2 = observableList3;
                z = false;
            } else {
                ObservableBoolean observableBoolean3 = homecontentsearchlistviewmodel != null ? homecontentsearchlistviewmodel.h : null;
                updateRegistration(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.get();
                    cVar2 = cVar3;
                    observableList2 = observableList3;
                } else {
                    cVar2 = cVar3;
                    observableList2 = observableList3;
                    z = false;
                }
            }
        } else {
            bVar = null;
            bVar2 = null;
            bVar3 = null;
            cVar = null;
            observableList = null;
            cVar2 = null;
            observableList2 = null;
            z = false;
            i = 0;
            z2 = false;
        }
        if ((j & 96) != 0) {
            a.b(this.j, bVar2, false);
            a.b(this.k, bVar3, false);
            a.b(this.m, bVar, false);
            a.b(this.o, bVar2, false);
        }
        if ((100 & j) != 0) {
            a.a(this.l, Boolean.valueOf(z2));
        }
        if ((104 & j) != 0) {
            this.n.setVisibility(i);
        }
        if ((64 & j) != 0) {
            ViewAdapter.b(this.p, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
            ViewAdapter.b(((FragmentHomeContentSearchListBinding) this).d, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((97 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.p, cVar2, observableList2, null, null, null, null);
        }
        if ((112 & j) != 0) {
            a.a(this.q, Boolean.valueOf(z));
        }
        if ((j & 98) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentHomeContentSearchListBinding) this).d, cVar, observableList, null, null, null, null);
        }
    }

    public void f(@Nullable HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel) {
        ((FragmentHomeContentSearchListBinding) this).h = homecontentsearchlistviewmodel;
        synchronized (this) {
            this.r |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableList) obj, i2);
        }
        if (i == 1) {
            return c((ObservableList) obj, i2);
        }
        if (i == 2) {
            return b((ObservableBoolean) obj, i2);
        }
        if (i == 3) {
            return e((ObservableBoolean) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return a((ObservableBoolean) obj, i2);
    }
}
