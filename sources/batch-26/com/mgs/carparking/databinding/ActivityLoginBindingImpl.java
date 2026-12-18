package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.LOGINVIEWMODEL;
import com.mgs.carparking.widgets.ClearableEditText;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ActivityLoginBindingImpl extends ActivityLoginBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts o = null;

    @Nullable
    public static final SparseIntArray p;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final ImageView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;
    public InverseBindingListener l;
    public InverseBindingListener m;
    public long n;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(((ActivityLoginBinding) ActivityLoginBindingImpl.this).b);
            LOGINVIEWMODEL loginviewmodel = ((ActivityLoginBinding) ActivityLoginBindingImpl.this).g;
            if (loginviewmodel != null) {
                ObservableField observableField = loginviewmodel.f;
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
            String textString = TextViewBindingAdapter.getTextString(((ActivityLoginBinding) ActivityLoginBindingImpl.this).c);
            LOGINVIEWMODEL loginviewmodel = ((ActivityLoginBinding) ActivityLoginBindingImpl.this).g;
            if (loginviewmodel != null) {
                ObservableField observableField = loginviewmodel.e;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    public ActivityLoginBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, o, p));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.n = 8L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        c((LOGINVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(R.id.iv_top, 9);
    }

    public ActivityLoginBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[5], (EditText) objArr[3], (ClearableEditText) objArr[2], (ImageView) objArr[4], (ImageView) objArr[9], (TextView) objArr[8]);
        this.l = new a();
        this.m = new b();
        this.n = -1L;
        ((ActivityLoginBinding) this).a.setTag(null);
        ((ActivityLoginBinding) this).b.setTag(null);
        ((ActivityLoginBinding) this).c.setTag(null);
        ((ActivityLoginBinding) this).d.setTag(null);
        ((ActivityLoginBinding) this).f.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.h = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.i = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.j = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.k = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.n |= 1;
        }
        return true;
    }

    public void c(@Nullable LOGINVIEWMODEL loginviewmodel) {
        ((ActivityLoginBinding) this).g = loginviewmodel;
        synchronized (this) {
            this.n |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 */
    public void executeBindings() {
        long j;
        long j2;
        String str;
        oj.b bVar;
        oj.b bVar2;
        String str2;
        oj.b bVar3;
        oj.b bVar4;
        oj.b bVar5;
        oj.b bVar6;
        synchronized (this) {
            j = this.n;
            this.n = 0L;
        }
        LOGINVIEWMODEL loginviewmodel = ((ActivityLoginBinding) this).g;
        if ((15 & j) != 0) {
            if ((j & 12) == 0 || loginviewmodel == null) {
                bVar = null;
                bVar2 = null;
                bVar3 = null;
                bVar4 = null;
                bVar5 = null;
                bVar6 = null;
            } else {
                bVar = loginviewmodel.i;
                bVar6 = loginviewmodel.m;
                bVar5 = loginviewmodel.h;
                bVar3 = loginviewmodel.k;
                bVar4 = loginviewmodel.l;
                bVar2 = loginviewmodel.j;
            }
            if ((j & 13) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = loginviewmodel != null ? loginviewmodel.e : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 14) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = loginviewmodel != null ? loginviewmodel.f : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
            j2 = 12;
        } else {
            j2 = 12;
            str = null;
            bVar = null;
            bVar2 = null;
            str2 = null;
            bVar3 = null;
            bVar4 = null;
            bVar5 = null;
            bVar6 = null;
        }
        if ((j2 & j) != 0) {
            rj.a.b(((ActivityLoginBinding) this).a, bVar4, false);
            rj.a.b(((ActivityLoginBinding) this).d, bVar5, false);
            rj.a.b(((ActivityLoginBinding) this).f, bVar6, false);
            rj.a.b(this.i, bVar, false);
            rj.a.b(this.j, bVar2, false);
            rj.a.b(this.k, bVar3, false);
        }
        if ((14 & j) != 0) {
            TextViewBindingAdapter.setText(((ActivityLoginBinding) this).b, str);
        }
        if ((8 & j) != 0) {
            TextViewBindingAdapter.setTextWatcher(((ActivityLoginBinding) this).b, null, null, null, this.l);
            TextViewBindingAdapter.setTextWatcher(((ActivityLoginBinding) this).c, null, null, null, this.m);
        }
        if ((j & 13) != 0) {
            TextViewBindingAdapter.setText(((ActivityLoginBinding) this).c, str2);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return a((ObservableField) obj, i2);
    }
}
