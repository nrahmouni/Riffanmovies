package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mgs.carparking.model.SEARCHCONTENTVIDEOVIEWMODEL;
import com.vungle.mediation.R;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class DialogSearchHistoryClearBindingImpl extends DialogSearchHistoryClearBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;
    public long g;

    public DialogSearchHistoryClearBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public void executeBindings() {
        long j;
        b bVar;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel = ((DialogSearchHistoryClearBinding) this).c;
        long j2 = j & 3;
        b bVar2 = null;
        if (j2 == 0 || searchcontentvideoviewmodel == null) {
            bVar = null;
        } else {
            bVar = searchcontentvideoviewmodel.y;
            bVar2 = searchcontentvideoviewmodel.x;
        }
        if (j2 != 0) {
            a.b(this.e, bVar2, false);
            a.b(this.f, bVar, false);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.g = 2L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        return false;
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        a((SEARCHCONTENTVIDEOVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        sparseIntArray.put(R.id.tv_message, 3);
        sparseIntArray.put(R.id.ll, 4);
    }

    public DialogSearchHistoryClearBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[4], (TextView) objArr[3]);
        this.g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.e = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[2];
        this.f = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel) {
        ((DialogSearchHistoryClearBinding) this).c = searchcontentvideoviewmodel;
        synchronized (this) {
            this.g |= 1;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }
}
