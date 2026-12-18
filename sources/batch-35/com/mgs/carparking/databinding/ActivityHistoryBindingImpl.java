package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.mgs.carparking.model.HISTORYVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import com.vungle.mediation.R;
import i9.v1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ActivityHistoryBindingImpl extends ActivityHistoryBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j;

    @Nullable
    public static final SparseIntArray k;

    @NonNull
    public final RelativeLayout d;

    @NonNull
    public final TextView e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public long i;

    public ActivityHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.i != 0) {
                return true;
            }
            return this.a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 32L;
        }
        this.a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((HISTORYVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        j = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{6}, new int[]{R.layout.actionbar_back});
        k = null;
    }

    public ActivityHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[6], (RecyclerView) objArr[1]);
        this.i = -1L;
        setContainedBinding(this.a);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.d = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.e = textView;
        textView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.f = linearLayout;
        linearLayout.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.g = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[5];
        this.h = textView3;
        textView3.setTag(null);
        this.b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public final boolean c(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public final boolean d(ObservableArrayList<v1> observableArrayList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 4;
        }
        return true;
    }

    public void e(@Nullable HISTORYVIEWMODEL historyviewmodel) {
        this.c = historyviewmodel;
        synchronized (this) {
            this.i |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 */
    /* JADX WARN: Code duplicated, block: B:52:0x0095 */
    public void executeBindings() {
        long j2;
        boolean z;
        String str;
        b bVar;
        b bVar2;
        c cVar;
        ToolbarViewModel toolbarViewModel;
        int i;
        ObservableArrayList observableArrayList;
        long j3;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        HISTORYVIEWMODEL historyviewmodel = this.c;
        long j4 = 48;
        if ((55 & j2) != 0) {
            if ((j2 & 49) == 0) {
                str = null;
            } else {
                ObservableField observableField = historyviewmodel != null ? historyviewmodel.o : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j2 & 48) == 0 || historyviewmodel == null) {
                bVar = null;
                bVar2 = null;
                toolbarViewModel = null;
            } else {
                bVar2 = historyviewmodel.u;
                bVar = historyviewmodel.v;
                toolbarViewModel = historyviewmodel.m;
            }
            long j5 = j2 & 52;
            if (j5 != 0) {
                if (historyviewmodel != null) {
                    cVar = historyviewmodel.t;
                    observableArrayList = historyviewmodel.s;
                } else {
                    cVar = null;
                    observableArrayList = null;
                }
                updateRegistration(2, observableArrayList);
                boolean z2 = (observableArrayList != null ? observableArrayList.size() : 0) == 0;
                if (j5 != 0) {
                    j2 |= z2 ? 128L : 64L;
                }
                i = z2 ? 0 : 8;
                j3 = 50;
            } else {
                cVar = null;
                i = 0;
                j3 = 50;
                observableArrayList = null;
            }
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = historyviewmodel != null ? historyviewmodel.n : null;
                updateRegistration(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.get();
                } else {
                    z = false;
                }
            }
            j4 = 48;
        } else {
            z = false;
            str = null;
            bVar = null;
            bVar2 = null;
            cVar = null;
            toolbarViewModel = null;
            i = 0;
            observableArrayList = null;
        }
        if ((j4 & j2) != 0) {
            this.a.a(toolbarViewModel);
            a.b(this.g, bVar, false);
            a.b(this.h, bVar2, false);
        }
        if ((52 & j2) != 0) {
            this.e.setVisibility(i);
            me.tatarka.bindingcollectionadapter2.a.a(this.b, cVar, observableArrayList, null, null, null, null);
        }
        if ((50 & j2) != 0) {
            a.a(this.f, Boolean.valueOf(z));
        }
        if ((49 & j2) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
        if ((j2 & 32) != 0) {
            this.b.setItemAnimator(null);
            ViewAdapter.b(this.b, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        ViewDataBinding.executeBindingsOn(this.a);
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableBoolean) obj, i2);
        }
        if (i == 2) {
            return d((ObservableArrayList) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return a((ActionbarBackBinding) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.a.setLifecycleOwner(lifecycleOwner);
    }
}
