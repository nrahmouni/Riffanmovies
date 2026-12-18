package com.mgs.carparking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.model.HISTORYVIEWMODEL;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import i9.v1;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemMineHistoryBindingImpl extends ItemMineHistoryBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts j = null;

    @Nullable
    public static final SparseIntArray k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f60d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CheckBox f61e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;
    public InverseBindingListener h;
    public long i;

    public class a implements InverseBindingListener {
        public a() {
        }

        public void onChange() {
            boolean zIsChecked = ItemMineHistoryBindingImpl.this.f61e.isChecked();
            v1 v1Var = ((ItemMineHistoryBinding) ItemMineHistoryBindingImpl.this).c;
            if (v1Var != null) {
                ObservableField observableField = v1Var.d;
                if (observableField != null) {
                    observableField.set(Boolean.valueOf(zIsChecked));
                }
            }
        }
    }

    public ItemMineHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, j, k));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.i != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.i = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        f((v1) obj);
        return true;
    }

    public ItemMineHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (RoundedImageView) objArr[3], (RelativeLayout) objArr[1]);
        this.h = new a();
        this.i = -1L;
        ((ItemMineHistoryBinding) this).a.setTag(null);
        ((ItemMineHistoryBinding) this).b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f60d = relativeLayout;
        relativeLayout.setTag(null);
        CheckBox checkBox = (CheckBox) objArr[2];
        this.f61e = checkBox;
        checkBox.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.f = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.g = textView2;
        textView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 4;
        }
        return true;
    }

    public final boolean c(VideoLookHistoryEntry videoLookHistoryEntry, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 1;
        }
        return true;
    }

    public final boolean d(ObservableBoolean observableBoolean, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.i |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004a */
    /* JADX WARN: Code duplicated, block: B:37:0x0065 */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 */
    public void executeBindings() {
        long j2;
        String str;
        int i;
        b bVar;
        String coverUrl;
        boolean zSafeUnbox;
        String name;
        b bVar2;
        synchronized (this) {
            j2 = this.i;
            this.i = 0L;
        }
        v1 v1Var = ((ItemMineHistoryBinding) this).c;
        if ((63 & j2) != 0) {
            long j4 = j2 & 56;
            if (j4 == 0) {
                i = 0;
            } else {
                HISTORYVIEWMODEL historyviewmodel = v1Var != null ? v1Var.e : null;
                ObservableBoolean observableBoolean = historyviewmodel != null ? historyviewmodel.n : null;
                updateRegistration(3, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.get() : false;
                if (j4 != 0) {
                    j2 |= z ? 128L : 64L;
                }
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j2 & 49) == 0) {
                coverUrl = null;
                name = null;
            } else {
                VideoLookHistoryEntry videoLookHistoryEntry = v1Var != null ? v1Var.b : null;
                updateRegistration(0, videoLookHistoryEntry);
                if (videoLookHistoryEntry != null) {
                    name = videoLookHistoryEntry.getName();
                    coverUrl = videoLookHistoryEntry.getCoverUrl();
                } else {
                    coverUrl = null;
                    name = null;
                }
            }
            if ((j2 & 48) == 0 || v1Var == null) {
                bVar = null;
                bVar2 = null;
            } else {
                bVar2 = v1Var.f;
                bVar = v1Var.g;
            }
            if ((j2 & 50) != 0) {
                ObservableField observableField = v1Var != null ? v1Var.d : null;
                updateRegistration(1, observableField);
                zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j2 & 52) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = v1Var != null ? v1Var.c : null;
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
        } else {
            str = null;
            i = 0;
            bVar = null;
            coverUrl = null;
            zSafeUnbox = false;
            name = null;
            bVar2 = null;
        }
        if ((49 & j2) != 0) {
            qj.a.a(((ItemMineHistoryBinding) this).a, coverUrl, R.drawable.ic_video_default);
            TextViewBindingAdapter.setText(this.f, name);
        }
        if ((56 & j2) != 0) {
            ((ItemMineHistoryBinding) this).b.setVisibility(i);
        }
        if ((j2 & 48) != 0) {
            rj.a.b(((ItemMineHistoryBinding) this).b, bVar2, false);
            rj.a.b(this.f60d, bVar, false);
        }
        if ((50 & j2) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f61e, zSafeUnbox);
        }
        if ((32 & j2) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.f61e, null, this.h);
        }
        if ((j2 & 52) != 0) {
            TextViewBindingAdapter.setText(this.g, str);
        }
    }

    public void f(@Nullable v1 v1Var) {
        ((ItemMineHistoryBinding) this).c = v1Var;
        synchronized (this) {
            this.i |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return c((VideoLookHistoryEntry) obj, i2);
        }
        if (i == 1) {
            return e((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((ObservableBoolean) obj, i2);
    }
}
