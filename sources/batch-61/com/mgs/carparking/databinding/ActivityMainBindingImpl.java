package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.MAINVIEWMODEL;
import com.mgs.carparking.widgets.tab.TabLayout;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivityMainBindingImpl extends ActivityMainBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k = null;

    @Nullable
    public static final SparseIntArray l;

    @NonNull
    public final RelativeLayout e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final View i;
    public long j;

    public ActivityMainBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.j != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.j = 16L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        d((MAINVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(R.id.mFragmentContainerLayout, 6);
        sparseIntArray.put(R.id.mTabLayout, 7);
    }

    public ActivityMainBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[2], (FrameLayout) objArr[6], (TabLayout) objArr[7]);
        this.j = -1L;
        ((ActivityMainBinding) this).a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.e = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.g = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.h = textView2;
        textView2.setTag(null);
        View view2 = (View) objArr[5];
        this.i = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.j |= 1;
        }
        return true;
    }

    public void d(@Nullable MAINVIEWMODEL mainviewmodel) {
        ((ActivityMainBinding) this).d = mainviewmodel;
        synchronized (this) {
            this.j |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 */
    public void executeBindings() {
        long j;
        Boolean bool;
        b bVar;
        String str;
        long j2;
        b bVar2;
        Boolean bool2;
        synchronized (this) {
            j = this.j;
            this.j = 0L;
        }
        MAINVIEWMODEL mainviewmodel = ((ActivityMainBinding) this).d;
        Boolean bool3 = null;
        if ((31 & j) != 0) {
            if ((j & 24) == 0 || mainviewmodel == null) {
                bVar = null;
                bVar2 = null;
            } else {
                bVar = mainviewmodel.m;
                bVar2 = mainviewmodel.n;
            }
            if ((j & 25) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField = mainviewmodel != null ? mainviewmodel.g : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool2 = (Boolean) observableField.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 26) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = mainviewmodel != null ? mainviewmodel.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
            if ((j & 28) != 0) {
                ObservableField observableField3 = mainviewmodel != null ? mainviewmodel.h : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    bool3 = (Boolean) observableField3.get();
                }
            }
            bool = bool3;
            j2 = 24;
        } else {
            bool = null;
            bVar = null;
            str = null;
            j2 = 24;
            bVar2 = null;
            bool2 = null;
        }
        if ((j & j2) != 0) {
            a.b(((ActivityMainBinding) this).a, bVar, false);
            a.b(this.h, bVar2, false);
        }
        if ((j & 25) != 0) {
            a.a(this.f, bool2);
        }
        if ((26 & j) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
        if ((j & 28) != 0) {
            a.a(this.i, bool);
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
