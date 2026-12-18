package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import i9.a3;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PopLayoutVideoSeasonItemBindingImpl extends PopLayoutVideoSeasonItemBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts d = null;

    @Nullable
    public static final SparseIntArray e = null;

    @NonNull
    public final RecyclerView b;
    public long c;

    public PopLayoutVideoSeasonItemBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 1, d, e));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.c != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.c = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        a((VIDEOPLAYDETAILVIEWMODEL) obj);
        return true;
    }

    public PopLayoutVideoSeasonItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.c = -1L;
        RecyclerView recyclerView = (RecyclerView) objArr[0];
        this.b = recyclerView;
        recyclerView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
        ((PopLayoutVideoSeasonItemBinding) this).a = videoplaydetailviewmodel;
        synchronized (this) {
            this.c |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public final boolean b(ObservableList<a3> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.c |= 1;
        }
        return true;
    }

    public void executeBindings() {
        long j;
        c cVar;
        ObservableList observableList;
        c cVar2;
        synchronized (this) {
            j = this.c;
            this.c = 0L;
        }
        VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel = ((PopLayoutVideoSeasonItemBinding) this).a;
        long j2 = 7 & j;
        ObservableList observableList2 = null;
        if (j2 != 0) {
            if (videoplaydetailviewmodel != null) {
                c cVar3 = videoplaydetailviewmodel.q0;
                observableList2 = videoplaydetailviewmodel.r0;
                cVar2 = cVar3;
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
            ViewAdapter.b(this.b, a.b());
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.b, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return b((ObservableList) obj, i2);
    }
}
