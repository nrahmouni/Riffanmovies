package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;
import n9.a1;
import n9.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemHomeContentMultipleNoTitleBindingImpl extends ItemHomeContentMultipleNoTitleBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static final ViewDataBinding.IncludedLayouts f54e = null;

    @Nullable
    public static final SparseIntArray f = null;

    @NonNull
    public final LinearLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f55d;

    public ItemHomeContentMultipleNoTitleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f54e, f));
    }

    public void executeBindings() {
        long j;
        c cVar;
        ObservableList observableList;
        c cVar2;
        synchronized (this) {
            j = this.f55d;
            this.f55d = 0L;
        }
        a1 a1Var = ((ItemHomeContentMultipleNoTitleBinding) this).b;
        long j2 = 7 & j;
        ObservableList observableList2 = null;
        if (j2 != 0) {
            if (a1Var != null) {
                observableList2 = a1Var.d;
                cVar2 = a1Var.e;
            } else {
                cVar2 = null;
            }
            updateRegistration(0, observableList2);
            cVar = cVar2;
            observableList = observableList2;
        } else {
            cVar = null;
            observableList = null;
        }
        if ((j & 4) != 0) {
            ViewAdapter.b(((ItemHomeContentMultipleNoTitleBinding) this).a, a.a(3));
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeContentMultipleNoTitleBinding) this).a, cVar, observableList, null, null, null, null);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f55d != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f55d = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((a1) obj);
        return true;
    }

    public ItemHomeContentMultipleNoTitleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RecyclerView) objArr[1]);
        this.f55d = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.c = linearLayout;
        linearLayout.setTag(null);
        ((ItemHomeContentMultipleNoTitleBinding) this).a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableList<u0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f55d |= 1;
        }
        return true;
    }

    public void b(@Nullable a1 a1Var) {
        ((ItemHomeContentMultipleNoTitleBinding) this).b = a1Var;
        synchronized (this) {
            this.f55d |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableList) obj, i2);
    }
}
