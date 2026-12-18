package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.mgs.carparking.widgets.CircularImageView;
import com.vungle.mediation.R;
import i9.l1;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ItemExtensionRecordBindingImpl extends ItemExtensionRecordBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts g = null;

    @Nullable
    public static final SparseIntArray h = null;

    @NonNull
    public final RelativeLayout c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;
    public long f;

    public ItemExtensionRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, g, h));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((l1) obj);
        return true;
    }

    public ItemExtensionRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (CircularImageView) objArr[1]);
        this.f = -1L;
        ((ItemExtensionRecordBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.c = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.d = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[3];
        this.e = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f |= 1;
        }
        return true;
    }

    public void d(@Nullable l1 l1Var) {
        ((ItemExtensionRecordBinding) this).b = l1Var;
        synchronized (this) {
            this.f |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 */
    /* JADX WARN: Code duplicated, block: B:25:0x004d */
    public void executeBindings() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.f;
            this.f = 0L;
        }
        l1 l1Var = ((ItemExtensionRecordBinding) this).b;
        String str3 = null;
        if ((31 & j) != 0) {
            if ((j & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField = l1Var != null ? l1Var.d : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j & 26) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = l1Var != null ? l1Var.e : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 28) != 0) {
                ObservableField observableField3 = l1Var != null ? l1Var.c : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.get();
                }
            }
        } else {
            str = null;
            str2 = null;
        }
        if ((28 & j) != 0) {
            a.a(((ItemExtensionRecordBinding) this).a, str3, R.drawable.ic_avatar_login_default);
        }
        if ((25 & j) != 0) {
            TextViewBindingAdapter.setText(this.d, str);
        }
        if ((j & 26) != 0) {
            TextViewBindingAdapter.setText(this.e, str2);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableField) obj, i2);
        }
        if (i == 1) {
            return a((ObservableField) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return b((ObservableField) obj, i2);
    }
}
