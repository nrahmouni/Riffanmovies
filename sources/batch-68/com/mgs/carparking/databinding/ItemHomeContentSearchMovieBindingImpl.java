package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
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
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.ruffian.library.widget.RTextView;
import i9.m2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class ItemHomeContentSearchMovieBindingImpl extends ItemHomeContentSearchMovieBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public static final SparseIntArray f23s;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final LinearLayout l;

    @NonNull
    public final RTextView m;

    @NonNull
    public final ImageView n;

    @NonNull
    public final View o;

    @NonNull
    public final TextView p;
    public long q;

    public ItemHomeContentSearchMovieBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, r, f23s));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.q = 1024L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        j((m2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f23s = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 14);
    }

    public ItemHomeContentSearchMovieBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 9, (RoundedImageView) objArr[2], (RelativeLayout) objArr[14], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[7], (TextView) objArr[13], (TextView) objArr[8], (TextView) objArr[9]);
        this.q = -1L;
        this.a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.k = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.l = linearLayout2;
        linearLayout2.setTag(null);
        RTextView rTextView = (RTextView) objArr[3];
        this.m = rTextView;
        rTextView.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.n = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[5];
        this.o = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.p = textView;
        textView.setTag(null);
        this.c.setTag(null);
        this.d.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.g.setTag(null);
        this.h.setTag(null);
        this.i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 32;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 128;
        }
        return true;
    }

    public final boolean d(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 16;
        }
        return true;
    }

    public final boolean e(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 256;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x014d */
    /* JADX WARN: Code duplicated, block: B:108:0x014f */
    /* JADX WARN: Code duplicated, block: B:109:0x0152 */
    /* JADX WARN: Code duplicated, block: B:112:0x0159 */
    /* JADX WARN: Code duplicated, block: B:113:0x0160 */
    /* JADX WARN: Code duplicated, block: B:116:0x016b */
    /* JADX WARN: Code duplicated, block: B:117:0x016d */
    /* JADX WARN: Code duplicated, block: B:118:0x0170 */
    /* JADX WARN: Code duplicated, block: B:121:0x0178 */
    /* JADX WARN: Code duplicated, block: B:122:0x0188 */
    /* JADX WARN: Code duplicated, block: B:16:0x003c */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 */
    /* JADX WARN: Code duplicated, block: B:34:0x0070 */
    /* JADX WARN: Code duplicated, block: B:43:0x008a */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:84:0x010a */
    public void executeBindings() {
        long j2;
        int i;
        boolean z;
        int i3;
        String str;
        SpannableString spannableString;
        String str2;
        SpannableString spannableString2;
        SpannableString spannableString3;
        SpannableString spannableString4;
        String str3;
        Drawable drawable;
        b bVar;
        String str4;
        String str5;
        String str6;
        ObservableField observableField;
        ObservableField observableField2;
        RecommandVideosEntity recommandVideosEntity;
        int i4;
        int icon_type;
        synchronized (this) {
            j2 = this.q;
            this.q = 0L;
        }
        m2 m2Var = this.f22j;
        if ((2047 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                str4 = null;
            } else {
                ObservableField observableField3 = m2Var != null ? m2Var.f : null;
                updateRegistration(0, observableField3);
                if (observableField3 != null) {
                    str4 = (String) observableField3.get();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 1538) == 0) {
                str5 = null;
            } else {
                ObservableField observableField4 = m2Var != null ? m2Var.h : null;
                updateRegistration(1, observableField4);
                if (observableField4 != null) {
                    str5 = (String) observableField4.get();
                } else {
                    str5 = null;
                }
            }
            if ((j2 & 1540) == 0) {
                spannableString2 = null;
            } else {
                ObservableField observableField5 = m2Var != null ? m2Var.l : null;
                updateRegistration(2, observableField5);
                if (observableField5 != null) {
                    spannableString2 = (SpannableString) observableField5.get();
                } else {
                    spannableString2 = null;
                }
            }
            if ((j2 & 1544) == 0) {
                spannableString3 = null;
            } else {
                ObservableField observableField6 = m2Var != null ? m2Var.j : null;
                updateRegistration(3, observableField6);
                if (observableField6 != null) {
                    spannableString3 = (SpannableString) observableField6.get();
                } else {
                    spannableString3 = null;
                }
            }
            if ((j2 & 1552) == 0) {
                spannableString4 = null;
            } else {
                ObservableField observableField7 = m2Var != null ? m2Var.g : null;
                updateRegistration(4, observableField7);
                if (observableField7 != null) {
                    spannableString4 = (SpannableString) observableField7.get();
                } else {
                    spannableString4 = null;
                }
            }
            long j3 = j2 & 1536;
            if (j3 != 0) {
                if (m2Var != null) {
                    drawable = m2Var.k;
                    bVar = m2Var.o;
                    recommandVideosEntity = m2Var.d;
                } else {
                    drawable = null;
                    bVar = null;
                    recommandVideosEntity = null;
                }
                if (recommandVideosEntity != null) {
                    int type_pid = recommandVideosEntity.getType_pid();
                    String vod_pic = recommandVideosEntity.getVod_pic();
                    icon_type = recommandVideosEntity.getIcon_type();
                    i4 = type_pid;
                    str6 = vod_pic;
                } else {
                    i4 = 0;
                    str6 = null;
                    icon_type = 0;
                }
                z = i4 != 1;
                boolean z2 = icon_type == 0;
                if (j3 != 0) {
                    j2 |= z2 ? 4096L : 2048L;
                }
                i3 = z2 ? 8 : 0;
            } else {
                z = false;
                str6 = null;
                i3 = 0;
                drawable = null;
                bVar = null;
            }
            if ((j2 & 1568) == 0) {
                str3 = null;
            } else {
                ObservableField observableField8 = m2Var != null ? m2Var.i : null;
                updateRegistration(5, observableField8);
                if (observableField8 != null) {
                    str3 = (String) observableField8.get();
                } else {
                    str3 = null;
                }
            }
            long j4 = j2 & 1600;
            if (j4 != 0) {
                ObservableField observableField9 = m2Var != null ? m2Var.n : null;
                updateRegistration(6, observableField9);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(observableField9 != null ? (Boolean) observableField9.get() : null);
                if (j4 != 0) {
                    j2 |= zSafeUnbox ? 16384L : 8192L;
                }
                if (!zSafeUnbox) {
                    i = 8;
                }
                if ((j2 & 1664) == 0) {
                    str = null;
                } else {
                    if (m2Var != null) {
                        observableField2 = m2Var.m;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(7, observableField2);
                    if (observableField2 != null) {
                        str = (String) observableField2.get();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & 1792) == 0) {
                    spannableString = null;
                } else {
                    if (m2Var != null) {
                        observableField = m2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(8, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.get();
                    } else {
                        spannableString = null;
                    }
                }
                str2 = str6;
            } else {
                str6 = str6;
            }
            i = 0;
            if ((j2 & 1664) == 0) {
                str = null;
            } else {
                if (m2Var != null) {
                    observableField2 = m2Var.m;
                } else {
                    observableField2 = null;
                }
                updateRegistration(7, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.get();
                } else {
                    str = null;
                }
            }
            if ((j2 & 1792) == 0) {
                spannableString = null;
            } else {
                if (m2Var != null) {
                    observableField = m2Var.e;
                } else {
                    observableField = null;
                }
                updateRegistration(8, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.get();
                } else {
                    spannableString = null;
                }
            }
            str2 = str6;
        } else {
            i = 0;
            z = false;
            i3 = 0;
            str = null;
            spannableString = null;
            str2 = null;
            spannableString2 = null;
            spannableString3 = null;
            spannableString4 = null;
            str3 = null;
            drawable = null;
            bVar = null;
            str4 = null;
            str5 = null;
        }
        if ((j2 & 1536) != 0) {
            a.a(this.a, str2, R.drawable.ic_video_default);
            rj.a.b(this.l, bVar, false);
            this.n.setVisibility(i3);
            ImageViewBindingAdapter.setImageDrawable(this.n, drawable);
            rj.a.a(this.o, Boolean.valueOf(z));
            rj.a.b(this.g, bVar, false);
        }
        if ((j2 & 1664) != 0) {
            TextViewBindingAdapter.setText(this.m, str);
        }
        if ((j2 & 1600) != 0) {
            this.m.setVisibility(i);
        }
        if ((1540 & j2) != 0) {
            TextViewBindingAdapter.setText(this.p, spannableString2);
        }
        if ((1544 & j2) != 0) {
            TextViewBindingAdapter.setText(this.c, spannableString3);
        }
        if ((1568 & j2) != 0) {
            TextViewBindingAdapter.setText(this.d, str3);
        }
        if ((1552 & j2) != 0) {
            TextViewBindingAdapter.setText(this.e, spannableString4);
        }
        if ((1792 & j2) != 0) {
            TextViewBindingAdapter.setText(this.f, spannableString);
        }
        if ((j2 & 1537) != 0) {
            TextViewBindingAdapter.setText(this.h, str4);
        }
        if ((j2 & 1538) != 0) {
            TextViewBindingAdapter.setText(this.i, str5);
        }
    }

    public final boolean f(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 4;
        }
        return true;
    }

    public final boolean g(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 64;
        }
        return true;
    }

    public final boolean h(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 1;
        }
        return true;
    }

    public final boolean i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 2;
        }
        return true;
    }

    public void j(@Nullable m2 m2Var) {
        this.f22j = m2Var;
        synchronized (this) {
            this.q |= 512;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i3) {
        switch (i) {
            case 0:
                return h((ObservableField) obj, i3);
            case 1:
                return i((ObservableField) obj, i3);
            case 2:
                return f((ObservableField) obj, i3);
            case 3:
                return a((ObservableField) obj, i3);
            case 4:
                return d((ObservableField) obj, i3);
            case 5:
                return b((ObservableField) obj, i3);
            case 6:
                return g((ObservableField) obj, i3);
            case 7:
                return c((ObservableField) obj, i3);
            case 8:
                return e((ObservableField) obj, i3);
            default:
                return false;
        }
    }
}
