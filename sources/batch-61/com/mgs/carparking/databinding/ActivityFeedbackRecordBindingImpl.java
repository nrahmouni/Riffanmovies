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
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.FEEDBACKRECORDVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import mj.e;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivityFeedbackRecordBindingImpl extends ActivityFeedbackRecordBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts l;

    @Nullable
    public static final SparseIntArray m;

    @NonNull
    public final RelativeLayout d;

    @NonNull
    public final LinearLayout e;

    @NonNull
    public final RecyclerView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final RelativeLayout h;

    @NonNull
    public final Button i;

    @NonNull
    public final ImageView j;
    public long k;

    public ActivityFeedbackRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, l, m));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.k != 0) {
                return true;
            }
            return ((ActivityFeedbackRecordBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.k = 64L;
        }
        ((ActivityFeedbackRecordBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        f((FEEDBACKRECORDVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        l = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"actionbar_back"}, new int[]{7}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(R.id.tv_empty, 8);
    }

    public ActivityFeedbackRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (ActionbarBackBinding) objArr[7], (TextView) objArr[8]);
        this.k = -1L;
        setContainedBinding(((ActivityFeedbackRecordBinding) this).a);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.d = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.e = linearLayout;
        linearLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[2];
        this.f = recyclerView;
        recyclerView.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.g = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[4];
        this.h = relativeLayout2;
        relativeLayout2.setTag(null);
        Button button = (Button) objArr[5];
        this.i = button;
        button.setTag(null);
        ImageView imageView = (ImageView) objArr[6];
        this.j = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ActionbarBackBinding actionbarBackBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 16;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 1;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 4;
        }
        return true;
    }

    public final boolean e(ObservableList<e> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.k |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    /* JADX WARN: Code duplicated, block: B:37:0x0076 */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 */
    public void executeBindings() {
        long j;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        ToolbarViewModel toolbarViewModel;
        b bVar;
        b bVar2;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        ToolbarViewModel toolbarViewModel2;
        synchronized (this) {
            j = this.k;
            this.k = 0L;
        }
        FEEDBACKRECORDVIEWMODEL feedbackrecordviewmodel = ((ActivityFeedbackRecordBinding) this).c;
        if ((111 & j) != 0) {
            if ((j & 97) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField = feedbackrecordviewmodel != null ? feedbackrecordviewmodel.p : null;
                updateRegistration(0, observableField);
                if (observableField != null) {
                    bool2 = (Boolean) observableField.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j & 98) != 0) {
                if (feedbackrecordviewmodel != null) {
                    observableList2 = feedbackrecordviewmodel.r;
                    cVar2 = feedbackrecordviewmodel.s;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(1, observableList2);
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            if ((j & 96) == 0 || feedbackrecordviewmodel == null) {
                bVar = null;
                bVar2 = null;
                toolbarViewModel2 = null;
            } else {
                toolbarViewModel2 = ((ToolbarViewModel) feedbackrecordviewmodel).m;
                bVar = feedbackrecordviewmodel.u;
                bVar2 = feedbackrecordviewmodel.t;
            }
            if ((j & 100) == 0) {
                bool3 = null;
            } else {
                ObservableField observableField2 = feedbackrecordviewmodel != null ? feedbackrecordviewmodel.n : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool3 = (Boolean) observableField2.get();
                } else {
                    bool3 = null;
                }
            }
            if ((j & 104) == 0) {
                observableList = observableList2;
                cVar = cVar2;
                toolbarViewModel = toolbarViewModel2;
                bool = null;
            } else {
                ObservableField observableField3 = feedbackrecordviewmodel != null ? feedbackrecordviewmodel.o : null;
                updateRegistration(3, observableField3);
                if (observableField3 != null) {
                    bool = (Boolean) observableField3.get();
                    observableList = observableList2;
                    cVar = cVar2;
                    toolbarViewModel = toolbarViewModel2;
                } else {
                    observableList = observableList2;
                    cVar = cVar2;
                    toolbarViewModel = toolbarViewModel2;
                    bool = null;
                }
            }
        } else {
            bool = null;
            bool2 = null;
            bool3 = null;
            toolbarViewModel = null;
            bVar = null;
            bVar2 = null;
            cVar = null;
            observableList = null;
        }
        if ((j & 96) != 0) {
            ((ActivityFeedbackRecordBinding) this).a.a(toolbarViewModel);
            a.b(this.i, bVar2, false);
            a.b(this.j, bVar, false);
        }
        if ((64 & j) != 0) {
            ViewAdapter.b(this.f, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((98 & j) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.f, cVar, observableList, null, null, null, null);
        }
        if ((104 & j) != 0) {
            a.a(this.g, bool);
        }
        if ((100 & j) != 0) {
            a.a(this.h, bool3);
        }
        if ((j & 97) != 0) {
            a.a(this.j, bool2);
        }
        ViewDataBinding.executeBindingsOn(((ActivityFeedbackRecordBinding) this).a);
    }

    public void f(@Nullable FEEDBACKRECORDVIEWMODEL feedbackrecordviewmodel) {
        ((ActivityFeedbackRecordBinding) this).c = feedbackrecordviewmodel;
        synchronized (this) {
            this.k |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((ObservableField) obj, i2);
        }
        if (i == 1) {
            return e((ObservableList) obj, i2);
        }
        if (i == 2) {
            return d((ObservableField) obj, i2);
        }
        if (i == 3) {
            return b((ObservableField) obj, i2);
        }
        if (i != 4) {
            return false;
        }
        return a((ActionbarBackBinding) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityFeedbackRecordBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
