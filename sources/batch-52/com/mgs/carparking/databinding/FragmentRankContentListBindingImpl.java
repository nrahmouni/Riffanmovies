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
import com.mgs.carparking.ui.ranklist.RankContentListViewModel;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import mj.e;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FragmentRankContentListBindingImpl extends FragmentRankContentListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n;

    @NonNull
    public final RelativeLayout g;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final Button i;

    @NonNull
    public final RelativeLayout j;

    @NonNull
    public final RelativeLayout k;
    public long l;

    public FragmentRankContentListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, m, n));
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
        if (7 != i) {
            return false;
        }
        e((RankContentListViewModel) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.put(R.id.refresh_layout, 6);
        sparseIntArray.put(R.id.header, 7);
        sparseIntArray.put(R.id.tv_empty, 8);
        sparseIntArray.put(R.id.img_loading, 9);
    }

    public FragmentRankContentListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (WaterDropHeader) objArr[7], (ImageView) objArr[9], (SmartRefreshLayout) objArr[6], (RecyclerView) objArr[1], (TextView) objArr[8]);
        this.l = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.g = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.h = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[3];
        this.i = button;
        button.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.j = relativeLayout3;
        relativeLayout3.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[5];
        this.k = relativeLayout4;
        relativeLayout4.setTag(null);
        ((FragmentRankContentListBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public final boolean d(ObservableList<e> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public void e(@Nullable RankContentListViewModel rankContentListViewModel) {
        ((FragmentRankContentListBinding) this).f = rankContentListViewModel;
        synchronized (this) {
            this.l |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051 */
    /* JADX WARN: Code duplicated, block: B:32:0x006d */
    /* JADX WARN: Code duplicated, block: B:41:0x0089 */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        RankContentListViewModel rankContentListViewModel = ((FragmentRankContentListBinding) this).f;
        if ((63 & j) != 0) {
            if ((j & 49) != 0) {
                if (rankContentListViewModel != null) {
                    observableList2 = rankContentListViewModel.t;
                    cVar2 = rankContentListViewModel.u;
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
                bool3 = null;
            } else {
                ObservableField observableField = rankContentListViewModel != null ? rankContentListViewModel.l : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    bool3 = (Boolean) observableField.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 52) == 0) {
                bool = null;
            } else {
                ObservableField observableField2 = rankContentListViewModel != null ? rankContentListViewModel.k : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool = (Boolean) observableField2.get();
                } else {
                    bool = null;
                }
            }
            if ((j & 56) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField3 = rankContentListViewModel != null ? rankContentListViewModel.j : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 48) == 0 || rankContentListViewModel == null) {
                observableList = observableList2;
                cVar = cVar2;
                bVar = null;
            } else {
                bVar = rankContentListViewModel.v;
                observableList = observableList2;
                cVar = cVar2;
            }
        } else {
            bVar = null;
            bool = null;
            bool2 = null;
            bool3 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 50) != 0) {
            a.a(this.h, bool3);
        }
        if ((48 & j) != 0) {
            a.b(this.i, bVar, false);
        }
        if ((j & 56) != 0) {
            a.a(this.j, bool2);
        }
        if ((52 & j) != 0) {
            a.a(this.k, bool);
        }
        if ((j & 49) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((FragmentRankContentListBinding) this).d, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableList) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
