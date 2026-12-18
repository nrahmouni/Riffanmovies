package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import bk.c;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.widgets.rv.SV_RV_inner;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import p9.s;
import p9.y;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeRecommendMultipleGusslikeHorizationBindingImpl extends ItemHomeRecommendMultipleGusslikeHorizationBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts g = null;

    @Nullable
    public static final SparseIntArray h = null;

    @NonNull
    public final RelativeLayout e;
    public long f;

    public ItemHomeRecommendMultipleGusslikeHorizationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, g, h));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((s) obj);
        return true;
    }

    public ItemHomeRecommendMultipleGusslikeHorizationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LinearLayout) objArr[0], (SV_RV_inner) objArr[3], (TextView) objArr[2]);
        this.f = -1L;
        ((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.e = relativeLayout;
        relativeLayout.setTag(null);
        ((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).b.setTag(null);
        ((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableList<y> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f |= 1;
        }
        return true;
    }

    public void b(@Nullable s sVar) {
        ((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).d = sVar;
        synchronized (this) {
            this.f |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        String str;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        b bVar;
        HomeMultipleEntry homeMultipleEntry;
        synchronized (this) {
            j = this.f;
            this.f = 0L;
        }
        s sVar = ((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).d;
        long j2 = 7 & j;
        b bVar2 = null;
        bVar2 = null;
        if (j2 != 0) {
            if (sVar != null) {
                observableList2 = sVar.d;
                cVar = sVar.e;
            } else {
                observableList2 = null;
                cVar = null;
            }
            updateRegistration(0, observableList2);
            if ((j & 6) != 0) {
                if (sVar != null) {
                    homeMultipleEntry = sVar.c;
                    bVar = sVar.f;
                } else {
                    bVar = null;
                    homeMultipleEntry = null;
                }
                String module_name = homeMultipleEntry != null ? homeMultipleEntry.getModule_name() : null;
                observableList = observableList2;
                String str2 = module_name;
                bVar2 = bVar;
                str = str2;
            } else {
                str = null;
                observableList = observableList2;
            }
        } else {
            str = null;
            cVar = null;
            observableList = null;
        }
        if ((6 & j) != 0) {
            a.b(this.e, bVar2, false);
            TextViewBindingAdapter.setText(((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).c, str);
        }
        if ((j & 4) != 0) {
            ViewAdapter.b(((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).b, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.c(0, false));
        }
        if (j2 != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeRecommendMultipleGusslikeHorizationBinding) this).b, cVar, observableList, null, null, null, null);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableList) obj, i2);
    }
}
