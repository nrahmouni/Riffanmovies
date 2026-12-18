package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.mgs.carparking.netbean.SeriesInfoEntry;
import com.vungle.mediation.R;
import i9.a3;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemVideoSeasonItemBindingImpl extends ItemVideoSeasonItemBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts d = null;

    @Nullable
    public static final SparseIntArray e = null;

    @NonNull
    public final TextView b;
    public long c;

    public ItemVideoSeasonItemBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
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
        b((a3) obj);
        return true;
    }

    public ItemVideoSeasonItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.c = -1L;
        TextView textView = (TextView) objArr[0];
        this.b = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.c |= 1;
        }
        return true;
    }

    public void b(@Nullable a3 a3Var) {
        ((ItemVideoSeasonItemBinding) this).a = a3Var;
        synchronized (this) {
            this.c |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        int colorFromResource;
        b bVar;
        String series;
        TextView textView;
        int i;
        SeriesInfoEntry seriesInfoEntry;
        synchronized (this) {
            j = this.c;
            this.c = 0L;
        }
        a3 a3Var = ((ItemVideoSeasonItemBinding) this).a;
        long j2 = j & 7;
        String str = null;
        if (j2 != 0) {
            if ((j & 6) != 0) {
                if (a3Var != null) {
                    seriesInfoEntry = a3Var.b;
                    bVar = a3Var.d;
                } else {
                    seriesInfoEntry = null;
                    bVar = null;
                }
                series = seriesInfoEntry != null ? seriesInfoEntry.getSeries() : null;
            } else {
                series = null;
                bVar = null;
            }
            ObservableField observableField = a3Var != null ? a3Var.c : null;
            updateRegistration(0, observableField);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            if (j2 != 0) {
                j |= zSafeUnbox ? 16L : 8L;
            }
            if (zSafeUnbox) {
                textView = this.b;
                i = R.color.color_commen;
            } else {
                textView = this.b;
                i = R.color.theme_bg_color;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(textView, i);
            str = series;
        } else {
            colorFromResource = 0;
            bVar = null;
        }
        if ((j & 6) != 0) {
            TextViewBindingAdapter.setText(this.b, str);
            a.b(this.b, bVar, false);
        }
        if ((j & 7) != 0) {
            this.b.setTextColor(colorFromResource);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
