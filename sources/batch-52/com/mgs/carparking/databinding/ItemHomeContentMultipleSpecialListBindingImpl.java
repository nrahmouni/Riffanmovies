package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;
import n9.e1;
import n9.g1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ItemHomeContentMultipleSpecialListBindingImpl extends ItemHomeContentMultipleSpecialListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts f = null;

    @Nullable
    public static final SparseIntArray g = null;

    @NonNull
    public final LinearLayout d;
    public long e;

    public ItemHomeContentMultipleSpecialListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f, g));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.e != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.e = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((g1) obj);
        return true;
    }

    public ItemHomeContentMultipleSpecialListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RecyclerView) objArr[2], (TextView) objArr[1]);
        this.e = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        ((ItemHomeContentMultipleSpecialListBinding) this).a.setTag(null);
        ((ItemHomeContentMultipleSpecialListBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableList<e1> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.e |= 1;
        }
        return true;
    }

    public void b(@Nullable g1 g1Var) {
        ((ItemHomeContentMultipleSpecialListBinding) this).c = g1Var;
        synchronized (this) {
            this.e |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        synchronized (this) {
            j = this.e;
            this.e = 0L;
        }
        g1 g1Var = ((ItemHomeContentMultipleSpecialListBinding) this).c;
        long j2 = 7 & j;
        String module_name = null;
        if (j2 != 0) {
            if (g1Var != null) {
                observableList2 = g1Var.f;
                cVar2 = g1Var.g;
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            updateRegistration(0, observableList2);
            if ((j & 6) != 0) {
                HomeMultipleEntry homeMultipleEntry = g1Var != null ? g1Var.c : null;
                if (homeMultipleEntry != null) {
                    module_name = homeMultipleEntry.getModule_name();
                }
            }
            observableList = observableList2;
            cVar = cVar2;
        } else {
            cVar = null;
            observableList = null;
        }
        if ((4 & j) != 0) {
            ViewAdapter.b(((ItemHomeContentMultipleSpecialListBinding) this).a, a.c(0, false));
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeContentMultipleSpecialListBinding) this).a, cVar, observableList, null, null, null, null);
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentMultipleSpecialListBinding) this).b, module_name);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableList) obj, i2);
    }
}
