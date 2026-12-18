package com.mgs.carparking.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import p9.a0;
import p9.g0;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ItemHomeRecommendMultipleMultipleBindingImpl extends ItemHomeRecommendMultipleMultipleBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final RelativeLayout e;

    @NonNull
    public final RelativeLayout f;

    @NonNull
    public final RoundedImageView g;

    @NonNull
    public final View h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;
    public long l;

    public ItemHomeRecommendMultipleMultipleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, m, n));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.l = 128L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        g((g0) obj);
        return true;
    }

    public ItemHomeRecommendMultipleMultipleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (RecyclerView) objArr[9], (TextView) objArr[2]);
        this.l = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.e = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[3];
        this.f = relativeLayout2;
        relativeLayout2.setTag(null);
        RoundedImageView roundedImageView = (RoundedImageView) objArr[4];
        this.g = roundedImageView;
        roundedImageView.setTag(null);
        View view2 = (View) objArr[5];
        this.h = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.i = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.j = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[8];
        this.k = textView3;
        textView3.setTag(null);
        ((ItemHomeRecommendMultipleMultipleBinding) this).a.setTag(null);
        ((ItemHomeRecommendMultipleMultipleBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 32;
        }
        return true;
    }

    public final boolean b(ObservableList<a0> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068 */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb */
    public void executeBindings() {
        long j;
        b bVar;
        String str;
        boolean z;
        String module_name;
        Boolean bool;
        SpannableString spannableString;
        String str2;
        String str3;
        b bVar2;
        c cVar;
        ObservableList observableList;
        b bVar3;
        b bVar4;
        c cVar2;
        ObservableList observableList2;
        Boolean bool2;
        HomeMultipleEntry homeMultipleEntry;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        g0 g0Var = ((ItemHomeRecommendMultipleMultipleBinding) this).c;
        if ((255 & j) != 0) {
            if ((j & 192) != 0) {
                if (g0Var != null) {
                    homeMultipleEntry = g0Var.c;
                    bVar4 = g0Var.k;
                    bVar3 = g0Var.l;
                } else {
                    homeMultipleEntry = null;
                    bVar3 = null;
                    bVar4 = null;
                }
                module_name = homeMultipleEntry != null ? homeMultipleEntry.getModule_name() : null;
            } else {
                module_name = null;
                bVar3 = null;
                bVar4 = null;
            }
            if ((j & 196) != 0) {
                if (g0Var != null) {
                    cVar2 = g0Var.j;
                    observableList2 = g0Var.i;
                } else {
                    cVar2 = null;
                    observableList2 = null;
                }
                updateRegistration(2, observableList2);
            } else {
                cVar2 = null;
                observableList2 = null;
            }
            if ((j & 193) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = g0Var != null ? g0Var.e : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 194) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = g0Var != null ? g0Var.g : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 200) == 0) {
                str3 = null;
            } else {
                ObservableField observableField3 = g0Var != null ? g0Var.f : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 208) != 0) {
                ObservableField observableField4 = g0Var != null ? g0Var.h : null;
                updateRegistration(4, observableField4);
                bool2 = observableField4 != null ? (Boolean) observableField4.get() : null;
                z = !ViewDataBinding.safeUnbox(bool2);
            } else {
                bool2 = null;
                z = false;
            }
            if ((j & 224) == 0) {
                cVar = cVar2;
                observableList = observableList2;
                bVar = bVar4;
                bVar2 = bVar3;
                bool = bool2;
                str = null;
            } else {
                ObservableField observableField5 = g0Var != null ? g0Var.d : null;
                updateRegistration(5, observableField5);
                if (observableField5 != null) {
                    cVar = cVar2;
                    observableList = observableList2;
                    Boolean bool3 = bool2;
                    str = (String) observableField5.get();
                    bVar = bVar4;
                    bVar2 = bVar3;
                    bool = bool3;
                } else {
                    cVar = cVar2;
                    observableList = observableList2;
                    bVar = bVar4;
                    bVar2 = bVar3;
                    bool = bool2;
                    str = null;
                }
            }
        } else {
            bVar = null;
            str = null;
            z = false;
            module_name = null;
            bool = null;
            spannableString = null;
            str2 = null;
            str3 = null;
            bVar2 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 192) != 0) {
            a.b(this.e, bVar2, false);
            a.b(this.f, bVar, false);
            TextViewBindingAdapter.setText(((ItemHomeRecommendMultipleMultipleBinding) this).b, module_name);
        }
        if ((j & 224) != 0) {
            qj.a.a(this.g, str, R.drawable.ic_video_default_horizontal);
        }
        if ((208 & j) != 0) {
            a.a(this.h, Boolean.valueOf(z));
            a.a(this.j, bool);
            a.a(this.k, Boolean.valueOf(z));
        }
        if ((194 & j) != 0) {
            TextViewBindingAdapter.setText(this.i, str2);
        }
        if ((193 & j) != 0) {
            TextViewBindingAdapter.setText(this.j, spannableString);
        }
        if ((200 & j) != 0) {
            TextViewBindingAdapter.setText(this.k, str3);
        }
        if ((128 & j) != 0) {
            ViewAdapter.b(((ItemHomeRecommendMultipleMultipleBinding) this).a, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(3));
        }
        if ((j & 196) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(((ItemHomeRecommendMultipleMultipleBinding) this).a, cVar, observableList, null, null, null, null);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public void g(@Nullable g0 g0Var) {
        ((ItemHomeRecommendMultipleMultipleBinding) this).c = g0Var;
        synchronized (this) {
            this.l |= 64;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableField) obj, i2);
        }
        if (i == 1) {
            return f((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableList) obj, i2);
        }
        if (i == 3) {
            return d((ObservableField) obj, i2);
        }
        if (i == 4) {
            return e((ObservableField) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
