package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.REGISTERVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import com.mgs.carparking.widgets.ClearableEditText;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ActivityRegisterBindingImpl extends ActivityRegisterBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts o;

    @Nullable
    public static final SparseIntArray p;

    @NonNull
    public final LinearLayout i;

    @NonNull
    public final TextView j;
    public InverseBindingListener k;
    public InverseBindingListener l;
    public InverseBindingListener m;
    public long n;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).c);
            REGISTERVIEWMODEL registerviewmodel = ((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).h;
            if (registerviewmodel != null) {
                ObservableField observableField = registerviewmodel.q;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    public class b implements InverseBindingListener {
        public b() {
        }

        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).d);
            REGISTERVIEWMODEL registerviewmodel = ((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).h;
            if (registerviewmodel != null) {
                ObservableField observableField = registerviewmodel.r;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    public class c implements InverseBindingListener {
        public c() {
        }

        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).e);
            REGISTERVIEWMODEL registerviewmodel = ((ActivityRegisterBinding) ActivityRegisterBindingImpl.this).h;
            if (registerviewmodel != null) {
                ObservableField observableField = registerviewmodel.p;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    public ActivityRegisterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, o, p));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.n != 0) {
                return true;
            }
            return ((ActivityRegisterBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.n = 32L;
        }
        ((ActivityRegisterBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((REGISTERVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        o = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{8}, new int[]{R.layout.actionbar_back});
        p = null;
    }

    public ActivityRegisterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[8], (Button) objArr[6], (EditText) objArr[2], (EditText) objArr[4], (ClearableEditText) objArr[1], (ImageView) objArr[3], (ImageView) objArr[5]);
        this.k = new a();
        this.l = new b();
        this.m = new c();
        this.n = -1L;
        setContainedBinding(((ActivityRegisterBinding) this).a);
        ((ActivityRegisterBinding) this).b.setTag(null);
        ((ActivityRegisterBinding) this).c.setTag(null);
        ((ActivityRegisterBinding) this).d.setTag(null);
        ((ActivityRegisterBinding) this).e.setTag(null);
        ((ActivityRegisterBinding) this).f.setTag(null);
        ((ActivityRegisterBinding) this).g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.i = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.j = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 2;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 1;
        }
        return true;
    }

    public void e(@Nullable REGISTERVIEWMODEL registerviewmodel) {
        ((ActivityRegisterBinding) this).h = registerviewmodel;
        synchronized (this) {
            this.n |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 */
    public void executeBindings() {
        long j;
        long j2;
        String str;
        oj.b bVar;
        String str2;
        String str3;
        ToolbarViewModel toolbarViewModel;
        oj.b bVar2;
        oj.b bVar3;
        oj.b bVar4;
        synchronized (this) {
            j = this.n;
            this.n = 0L;
        }
        REGISTERVIEWMODEL registerviewmodel = ((ActivityRegisterBinding) this).h;
        if ((59 & j) != 0) {
            if ((j & 48) == 0 || registerviewmodel == null) {
                bVar = null;
                toolbarViewModel = null;
                bVar2 = null;
                bVar3 = null;
                bVar4 = null;
            } else {
                bVar = registerviewmodel.u;
                bVar2 = registerviewmodel.t;
                toolbarViewModel = ((ToolbarViewModel) registerviewmodel).m;
                bVar3 = registerviewmodel.w;
                bVar4 = registerviewmodel.v;
            }
            if ((j & 49) == 0) {
                str3 = null;
            } else {
                ObservableField observableField = registerviewmodel != null ? registerviewmodel.p : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = registerviewmodel != null ? registerviewmodel.r : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 56) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = registerviewmodel != null ? registerviewmodel.q : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.get();
                } else {
                    str = null;
                }
            }
            j2 = 48;
        } else {
            j2 = 48;
            str = null;
            bVar = null;
            str2 = null;
            str3 = null;
            toolbarViewModel = null;
            bVar2 = null;
            bVar3 = null;
            bVar4 = null;
        }
        if ((j & j2) != 0) {
            ((ActivityRegisterBinding) this).a.a(toolbarViewModel);
            rj.a.b(((ActivityRegisterBinding) this).b, bVar4, false);
            rj.a.b(((ActivityRegisterBinding) this).f, bVar2, false);
            rj.a.b(((ActivityRegisterBinding) this).g, bVar, false);
            rj.a.b(this.j, bVar3, false);
        }
        if ((56 & j) != 0) {
            TextViewBindingAdapter.setText(((ActivityRegisterBinding) this).c, str);
        }
        if ((32 & j) != 0) {
            TextViewBindingAdapter.setTextWatcher(((ActivityRegisterBinding) this).c, null, null, null, this.k);
            TextViewBindingAdapter.setTextWatcher(((ActivityRegisterBinding) this).d, null, null, null, this.l);
            TextViewBindingAdapter.setTextWatcher(((ActivityRegisterBinding) this).e, null, null, null, this.m);
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(((ActivityRegisterBinding) this).d, str2);
        }
        if ((j & 49) != 0) {
            TextViewBindingAdapter.setText(((ActivityRegisterBinding) this).e, str3);
        }
        ViewDataBinding.executeBindingsOn(((ActivityRegisterBinding) this).a);
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableField) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i == 2) {
            return a((ActionbarBackBinding) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return b((ObservableField) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityRegisterBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
