package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.SPECIALDETAILNEWVIEWMODEL;
import com.mgs.carparking.widgets.WaterDropHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import i9.w2;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivitySpecialDetailNewBindingImpl extends ActivitySpecialDetailNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts q = null;

    @Nullable
    public static final SparseIntArray r;

    @NonNull
    public final RelativeLayout i;

    @NonNull
    public final ImageView j;

    @NonNull
    public final RelativeLayout k;

    @NonNull
    public final RelativeLayout l;

    @NonNull
    public final Button m;

    @NonNull
    public final RelativeLayout n;

    @NonNull
    public final RecyclerView o;
    public long p;

    public ActivitySpecialDetailNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, q, r));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.p != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.p = 64L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        f((SPECIALDETAILNEWVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(R.id.sortToolbar, 8);
        sparseIntArray.put(R.id.rl_title, 9);
        sparseIntArray.put(R.id.tv_empty, 10);
        sparseIntArray.put(R.id.img_loading1, 11);
        sparseIntArray.put(R.id.refresh_layout, 12);
        sparseIntArray.put(R.id.header, 13);
    }

    public ActivitySpecialDetailNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (WaterDropHeader) objArr[13], (ImageView) objArr[11], (SmartRefreshLayout) objArr[12], (RelativeLayout) objArr[9], (Toolbar) objArr[8], (TextView) objArr[2], (TextView) objArr[10]);
        this.p = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.i = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.j = imageView;
        imageView.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[3];
        this.k = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.l = relativeLayout3;
        relativeLayout3.setTag(null);
        Button button = (Button) objArr[5];
        this.m = button;
        button.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[6];
        this.n = relativeLayout4;
        relativeLayout4.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[7];
        this.o = recyclerView;
        recyclerView.setTag(null);
        ((ActivitySpecialDetailNewBinding) this).f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 1;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 16;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 8;
        }
        return true;
    }

    public final boolean e(ObservableList<w2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.p |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059 */
    /* JADX WARN: Code duplicated, block: B:37:0x0073 */
    /* JADX WARN: Code duplicated, block: B:46:0x008f */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 */
    public void executeBindings() {
        long j;
        b bVar;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        String str;
        b bVar2;
        c cVar;
        ObservableList observableList;
        b bVar3;
        b bVar4;
        c cVar2;
        ObservableList observableList2;
        synchronized (this) {
            j = this.p;
            this.p = 0L;
        }
        SPECIALDETAILNEWVIEWMODEL specialdetailnewviewmodel = ((ActivitySpecialDetailNewBinding) this).h;
        if ((127 & j) != 0) {
            if ((j & 96) == 0 || specialdetailnewviewmodel == null) {
                bVar3 = null;
                bVar4 = null;
            } else {
                bVar3 = specialdetailnewviewmodel.w;
                bVar4 = specialdetailnewviewmodel.x;
            }
            if ((j & 98) != 0) {
                if (specialdetailnewviewmodel != null) {
                    cVar2 = specialdetailnewviewmodel.v;
                    observableList2 = specialdetailnewviewmodel.u;
                } else {
                    cVar2 = null;
                    observableList2 = null;
                }
                updateRegistration(1, observableList2);
            } else {
                cVar2 = null;
                observableList2 = null;
            }
            if ((j & 97) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField = specialdetailnewviewmodel != null ? specialdetailnewviewmodel.o : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool2 = (Boolean) observableField.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 100) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField2 = specialdetailnewviewmodel != null ? specialdetailnewviewmodel.n : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool3 = (Boolean) observableField2.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 104) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = specialdetailnewviewmodel != null ? specialdetailnewviewmodel.g : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.get();
                } else {
                    str = null;
                }
            }
            if ((j & 112) == 0) {
                bVar = bVar4;
                cVar = cVar2;
                observableList = observableList2;
                bVar2 = bVar3;
                bool = null;
            } else {
                ObservableField observableField4 = specialdetailnewviewmodel != null ? specialdetailnewviewmodel.m : null;
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    cVar = cVar2;
                    observableList = observableList2;
                    b bVar5 = bVar3;
                    bool = (Boolean) observableField4.get();
                    bVar = bVar4;
                    bVar2 = bVar5;
                } else {
                    bVar = bVar4;
                    cVar = cVar2;
                    observableList = observableList2;
                    bVar2 = bVar3;
                    bool = null;
                }
            }
        } else {
            bVar = null;
            bool = null;
            bool2 = null;
            bool3 = null;
            str = null;
            bVar2 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 96) != 0) {
            a.b(this.j, bVar2, false);
            a.b(this.m, bVar, false);
        }
        if ((j & 97) != 0) {
            a.a(this.k, bool2);
        }
        if ((112 & j) != 0) {
            a.a(this.l, bool);
        }
        if ((100 & j) != 0) {
            a.a(this.n, bool3);
        }
        if ((64 & j) != 0) {
            ViewAdapter.b(this.o, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((98 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.o, cVar, observableList, null, null, null, null);
        }
        if ((j & 104) != 0) {
            TextViewBindingAdapter.setText(((ActivitySpecialDetailNewBinding) this).f, str);
        }
    }

    public void f(@Nullable SPECIALDETAILNEWVIEWMODEL specialdetailnewviewmodel) {
        ((ActivitySpecialDetailNewBinding) this).h = specialdetailnewviewmodel;
        synchronized (this) {
            this.p |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return e((ObservableList) obj, i2);
        }
        if (i == 2) {
            return a((ObservableField) obj, i2);
        }
        if (i == 3) {
            return d((ObservableField) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
