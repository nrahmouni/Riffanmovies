package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.FeedbackTypeEntry;
import i9.q1;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ItemFeedbackTypeNewBindingImpl extends ItemFeedbackTypeNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts g = null;

    @Nullable
    public static final SparseIntArray h = null;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final CheckBox c;

    @NonNull
    public final TextView d;
    public InverseBindingListener e;
    public long f;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            boolean zIsChecked = ItemFeedbackTypeNewBindingImpl.this.c.isChecked();
            q1 q1Var = ((ItemFeedbackTypeNewBinding) ItemFeedbackTypeNewBindingImpl.this).a;
            if (q1Var != null) {
                ObservableField observableField = q1Var.e;
                if (observableField != null) {
                    observableField.set(Boolean.valueOf(zIsChecked));
                }
            }
        }
    }

    public ItemFeedbackTypeNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, g, h));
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
        c((q1) obj);
        return true;
    }

    public ItemFeedbackTypeNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.e = new a();
        this.f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.b = linearLayout;
        linearLayout.setTag(null);
        CheckBox checkBox = (CheckBox) objArr[1];
        this.c = checkBox;
        checkBox.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.d = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f |= 1;
        }
        return true;
    }

    public void c(@Nullable q1 q1Var) {
        ((ItemFeedbackTypeNewBinding) this).a = q1Var;
        synchronized (this) {
            this.f |= 2;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        int colorFromResource;
        String name;
        b bVar;
        FeedbackTypeEntry feedbackTypeEntry;
        synchronized (this) {
            j = this.f;
            this.f = 0L;
        }
        q1 q1Var = ((ItemFeedbackTypeNewBinding) this).a;
        long j2 = j & 7;
        if (j2 != 0) {
            if ((j & 6) != 0) {
                if (q1Var != null) {
                    feedbackTypeEntry = q1Var.d;
                    bVar = q1Var.g;
                } else {
                    feedbackTypeEntry = null;
                    bVar = null;
                }
                name = feedbackTypeEntry != null ? feedbackTypeEntry.getName() : null;
            } else {
                name = null;
                bVar = null;
            }
            ObservableField observableField = q1Var != null ? q1Var.e : null;
            updateRegistration(0, observableField);
            zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            if (j2 != 0) {
                j |= zSafeUnbox ? 16L : 8L;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(this.d, zSafeUnbox ? R.color.color_333333 : R.color.color_666666);
        } else {
            zSafeUnbox = false;
            colorFromResource = 0;
            name = null;
            bVar = null;
        }
        if ((6 & j) != 0) {
            rj.a.b(this.b, bVar, false);
            TextViewBindingAdapter.setText(this.d, name);
        }
        if ((7 & j) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.c, zSafeUnbox);
            this.d.setTextColor(colorFromResource);
        }
        if ((j & 4) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.c, null, this.e);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return b((ObservableField) obj, i2);
    }
}
