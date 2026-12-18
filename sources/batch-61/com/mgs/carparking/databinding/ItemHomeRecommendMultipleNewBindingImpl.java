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
import oj.b;
import p9.c0;
import p9.k0;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeRecommendMultipleNewBindingImpl extends ItemHomeRecommendMultipleNewBinding {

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

    public ItemHomeRecommendMultipleNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
        b((k0) obj);
        return true;
    }

    public ItemHomeRecommendMultipleNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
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
        ((ItemHomeRecommendMultipleNewBinding) this).a.setTag(null);
        ((ItemHomeRecommendMultipleNewBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableList<c0> observableList, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 1;
        }
        return true;
    }

    public void b(@Nullable k0 k0Var) {
        ((ItemHomeRecommendMultipleNewBinding) this).c = k0Var;
        synchronized (this) {
            this.g |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:44:? */
    public void executeBindings() {
        long j;
        b bVar;
        String module_name;
        b bVar2;
        c cVar;
        ObservableList observableList;
        boolean z;
        boolean z2;
        ObservableList observableList2;
        c cVar2;
        HomeMultipleEntry homeMultipleEntry;
        int iIs_more;
        int iIs_change;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        k0 k0Var = ((ItemHomeRecommendMultipleNewBinding) this).c;
        long j2 = 7 & j;
        if (j2 != 0) {
            if (k0Var != null) {
                observableList2 = k0Var.e;
                cVar2 = k0Var.f;
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            updateRegistration(0, observableList2);
            if ((j & 6) != 0) {
                if (k0Var != null) {
                    homeMultipleEntry = k0Var.d;
                    bVar2 = k0Var.h;
                    bVar = k0Var.g;
                } else {
                    bVar = null;
                    homeMultipleEntry = null;
                    bVar2 = null;
                }
                if (homeMultipleEntry != null) {
                    iIs_more = homeMultipleEntry.is_more();
                    iIs_change = homeMultipleEntry.is_change();
                    module_name = homeMultipleEntry.getModule_name();
                } else {
                    module_name = null;
                    iIs_more = 0;
                    iIs_change = 0;
                }
                z = iIs_more == 1;
                z2 = iIs_change == 1;
                observableList = observableList2;
                cVar = cVar2;
            } else {
                bVar = null;
                module_name = null;
                bVar2 = null;
                observableList = observableList2;
                cVar = cVar2;
            }
            if ((6 & j) != 0) {
                a.a(this.e, Boolean.valueOf(z));
                a.b(this.e, bVar, false);
                a.a(this.f, Boolean.valueOf(z2));
                a.b(this.f, bVar2, false);
                TextViewBindingAdapter.setText(((ItemHomeRecommendMultipleNewBinding) this).b, module_name);
            }
            if ((j & 4) != 0) {
                ViewAdapter.b(((ItemHomeRecommendMultipleNewBinding) this).a, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(3));
            }
            if (j2 != 0) {
                me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeRecommendMultipleNewBinding) this).a, cVar, observableList, null, null, null, null);
            }
        }
        bVar = null;
        module_name = null;
        bVar2 = null;
        cVar = null;
        observableList = null;
        z = false;
        z2 = false;
        if ((6 & j) != 0) {
            a.a(this.e, Boolean.valueOf(z));
            a.b(this.e, bVar, false);
            a.a(this.f, Boolean.valueOf(z2));
            a.b(this.f, bVar2, false);
            TextViewBindingAdapter.setText(((ItemHomeRecommendMultipleNewBinding) this).b, module_name);
        }
        if ((j & 4) != 0) {
            ViewAdapter.b(((ItemHomeRecommendMultipleNewBinding) this).a, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(3));
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeRecommendMultipleNewBinding) this).a, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 != 0) {
            return false;
        }
        return a((ObservableList) obj, i3);
    }
}
