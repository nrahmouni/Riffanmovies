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
import n9.s0;
import n9.y0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ItemHomeContentMultipleNewBindingImpl extends ItemHomeContentMultipleNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final LinearLayout e;

    @NonNull
    public final LinearLayout f;
    public long g;

    public ItemHomeContentMultipleNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.g = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        b((y0) obj);
        return true;
    }

    public ItemHomeContentMultipleNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RecyclerView) objArr[2], (TextView) objArr[1]);
        this.g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[3];
        this.e = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[4];
        this.f = linearLayout3;
        linearLayout3.setTag(null);
        ((ItemHomeContentMultipleNewBinding) this).a.setTag(null);
        ((ItemHomeContentMultipleNewBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableList<s0> observableList, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 1;
        }
        return true;
    }

    public void b(@Nullable y0 y0Var) {
        ((ItemHomeContentMultipleNewBinding) this).c = y0Var;
        synchronized (this) {
            this.g |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        String module_name;
        b bVar;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        b bVar2;
        HomeMultipleEntry homeMultipleEntry;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        y0 y0Var = ((ItemHomeContentMultipleNewBinding) this).c;
        long j2 = 7 & j;
        b bVar3 = null;
        bVar3 = null;
        if (j2 != 0) {
            if (y0Var != null) {
                observableList2 = y0Var.e;
                cVar2 = y0Var.f;
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            updateRegistration(0, observableList2);
            if ((j & 6) != 0) {
                if (y0Var != null) {
                    homeMultipleEntry = y0Var.d;
                    bVar = y0Var.h;
                    bVar2 = y0Var.g;
                } else {
                    bVar2 = null;
                    homeMultipleEntry = null;
                    bVar = null;
                }
                observableList = observableList2;
                cVar = cVar2;
                bVar3 = bVar2;
                module_name = homeMultipleEntry != null ? homeMultipleEntry.getModule_name() : null;
            } else {
                module_name = null;
                bVar = null;
                observableList = observableList2;
                cVar = cVar2;
            }
        } else {
            module_name = null;
            bVar = null;
            cVar = null;
            observableList = null;
        }
        if ((6 & j) != 0) {
            a.b(this.e, bVar3, false);
            a.b(this.f, bVar, false);
            TextViewBindingAdapter.setText(((ItemHomeContentMultipleNewBinding) this).b, module_name);
        }
        if ((j & 4) != 0) {
            ViewAdapter.b(((ItemHomeContentMultipleNewBinding) this).a, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(3));
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeContentMultipleNewBinding) this).a, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 != 0) {
            return false;
        }
        return a((ObservableList) obj, i3);
    }
}
