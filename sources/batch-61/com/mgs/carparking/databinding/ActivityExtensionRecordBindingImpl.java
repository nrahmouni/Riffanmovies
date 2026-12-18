package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.EXTENSIONRECORDVIEWMODEL;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import i9.l1;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import rj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ActivityExtensionRecordBindingImpl extends ActivityExtensionRecordBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j;

    @Nullable
    public static final SparseIntArray k;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final RecyclerView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final RelativeLayout g;

    @NonNull
    public final Button h;
    public long i;

    public ActivityExtensionRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.i != 0) {
                return true;
            }
            return ((ActivityExtensionRecordBinding) this).a.hasPendingBindings();
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 32L;
        }
        ((ActivityExtensionRecordBinding) this).a.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((EXTENSIONRECORDVIEWMODEL) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        j = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"actionbar_back"}, new int[]{5}, new int[]{R.layout.actionbar_back});
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(R.id.tv_empty, 6);
    }

    public ActivityExtensionRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ActionbarBackBinding) objArr[5], (TextView) objArr[6]);
        this.i = -1L;
        setContainedBinding(((ActivityExtensionRecordBinding) this).a);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[1];
        this.e = recyclerView;
        recyclerView.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f = textView;
        textView.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[3];
        this.g = relativeLayout;
        relativeLayout.setTag(null);
        Button button = (Button) objArr[4];
        this.h = button;
        button.setTag(null);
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

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    public final boolean d(ObservableArrayList<l1> observableArrayList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public void e(@Nullable EXTENSIONRECORDVIEWMODEL extensionrecordviewmodel) {
        ((ActivityExtensionRecordBinding) this).c = extensionrecordviewmodel;
        synchronized (this) {
            this.i |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f */
    public void executeBindings() {
        long j2;
        Boolean bool;
        Boolean bool2;
        b bVar;
        ToolbarViewModel toolbarViewModel;
        c cVar;
        ObservableList observableList;
        ObservableList observableList2;
        c cVar2;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        EXTENSIONRECORDVIEWMODEL extensionrecordviewmodel = ((ActivityExtensionRecordBinding) this).c;
        Boolean bool3 = null;
        if ((55 & j2) != 0) {
            if ((j2 & 49) != 0) {
                if (extensionrecordviewmodel != null) {
                    observableList2 = extensionrecordviewmodel.p;
                    cVar2 = extensionrecordviewmodel.q;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(0, observableList2);
            } else {
                observableList2 = null;
                cVar2 = null;
            }
            if ((j2 & 48) == 0 || extensionrecordviewmodel == null) {
                bVar = null;
                toolbarViewModel = null;
            } else {
                toolbarViewModel = ((ToolbarViewModel) extensionrecordviewmodel).m;
                bVar = extensionrecordviewmodel.r;
            }
            if ((j2 & 50) == 0) {
                bool2 = null;
            } else {
                ObservableField observableField = extensionrecordviewmodel != null ? extensionrecordviewmodel.n : null;
                updateRegistration(1, observableField);
                if (observableField != null) {
                    bool2 = (Boolean) observableField.get();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField2 = extensionrecordviewmodel != null ? extensionrecordviewmodel.o : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    bool3 = (Boolean) observableField2.get();
                }
            }
            observableList = observableList2;
            cVar = cVar2;
            bool = bool3;
        } else {
            bool = null;
            bool2 = null;
            bVar = null;
            toolbarViewModel = null;
            cVar = null;
            observableList = null;
        }
        if ((48 & j2) != 0) {
            ((ActivityExtensionRecordBinding) this).a.a(toolbarViewModel);
            a.b(this.h, bVar, false);
        }
        if ((32 & j2) != 0) {
            ViewAdapter.b(this.e, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.b());
        }
        if ((49 & j2) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.e, cVar, observableList, null, null, null, null);
        }
        if ((j2 & 52) != 0) {
            a.a(this.f, bool);
        }
        if ((j2 & 50) != 0) {
            a.a(this.g, bool2);
        }
        ViewDataBinding.executeBindingsOn(((ActivityExtensionRecordBinding) this).a);
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableArrayList) obj, i2);
        }
        if (i == 1) {
            return c((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return a((ActionbarBackBinding) obj, i2);
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        ((ActivityExtensionRecordBinding) this).a.setLifecycleOwner(lifecycleOwner);
    }
}
