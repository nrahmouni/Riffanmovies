package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class ActionbarBackBindingImpl extends ActionbarBackBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k = null;

    @Nullable
    public static final SparseIntArray l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16j;

    public ActionbarBackBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f16j != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f16j = 128L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (6 != i) {
            return false;
        }
        a((ToolbarViewModel) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(R.id.iv_actionbar_back, 7);
    }

    public ActionbarBackBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[7], (ImageView) objArr[6], (RelativeLayout) objArr[0], (LinearLayout) objArr[1], (RelativeLayout) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[3]);
        this.f16j = -1L;
        ((ActionbarBackBinding) this).b.setTag(null);
        ((ActionbarBackBinding) this).c.setTag(null);
        ((ActionbarBackBinding) this).d.setTag(null);
        ((ActionbarBackBinding) this).e.setTag(null);
        ((ActionbarBackBinding) this).f.setTag(null);
        ((ActionbarBackBinding) this).g.setTag(null);
        ((ActionbarBackBinding) this).h.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void a(@Nullable ToolbarViewModel toolbarViewModel) {
        ((ActionbarBackBinding) this).i = toolbarViewModel;
        synchronized (this) {
            this.f16j |= 64;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    public final boolean b(ObservableField<Drawable> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 16;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 4;
        }
        return true;
    }

    public final boolean e(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 */
    /* JADX WARN: Code duplicated, block: B:48:0x008d */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1 */
    public void executeBindings() {
        long j2;
        b bVar;
        String str;
        String str2;
        int i;
        String str3;
        int i3;
        Drawable drawable;
        b bVar2;
        Drawable drawable2;
        synchronized (this) {
            j2 = this.f16j;
            this.f16j = 0L;
        }
        ToolbarViewModel toolbarViewModel = ((ActionbarBackBinding) this).i;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str = null;
            } else {
                ObservableField observableField = toolbarViewModel != null ? toolbarViewModel.g : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.get();
                } else {
                    str = null;
                }
            }
            long j3 = j2 & 194;
            if (j3 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean = toolbarViewModel != null ? toolbarViewModel.i : null;
                updateRegistration(1, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.get() : false;
                if (j3 != 0) {
                    j2 |= z ? 2048L : 1024L;
                }
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            if ((j2 & 192) == 0 || toolbarViewModel == null) {
                bVar = null;
                bVar2 = null;
            } else {
                bVar = toolbarViewModel.l;
                bVar2 = toolbarViewModel.k;
            }
            if ((j2 & 196) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = toolbarViewModel != null ? toolbarViewModel.f : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.get();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 200) == 0) {
                drawable2 = null;
            } else {
                ObservableField observableField3 = toolbarViewModel != null ? toolbarViewModel.j : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    drawable2 = (Drawable) observableField3.get();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 208) == 0) {
                str2 = null;
            } else {
                ObservableField observableField4 = toolbarViewModel != null ? toolbarViewModel.e : null;
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.get();
                } else {
                    str2 = null;
                }
            }
            long j4 = j2 & 224;
            if (j4 != 0) {
                ObservableBoolean observableBoolean2 = toolbarViewModel != null ? toolbarViewModel.h : null;
                updateRegistration(5, observableBoolean2);
                boolean z2 = observableBoolean2 != null ? observableBoolean2.get() : false;
                if (j4 != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                i = z2 ? 0 : 8;
            } else {
                i = 0;
            }
            drawable = drawable2;
        } else {
            bVar = null;
            str = null;
            str2 = null;
            i = 0;
            str3 = null;
            i3 = 0;
            drawable = null;
            bVar2 = null;
        }
        if ((j2 & 200) != 0) {
            ImageViewBindingAdapter.setImageDrawable(((ActionbarBackBinding) this).b, drawable);
        }
        if ((j2 & 194) != 0) {
            ((ActionbarBackBinding) this).c.setVisibility(i3);
        }
        if ((192 & j2) != 0) {
            a.b(((ActionbarBackBinding) this).d, bVar2, false);
            a.b(((ActionbarBackBinding) this).e, bVar, false);
        }
        if ((224 & j2) != 0) {
            ((ActionbarBackBinding) this).e.setVisibility(i);
        }
        if ((j2 & 193) != 0) {
            TextViewBindingAdapter.setText(((ActionbarBackBinding) this).f, str);
        }
        if ((208 & j2) != 0) {
            TextViewBindingAdapter.setText(((ActionbarBackBinding) this).g, str2);
        }
        if ((j2 & 196) != 0) {
            TextViewBindingAdapter.setText(((ActionbarBackBinding) this).h, str3);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 1;
        }
        return true;
    }

    public final boolean g(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f16j |= 2;
        }
        return true;
    }

    public boolean onFieldChange(int i, Object obj, int i3) {
        if (i == 0) {
            return f((ObservableField) obj, i3);
        }
        if (i == 1) {
            return g((ObservableBoolean) obj, i3);
        }
        if (i == 2) {
            return d((ObservableField) obj, i3);
        }
        if (i == 3) {
            return b((ObservableField) obj, i3);
        }
        if (i == 4) {
            return c((ObservableField) obj, i3);
        }
        if (i != 5) {
            return false;
        }
        return e((ObservableBoolean) obj, i3);
    }
}
