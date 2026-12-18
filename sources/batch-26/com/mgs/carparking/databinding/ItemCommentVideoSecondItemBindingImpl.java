package com.mgs.carparking.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.green.hand.library.widget.EmojiTextview;
import i9.u0;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ItemCommentVideoSecondItemBindingImpl extends ItemCommentVideoSecondItemBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts e = null;

    @Nullable
    public static final SparseIntArray f = null;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final EmojiTextview c;
    public long d;

    public ItemCommentVideoSecondItemBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, e, f));
    }

    public void executeBindings() {
        long j;
        Spanned spanned;
        synchronized (this) {
            j = this.d;
            this.d = 0L;
        }
        u0 u0Var = ((ItemCommentVideoSecondItemBinding) this).a;
        long j2 = 7 & j;
        b bVar = null;
        if (j2 != 0) {
            ObservableField observableField = u0Var != null ? u0Var.e : null;
            updateRegistration(0, observableField);
            spanned = observableField != null ? (Spanned) observableField.get() : null;
            if ((j & 6) != 0 && u0Var != null) {
                bVar = u0Var.h;
            }
        } else {
            spanned = null;
        }
        if ((j & 6) != 0) {
            a.c(this.b, bVar);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.c, spanned);
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.d != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.d = 4L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        b((u0) obj);
        return true;
    }

    public ItemCommentVideoSecondItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.d = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.b = linearLayout;
        linearLayout.setTag(null);
        EmojiTextview emojiTextview = (EmojiTextview) objArr[1];
        this.c = emojiTextview;
        emojiTextview.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Spanned> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.d |= 1;
        }
        return true;
    }

    public void b(@Nullable u0 u0Var) {
        ((ItemCommentVideoSecondItemBinding) this).a = u0Var;
        synchronized (this) {
            this.d |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
