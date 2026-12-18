package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
import androidx.viewpager.widget.ViewPager;
import com.esmoviecine.movie_es.R;
import com.google.android.material.tabs.TabLayout;
import com.mgs.carparking.model.DOWNLOADVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ActivityDownloadBindingImpl extends ActivityDownloadBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j;

    @Nullable
    public static final SparseIntArray k;

    @NonNull
    public final LinearLayout g;

    @NonNull
    public final RelativeLayout h;
    public long i;

    public ActivityDownloadBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.i != 0) {
                return true;
            }
            return ((ActivityDownloadBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 64L;
        }
        ((ActivityDownloadBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        f((DOWNLOADVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        j = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"actionbar_back"}, new int[]{4}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(R.id.tab_layout, 5);
        sparseIntArray.put(R.id.vp_content, 6);
    }

    public ActivityDownloadBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (ActionbarBackBinding) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (TabLayout) objArr[5], (ViewPager) objArr[6]);
        this.i = -1L;
        setContainedBinding(((ActivityDownloadBinding) this).a);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.g = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        this.h = relativeLayout;
        relativeLayout.setTag(null);
        ((ActivityDownloadBinding) this).b.setTag(null);
        ((ActivityDownloadBinding) this).c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 16;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    /* JADX WARN: Code duplicated, block: B:25:0x004e */
    /* JADX WARN: Code duplicated, block: B:39:0x007a */
    /* JADX WARN: Code duplicated, block: B:48:0x009a */
    public void executeBindings() {
        long j2;
        Boolean bool;
        String str;
        ToolbarViewModel toolbarViewModel;
        b bVar;
        String str2;
        Boolean bool2;
        b bVar2;
        Boolean bool3;
        Boolean bool4;
        ToolbarViewModel toolbarViewModel2;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        DOWNLOADVIEWMODEL downloadviewmodel = ((ActivityDownloadBinding) this).f;
        if ((123 & j2) != 0) {
            if ((j2 & 97) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField = downloadviewmodel != null ? downloadviewmodel.q : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool3 = (Boolean) observableField.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j2 & 98) == 0) {
                bool4 = null;
            } else {
                ObservableField observableField2 = downloadviewmodel != null ? downloadviewmodel.p : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    bool4 = (Boolean) observableField2.get();
                } else {
                    bool4 = null;
                }
            }
            if ((j2 & 96) == 0 || downloadviewmodel == null) {
                bVar = null;
                toolbarViewModel2 = null;
                bVar2 = null;
            } else {
                toolbarViewModel2 = ((ToolbarViewModel) downloadviewmodel).m;
                bVar2 = downloadviewmodel.v;
                bVar = downloadviewmodel.w;
            }
            if ((j2 & 104) == 0) {
                str2 = null;
            } else {
                ObservableField observableField3 = downloadviewmodel != null ? downloadviewmodel.n : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.get();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 112) == 0) {
                bool2 = bool3;
                bool = bool4;
                toolbarViewModel = toolbarViewModel2;
                str = null;
            } else {
                ObservableField observableField4 = downloadviewmodel != null ? downloadviewmodel.o : null;
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    bool2 = bool3;
                    str = (String) observableField4.get();
                    bool = bool4;
                    toolbarViewModel = toolbarViewModel2;
                } else {
                    bool2 = bool3;
                    bool = bool4;
                    toolbarViewModel = toolbarViewModel2;
                    str = null;
                }
            }
        } else {
            bool = null;
            str = null;
            toolbarViewModel = null;
            bVar = null;
            str2 = null;
            bool2 = null;
            bVar2 = null;
        }
        if ((j2 & 96) != 0) {
            ((ActivityDownloadBinding) this).a.a(toolbarViewModel);
            a.b(((ActivityDownloadBinding) this).b, bVar2, false);
            a.b(((ActivityDownloadBinding) this).c, bVar, false);
        }
        if ((104 & j2) != 0) {
            TextViewBindingAdapter.setText(((ActivityDownloadBinding) this).b, str2);
        }
        if ((98 & j2) != 0) {
            a.a(((ActivityDownloadBinding) this).b, bool);
        }
        if ((112 & j2) != 0) {
            TextViewBindingAdapter.setText(((ActivityDownloadBinding) this).c, str);
        }
        if ((j2 & 97) != 0) {
            a.a(((ActivityDownloadBinding) this).c, bool2);
        }
        ViewDataBinding.executeBindingsOn(((ActivityDownloadBinding) this).a);
    }

    public void f(@Nullable DOWNLOADVIEWMODEL downloadviewmodel) {
        ((ActivityDownloadBinding) this).f = downloadviewmodel;
        synchronized (this) {
            this.i |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableField) obj, i2);
        }
        if (i == 1) {
            return b((ObservableField) obj, i2);
        }
        if (i == 2) {
            return a((ActionbarBackBinding) obj, i2);
        }
        if (i == 3) {
            return d((ObservableField) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return e((ObservableField) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityDownloadBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
