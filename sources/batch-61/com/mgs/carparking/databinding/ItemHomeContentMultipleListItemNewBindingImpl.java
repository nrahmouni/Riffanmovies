package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.ruffian.library.widget.RTextView;
import n9.s0;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ItemHomeContentMultipleListItemNewBindingImpl extends ItemHomeContentMultipleListItemNewBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts m = null;

    @Nullable
    public static final SparseIntArray n = null;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final ImageView e;

    @NonNull
    public final RTextView f;

    @NonNull
    public final ImageView g;

    @NonNull
    public final View h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;
    public long l;

    public ItemHomeContentMultipleListItemNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, m, n));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.l = 32L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        e((s0) obj);
        return true;
    }

    public ItemHomeContentMultipleListItemNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[3], (RoundedImageView) objArr[1]);
        this.l = -1L;
        ((ItemHomeContentMultipleListItemNewBinding) this).a.setTag(null);
        ((ItemHomeContentMultipleListItemNewBinding) this).b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.d = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.e = imageView;
        imageView.setTag(null);
        RTextView rTextView = (RTextView) objArr[4];
        this.f = rTextView;
        rTextView.setTag(null);
        ImageView imageView2 = (ImageView) objArr[5];
        this.g = imageView2;
        imageView2.setTag(null);
        View view2 = (View) objArr[6];
        this.h = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.i = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[8];
        this.j = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[9];
        this.k = textView3;
        textView3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 2;
        }
        return true;
    }

    public final boolean b(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 4;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 8;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    public void e(@Nullable s0 s0Var) {
        ((ItemHomeContentMultipleListItemNewBinding) this).c = s0Var;
        synchronized (this) {
            this.l |= 16;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c */
    /* JADX WARN: Code duplicated, block: B:35:0x0067 */
    /* JADX WARN: Code duplicated, block: B:85:0x0107 */
    /* JADX WARN: Code duplicated, block: B:86:0x0109 */
    /* JADX WARN: Code duplicated, block: B:87:0x010c */
    /* JADX WARN: Code duplicated, block: B:90:0x0114 */
    /* JADX WARN: Code duplicated, block: B:91:0x011b */
    /* JADX WARN: Code duplicated, block: B:94:0x0125 */
    /* JADX WARN: Code duplicated, block: B:95:0x0127 */
    /* JADX WARN: Code duplicated, block: B:96:0x012a */
    /* JADX WARN: Code duplicated, block: B:99:0x0132 */
    public void executeBindings() {
        long j;
        long j2;
        String str;
        Drawable drawable;
        String str2;
        String vod_pic;
        b bVar;
        SpannableString spannableString;
        String str3;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        String vod_name;
        ObservableField observableField;
        ObservableField observableField2;
        RecommandVideosEntity recommandVideosEntity;
        int i5;
        int i6;
        int vod_is_update;
        int vod_is_cam;
        synchronized (this) {
            j = this.l;
            this.l = 0L;
        }
        s0 s0Var = ((ItemHomeContentMultipleListItemNewBinding) this).c;
        String str4 = null;
        if ((63 & j) != 0) {
            long j3 = j & 49;
            if (j3 == 0) {
                i = 0;
            } else {
                ObservableField observableField3 = s0Var != null ? s0Var.g : null;
                updateRegistration(0, observableField3);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField3 != null ? (Boolean) observableField3.get() : null);
                if (j3 != 0) {
                    j |= zSafeUnbox ? 2048L : 1024L;
                }
                if (zSafeUnbox) {
                    i = 0;
                } else {
                    i = 8;
                }
            }
            if ((j & 50) == 0) {
                str2 = null;
            } else {
                ObservableField observableField4 = s0Var != null ? s0Var.f : null;
                updateRegistration(1, observableField4);
                if (observableField4 != null) {
                    str2 = (String) observableField4.get();
                } else {
                    str2 = null;
                }
            }
            long j4 = j & 48;
            if (j4 != 0) {
                if (s0Var != null) {
                    recommandVideosEntity = s0Var.b;
                    bVar = s0Var.i;
                    drawable = s0Var.d;
                } else {
                    drawable = null;
                    recommandVideosEntity = null;
                    bVar = null;
                }
                if (recommandVideosEntity != null) {
                    vod_is_update = recommandVideosEntity.getVod_is_update();
                    int type_pid = recommandVideosEntity.getType_pid();
                    int icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_is_cam = recommandVideosEntity.getVod_is_cam();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    i5 = type_pid;
                    i6 = icon_type;
                } else {
                    vod_pic = null;
                    vod_name = null;
                    i5 = 0;
                    i6 = 0;
                    vod_is_update = 0;
                    vod_is_cam = 0;
                }
                boolean z2 = vod_is_update == 0;
                z = i5 != 1;
                boolean z3 = i6 == 0;
                boolean z4 = vod_is_cam == 0;
                if (j4 != 0) {
                    j |= z2 ? 8192L : 4096L;
                }
                if ((j & 48) != 0) {
                    j |= z3 ? 128L : 64L;
                }
                if ((j & 48) != 0) {
                    j |= z4 ? 512L : 256L;
                }
                i3 = z2 ? 8 : 0;
                i2 = z3 ? 8 : 0;
                int i7 = z4 ? 8 : 0;
                if ((j & 52) == 0) {
                    spannableString = null;
                } else {
                    if (s0Var != null) {
                        observableField2 = s0Var.e;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(2, observableField2);
                    if (observableField2 != null) {
                        spannableString = (SpannableString) observableField2.get();
                    } else {
                        spannableString = null;
                    }
                }
                if ((j & 56) != 0) {
                    if (s0Var != null) {
                        observableField = s0Var.h;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(3, observableField);
                    if (observableField != null) {
                        str4 = (String) observableField.get();
                    }
                }
                str3 = str4;
                i4 = i7;
                str = vod_name;
                j2 = 48;
            } else {
                drawable = null;
                vod_pic = null;
                bVar = null;
                vod_name = null;
                z = false;
                i2 = 0;
                i3 = 0;
            }
            if ((j & 52) == 0) {
                spannableString = null;
            } else {
                if (s0Var != null) {
                    observableField2 = s0Var.e;
                } else {
                    observableField2 = null;
                }
                updateRegistration(2, observableField2);
                if (observableField2 != null) {
                    spannableString = (SpannableString) observableField2.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 56) != 0) {
                if (s0Var != null) {
                    observableField = s0Var.h;
                } else {
                    observableField = null;
                }
                updateRegistration(3, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.get();
                }
            }
            str3 = str4;
            i4 = i7;
            str = vod_name;
            j2 = 48;
        } else {
            j2 = 48;
            str = null;
            drawable = null;
            str2 = null;
            vod_pic = null;
            bVar = null;
            spannableString = null;
            str3 = null;
            i = 0;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        if ((j & j2) != 0) {
            ((ItemHomeContentMultipleListItemNewBinding) this).a.setVisibility(i3);
            a.a(((ItemHomeContentMultipleListItemNewBinding) this).b, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.d, bVar, false);
            this.e.setVisibility(i2);
            ImageViewBindingAdapter.setImageDrawable(this.e, drawable);
            this.g.setVisibility(i4);
            rj.a.a(this.h, Boolean.valueOf(z));
            rj.a.a(this.j, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.k, str);
        }
        if ((50 & j) != 0) {
            TextViewBindingAdapter.setText(this.f, str2);
        }
        if ((49 & j) != 0) {
            this.f.setVisibility(i);
        }
        if ((52 & j) != 0) {
            TextViewBindingAdapter.setText(this.i, spannableString);
        }
        if ((j & 56) != 0) {
            TextViewBindingAdapter.setText(this.j, str3);
        }
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return d((ObservableField) obj, i2);
        }
        if (i == 1) {
            return a((ObservableField) obj, i2);
        }
        if (i == 2) {
            return b((ObservableField) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return c((ObservableField) obj, i2);
    }
}
