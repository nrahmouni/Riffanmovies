package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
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
import androidx.lifecycle.LifecycleOwner;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.SETTINGVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ActivitySettingBindingImpl extends ActivitySettingBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts r;

    @Nullable
    public static final SparseIntArray s;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final RelativeLayout j;

    @NonNull
    public final TextView k;

    @NonNull
    public final RelativeLayout l;

    @NonNull
    public final TextView m;

    @NonNull
    public final RelativeLayout n;

    @NonNull
    public final RelativeLayout o;

    @NonNull
    public final RelativeLayout p;
    public long q;

    public ActivitySettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, r, s));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.q != 0) {
                return true;
            }
            return ((ActivitySettingBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.q = 32L;
        }
        ((ActivitySettingBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((SETTINGVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(15);
        r = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"actionbar_back"}, new int[]{10}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.iv_right, 11);
        sparseIntArray.put(R.id.iv_right1, 12);
        sparseIntArray.put(R.id.iv_right5, 13);
        sparseIntArray.put(R.id.iv_right2, 14);
    }

    public ActivitySettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[10], (Button) objArr[9], (ImageView) objArr[11], (ImageView) objArr[12], (ImageView) objArr[14], (ImageView) objArr[13]);
        this.q = -1L;
        setContainedBinding(((ActivitySettingBinding) this).a);
        ((ActivitySettingBinding) this).b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.h = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.i = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.j = relativeLayout2;
        relativeLayout2.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.k = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.l = relativeLayout3;
        relativeLayout3.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.m = textView2;
        textView2.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[6];
        this.n = relativeLayout4;
        relativeLayout4.setTag(null);
        RelativeLayout relativeLayout5 = (RelativeLayout) objArr[7];
        this.o = relativeLayout5;
        relativeLayout5.setTag(null);
        RelativeLayout relativeLayout6 = (RelativeLayout) objArr[8];
        this.p = relativeLayout6;
        relativeLayout6.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 1;
        }
        return true;
    }

    public void e(@Nullable SETTINGVIEWMODEL settingviewmodel) {
        ((ActivitySettingBinding) this).g = settingviewmodel;
        synchronized (this) {
            this.q |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035 */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 */
    public void executeBindings() {
        long j;
        long j2;
        Boolean bool;
        String str;
        String str2;
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        b bVar5;
        ToolbarViewModel toolbarViewModel;
        b bVar6;
        synchronized (this) {
            j = this.q;
            this.q = 0L;
        }
        SETTINGVIEWMODEL settingviewmodel = ((ActivitySettingBinding) this).g;
        Boolean bool2 = null;
        if ((55 & j) != 0) {
            if ((j & 49) == 0) {
                str = null;
            } else {
                ObservableField observableField = settingviewmodel != null ? settingviewmodel.n : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            if ((j & 48) == 0 || settingviewmodel == null) {
                bVar = null;
                bVar2 = null;
                bVar3 = null;
                bVar4 = null;
                bVar5 = null;
                toolbarViewModel = null;
                bVar6 = null;
            } else {
                bVar3 = settingviewmodel.y;
                bVar4 = settingviewmodel.x;
                bVar6 = settingviewmodel.v;
                bVar5 = settingviewmodel.w;
                toolbarViewModel = ((ToolbarViewModel) settingviewmodel).m;
                bVar = settingviewmodel.u;
                bVar2 = settingviewmodel.z;
            }
            if ((j & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = settingviewmodel != null ? settingviewmodel.q : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 52) != 0) {
                ObservableField observableField3 = settingviewmodel != null ? settingviewmodel.t : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    bool2 = (Boolean) observableField3.get();
                }
            }
            bool = bool2;
            j2 = 48;
        } else {
            j2 = 48;
            bool = null;
            str = null;
            str2 = null;
            bVar = null;
            bVar2 = null;
            bVar3 = null;
            bVar4 = null;
            bVar5 = null;
            toolbarViewModel = null;
            bVar6 = null;
        }
        if ((j & j2) != 0) {
            ((ActivitySettingBinding) this).a.a(toolbarViewModel);
            a.b(((ActivitySettingBinding) this).b, bVar4, false);
            a.b(this.j, bVar6, false);
            a.b(this.l, bVar, false);
            a.b(this.n, bVar2, false);
            a.b(this.o, bVar3, false);
            a.b(this.p, bVar5, false);
        }
        if ((52 & j) != 0) {
            a.a(((ActivitySettingBinding) this).b, bool);
        }
        if ((49 & j) != 0) {
            TextViewBindingAdapter.setText(this.k, str);
        }
        if ((j & 50) != 0) {
            TextViewBindingAdapter.setText(this.m, str2);
        }
        ViewDataBinding.executeBindingsOn(((ActivitySettingBinding) this).a);
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableField) obj, i2);
        }
        if (i == 1) {
            return b((ObservableField) obj, i2);
        }
        if (i == 2) {
            return c((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return a((ActionbarBackBinding) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivitySettingBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
