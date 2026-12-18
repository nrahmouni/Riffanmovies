package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
import com.mgs.carparking.model.EXTENSIONSHAREVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import com.ruffian.library.widget.RConstraintLayout;
import com.ruffian.library.widget.RTextView;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class ActivityExtensionShareBindingImpl extends ActivityExtensionShareBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts k;

    @Nullable
    public static final SparseIntArray l;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final TextView i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17j;

    public ActivityExtensionShareBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, k, l));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f17j != 0) {
                return true;
            }
            return ((ActivityExtensionShareBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.f17j = 32L;
        }
        ((ActivityExtensionShareBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((EXTENSIONSHAREVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        k = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{5}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(R.id.cl_code, 6);
        sparseIntArray.put(R.id.ll_add, 7);
    }

    public ActivityExtensionShareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[5], (RConstraintLayout) objArr[6], (ImageView) objArr[2], (LinearLayout) objArr[7], (TextView) objArr[1], (RTextView) objArr[4]);
        this.f17j = -1L;
        setContainedBinding(((ActivityExtensionShareBinding) this).a);
        ((ActivityExtensionShareBinding) this).c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.h = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.i = textView;
        textView.setTag(null);
        ((ActivityExtensionShareBinding) this).e.setTag(null);
        ((ActivityExtensionShareBinding) this).f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f17j |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f17j |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f17j |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.f17j |= 8;
        }
        return true;
    }

    public void e(@Nullable EXTENSIONSHAREVIEWMODEL extensionshareviewmodel) {
        ((ActivityExtensionShareBinding) this).g = extensionshareviewmodel;
        synchronized (this) {
            this.f17j |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 */
    public void executeBindings() {
        long j2;
        String str;
        b bVar;
        String str2;
        long j3;
        ToolbarViewModel toolbarViewModel;
        String str3;
        synchronized (this) {
            j2 = this.f17j;
            this.f17j = 0L;
        }
        EXTENSIONSHAREVIEWMODEL extensionshareviewmodel = ((ActivityExtensionShareBinding) this).g;
        String str4 = null;
        if ((59 & j2) != 0) {
            if ((j2 & 48) == 0 || extensionshareviewmodel == null) {
                bVar = null;
                toolbarViewModel = null;
            } else {
                bVar = extensionshareviewmodel.t;
                toolbarViewModel = ((ToolbarViewModel) extensionshareviewmodel).m;
            }
            if ((j2 & 49) == 0) {
                str3 = null;
            } else {
                ObservableField observableField = extensionshareviewmodel != null ? extensionshareviewmodel.r : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.get();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = extensionshareviewmodel != null ? extensionshareviewmodel.q : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.get();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 56) != 0) {
                ObservableField observableField3 = extensionshareviewmodel != null ? extensionshareviewmodel.p : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.get();
                }
            }
            str = str4;
            j3 = 48;
        } else {
            str = null;
            bVar = null;
            str2 = null;
            j3 = 48;
            toolbarViewModel = null;
            str3 = null;
        }
        if ((j2 & j3) != 0) {
            ((ActivityExtensionShareBinding) this).a.a(toolbarViewModel);
            a.b(((ActivityExtensionShareBinding) this).f, bVar, false);
        }
        if ((j2 & 56) != 0) {
            qj.a.a(((ActivityExtensionShareBinding) this).c, str, 0);
        }
        if ((j2 & 50) != 0) {
            TextViewBindingAdapter.setText(this.i, str2);
        }
        if ((j2 & 49) != 0) {
            TextViewBindingAdapter.setText(((ActivityExtensionShareBinding) this).e, str3);
        }
        ViewDataBinding.executeBindingsOn(((ActivityExtensionShareBinding) this).a);
    }

    public boolean onFieldChange(int i, Object obj, int i3) {
        if (i == 0) {
            return c((ObservableField) obj, i3);
        }
        if (i == 1) {
            return b((ObservableField) obj, i3);
        }
        if (i == 2) {
            return a((ActionbarBackBinding) obj, i3);
        }
        if (i != 3) {
            return false;
        }
        return d((ObservableField) obj, i3);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityExtensionShareBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
