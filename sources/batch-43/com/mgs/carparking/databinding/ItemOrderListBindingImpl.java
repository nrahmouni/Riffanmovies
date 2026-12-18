package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import i9.d2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemOrderListBindingImpl extends ItemOrderListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts h = null;

    @Nullable
    public static final SparseIntArray i = null;

    @NonNull
    public final ConstraintLayout f;
    public long g;

    public ItemOrderListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, h, i));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.g != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.g = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        e((d2) obj);
        return true;
    }

    public ItemOrderListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[2]);
        this.g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f = constraintLayout;
        constraintLayout.setTag(null);
        ((ItemOrderListBinding) this).a.setTag(null);
        ((ItemOrderListBinding) this).b.setTag(null);
        ((ItemOrderListBinding) this).c.setTag(null);
        ((ItemOrderListBinding) this).d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.g |= 4;
        }
        return true;
    }

    public void e(@Nullable d2 d2Var) {
        ((ItemOrderListBinding) this).e = d2Var;
        synchronized (this) {
            this.g |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    /* JADX WARN: Code duplicated, block: B:25:0x004e */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 */
    /* JADX WARN: Code duplicated, block: B:43:0x0085 */
    public void executeBindings() {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        synchronized (this) {
            j = this.g;
            this.g = 0L;
        }
        d2 d2Var = ((ItemOrderListBinding) this).e;
        if ((63 & j) != 0) {
            if ((j & 49) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = d2Var != null ? d2Var.e : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 50) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = d2Var != null ? d2Var.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 52) == 0) {
                str5 = null;
            } else {
                ObservableField observableField3 = d2Var != null ? d2Var.g : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str5 = (String) observableField3.get();
                } else {
                    str5 = null;
                }
            }
            if ((j & 56) == 0) {
                str4 = str5;
                str = null;
            } else {
                ObservableField observableField4 = d2Var != null ? d2Var.d : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.get();
                    str4 = str5;
                } else {
                    str4 = str5;
                    str = null;
                }
            }
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if ((j & 52) != 0) {
            TextViewBindingAdapter.setText(((ItemOrderListBinding) this).a, str4);
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemOrderListBinding) this).b, str3);
        }
        if ((56 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemOrderListBinding) this).c, str);
        }
        if ((j & 49) != 0) {
            TextViewBindingAdapter.setText(((ItemOrderListBinding) this).d, str2);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 == 0) {
            return c((ObservableField) obj, i3);
        }
        if (i2 == 1) {
            return a((ObservableField) obj, i3);
        }
        if (i2 == 2) {
            return d((ObservableField) obj, i3);
        }
        if (i2 != 3) {
            return false;
        }
        return b((ObservableField) obj, i3);
    }
}
