package com.mgs.carparking.databinding;

import aa.f;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.ruffian.library.widget.RTextView;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ItemRankContentMultipleNextBindingImpl extends ItemRankContentMultipleNextBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts i = null;

    @Nullable
    public static final SparseIntArray j = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f62d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RTextView f63e;

    @NonNull
    public final RTextView f;

    @NonNull
    public final TextView g;
    public long h;

    public ItemRankContentMultipleNextBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, i, j));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.h != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.h = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i2, @Nullable Object obj) {
        if (7 != i2) {
            return false;
        }
        e((f) obj);
        return true;
    }

    public ItemRankContentMultipleNextBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (RoundedImageView) objArr[1], (TextView) objArr[5]);
        this.h = -1L;
        ((ItemRankContentMultipleNextBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f62d = linearLayout;
        linearLayout.setTag(null);
        RTextView rTextView = (RTextView) objArr[2];
        this.f63e = rTextView;
        rTextView.setTag(null);
        RTextView rTextView2 = (RTextView) objArr[3];
        this.f = rTextView2;
        rTextView2.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.g = textView;
        textView.setTag(null);
        ((ItemRankContentMultipleNextBinding) this).b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 8;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i2) {
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.h |= 1;
        }
        return true;
    }

    public void e(@Nullable f fVar) {
        ((ItemRankContentMultipleNextBinding) this).c = fVar;
        synchronized (this) {
            this.h |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a */
    /* JADX WARN: Code duplicated, block: B:35:0x0064 */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc */
    public void executeBindings() {
        long j2;
        int i2;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        b bVar;
        String str5;
        String str6;
        String vod_pic;
        String vod_name;
        String str7;
        RecommandVideosEntity recommandVideosEntity;
        int type_pid;
        synchronized (this) {
            j2 = this.h;
            this.h = 0L;
        }
        f fVar = ((ItemRankContentMultipleNextBinding) this).c;
        if ((63 & j2) != 0) {
            long j4 = j2 & 49;
            if (j4 == 0) {
                i2 = 0;
            } else {
                ObservableField observableField = fVar != null ? fVar.q : null;
                updateRegistration(0, observableField);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField != null ? (Boolean) observableField.get() : null);
                if (j4 != 0) {
                    j2 |= zSafeUnbox ? 128L : 64L;
                }
                if (zSafeUnbox) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            z = true;
            if ((j2 & 50) == 0) {
                str6 = null;
            } else {
                ObservableField observableField2 = fVar != null ? fVar.p : null;
                updateRegistration(1, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.get();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 48) != 0) {
                if (fVar != null) {
                    recommandVideosEntity = fVar.c;
                    bVar = fVar.r;
                } else {
                    bVar = null;
                    recommandVideosEntity = null;
                }
                if (recommandVideosEntity != null) {
                    type_pid = recommandVideosEntity.getType_pid();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_pic = recommandVideosEntity.getVod_pic();
                } else {
                    type_pid = 0;
                    vod_pic = null;
                    vod_name = null;
                }
                if (type_pid == 1) {
                    z = false;
                }
            } else {
                z = false;
                bVar = null;
                vod_pic = null;
                vod_name = null;
            }
            if ((j2 & 52) == 0) {
                str7 = null;
            } else {
                ObservableField observableField3 = fVar != null ? fVar.l : null;
                updateRegistration(2, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.get();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & 56) == 0) {
                str5 = str7;
                str2 = str6;
                str4 = vod_pic;
                str = vod_name;
                str3 = null;
            } else {
                ObservableField observableField4 = fVar != null ? fVar.n : null;
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.get();
                    str5 = str7;
                    str2 = str6;
                    str4 = vod_pic;
                    str = vod_name;
                } else {
                    str5 = str7;
                    str2 = str6;
                    str4 = vod_pic;
                    str = vod_name;
                    str3 = null;
                }
            }
        } else {
            i2 = 0;
            z = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            bVar = null;
            str5 = null;
        }
        if ((j2 & 48) != 0) {
            a.a(((ItemRankContentMultipleNextBinding) this).a, str4, R.drawable.ic_video_default);
            rj.a.b(this.f62d, bVar, false);
            rj.a.a(this.g, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(((ItemRankContentMultipleNextBinding) this).b, str);
        }
        if ((50 & j2) != 0) {
            TextViewBindingAdapter.setText(this.f63e, str2);
        }
        if ((49 & j2) != 0) {
            this.f63e.setVisibility(i2);
        }
        if ((56 & j2) != 0) {
            TextViewBindingAdapter.setText(this.f, str3);
        }
        if ((j2 & 52) != 0) {
            TextViewBindingAdapter.setText(this.g, str5);
        }
    }

    public boolean onFieldChange(int i2, Object obj, int i3) {
        if (i2 == 0) {
            return d((ObservableField) obj, i3);
        }
        if (i2 == 1) {
            return a((ObservableField) obj, i3);
        }
        if (i2 == 2) {
            return c((ObservableField) obj, i3);
        }
        if (i2 != 3) {
            return false;
        }
        return b((ObservableField) obj, i3);
    }
}
