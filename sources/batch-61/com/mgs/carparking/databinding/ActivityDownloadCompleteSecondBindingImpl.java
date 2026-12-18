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
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.DOWNLOADCOMPLETESECONDVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import i9.f1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivityDownloadCompleteSecondBindingImpl extends ActivityDownloadCompleteSecondBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j;

    @Nullable
    public static final SparseIntArray k;

    @NonNull
    public final RelativeLayout c;

    @NonNull
    public final RecyclerView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;
    public long i;

    public ActivityDownloadCompleteSecondBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.i != 0) {
                return true;
            }
            return ((ActivityDownloadCompleteSecondBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 32L;
        }
        ((ActivityDownloadCompleteSecondBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((DOWNLOADCOMPLETESECONDVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        j = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{6}, new int[]{R.layout.actionbar_back});
        k = null;
    }

    public ActivityDownloadCompleteSecondBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[6]);
        this.i = -1L;
        setContainedBinding(((ActivityDownloadCompleteSecondBinding) this).a);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.c = relativeLayout;
        relativeLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[1];
        this.d = recyclerView;
        recyclerView.setTag(null);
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
            this.i |= 8;
        }
        return true;
    }

    public final boolean d(ObservableArrayList<f1> observableArrayList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public void e(@Nullable DOWNLOADCOMPLETESECONDVIEWMODEL downloadcompletesecondviewmodel) {
        ((ActivityDownloadCompleteSecondBinding) this).b = downloadcompletesecondviewmodel;
        synchronized (this) {
            this.i |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    /* JADX WARN: Code duplicated, block: B:51:0x0096 */
    public void executeBindings() {
        long j2;
        long j3;
        boolean z;
        b bVar;
        int i;
        String str;
        b bVar2;
        ToolbarViewModel toolbarViewModel;
        c cVar;
        ObservableArrayList observableArrayList;
        String str2;
        ToolbarViewModel toolbarViewModel2;
        b bVar3;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        DOWNLOADCOMPLETESECONDVIEWMODEL downloadcompletesecondviewmodel = ((ActivityDownloadCompleteSecondBinding) this).b;
        if ((59 & j2) != 0) {
            if ((j2 & 49) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = downloadcompletesecondviewmodel != null ? downloadcompletesecondviewmodel.p : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.get();
                } else {
                    str2 = null;
                }
            }
            long j4 = j2 & 50;
            if (j4 != 0) {
                if (downloadcompletesecondviewmodel != null) {
                    observableArrayList = downloadcompletesecondviewmodel.q;
                    cVar = downloadcompletesecondviewmodel.r;
                } else {
                    observableArrayList = null;
                    cVar = null;
                }
                updateRegistration(1, observableArrayList);
                boolean z2 = (observableArrayList != null ? observableArrayList.size() : 0) == 0;
                if (j4 != 0) {
                    j2 |= z2 ? 128L : 64L;
                }
                i = z2 ? 0 : 8;
            } else {
                i = 0;
                observableArrayList = null;
                cVar = null;
            }
            if ((j2 & 48) == 0 || downloadcompletesecondviewmodel == null) {
                toolbarViewModel2 = null;
                bVar2 = null;
                bVar3 = null;
            } else {
                toolbarViewModel2 = ((ToolbarViewModel) downloadcompletesecondviewmodel).m;
                bVar3 = downloadcompletesecondviewmodel.s;
                bVar2 = downloadcompletesecondviewmodel.t;
            }
            if ((j2 & 56) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = downloadcompletesecondviewmodel != null ? downloadcompletesecondviewmodel.n : null;
                updateRegistration(3, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.get();
                } else {
                    z = false;
                }
            }
            j3 = 48;
            ToolbarViewModel toolbarViewModel3 = toolbarViewModel2;
            str = str2;
            bVar = bVar3;
            toolbarViewModel = toolbarViewModel3;
        } else {
            j3 = 48;
            z = false;
            bVar = null;
            i = 0;
            str = null;
            bVar2 = null;
            toolbarViewModel = null;
            cVar = null;
            observableArrayList = null;
        }
        if ((j3 & j2) != 0) {
            ((ActivityDownloadCompleteSecondBinding) this).a.a(toolbarViewModel);
            a.b(this.g, bVar2, false);
            a.b(this.h, bVar, false);
        }
        if ((32 & j2) != 0) {
            ViewAdapter.b(this.d, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((50 & j2) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.d, cVar, observableArrayList, null, null, null, null);
            this.e.setVisibility(i);
        }
        if ((j2 & 56) != 0) {
            a.a(this.f, Boolean.valueOf(z));
        }
        if ((j2 & 49) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
        ViewDataBinding.executeBindingsOn(((ActivityDownloadCompleteSecondBinding) this).a);
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return b((ObservableField) obj, i2);
        }
        if (i == 1) {
            return d((ObservableArrayList) obj, i2);
        }
        if (i == 2) {
            return a((ActionbarBackBinding) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return c((ObservableBoolean) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityDownloadCompleteSecondBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
