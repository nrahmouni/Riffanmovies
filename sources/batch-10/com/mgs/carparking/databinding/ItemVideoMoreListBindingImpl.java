package com.mgs.carparking.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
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
import i9.y2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ItemVideoMoreListBindingImpl extends ItemVideoMoreListBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts p = null;

    @Nullable
    public static final SparseIntArray q;

    @NonNull
    public final RelativeLayout m;

    @NonNull
    public final View n;
    public long o;

    public ItemVideoMoreListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, p, q));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.o = 256L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        h((y2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(R.id.rl_left, 12);
    }

    public ItemVideoMoreListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (RoundedImageView) objArr[1], (ImageView) objArr[2], (RelativeLayout) objArr[12], (TextView) objArr[8], (TextView) objArr[10], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[11]);
        this.o = -1L;
        ((ItemVideoMoreListBinding) this).a.setTag(null);
        ((ItemVideoMoreListBinding) this).b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.m = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[3];
        this.n = view2;
        view2.setTag(null);
        ((ItemVideoMoreListBinding) this).d.setTag(null);
        ((ItemVideoMoreListBinding) this).e.setTag(null);
        ((ItemVideoMoreListBinding) this).f.setTag(null);
        ((ItemVideoMoreListBinding) this).g.setTag(null);
        ((ItemVideoMoreListBinding) this).h.setTag(null);
        ((ItemVideoMoreListBinding) this).i.setTag(null);
        ((ItemVideoMoreListBinding) this).j.setTag(null);
        ((ItemVideoMoreListBinding) this).k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 64;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 16;
        }
        return true;
    }

    public final boolean d(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 4;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 32;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039 */
    /* JADX WARN: Code duplicated, block: B:42:0x0094 */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 */
    /* JADX WARN: Code duplicated, block: B:44:0x0099 */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:51:0x00af */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:66:0x00df */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd */
    /* JADX WARN: Code duplicated, block: B:78:0x0107 */
    /* JADX WARN: Code duplicated, block: B:79:0x0109 */
    /* JADX WARN: Code duplicated, block: B:80:0x010c */
    /* JADX WARN: Code duplicated, block: B:83:0x0114 */
    /* JADX WARN: Code duplicated, block: B:84:0x011b */
    /* JADX WARN: Code duplicated, block: B:87:0x0127 */
    /* JADX WARN: Code duplicated, block: B:88:0x0129 */
    /* JADX WARN: Code duplicated, block: B:89:0x012c */
    /* JADX WARN: Code duplicated, block: B:92:0x0134 */
    public void executeBindings() {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        String vod_pic;
        b bVar;
        String str5;
        String str6;
        Drawable drawable;
        String str7;
        SpannableString spannableString;
        boolean z;
        int i;
        String vod_name;
        String str8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        RecommandVideosEntity recommandVideosEntity;
        int type_pid;
        int icon_type;
        synchronized (this) {
            j = this.o;
            this.o = 0L;
        }
        y2 y2Var = ((ItemVideoMoreListBinding) this).l;
        String str9 = null;
        if ((511 & j) != 0) {
            if ((j & 385) == 0) {
                str4 = null;
            } else {
                ObservableField observableField7 = y2Var != null ? y2Var.g : null;
                updateRegistration(0, observableField7);
                if (observableField7 != null) {
                    str4 = (String) observableField7.get();
                } else {
                    str4 = null;
                }
            }
            long j2 = j & 384;
            if (j2 != 0) {
                if (y2Var != null) {
                    recommandVideosEntity = y2Var.b;
                    bVar = y2Var.k;
                    drawable = y2Var.j;
                } else {
                    recommandVideosEntity = null;
                    bVar = null;
                    drawable = null;
                }
                if (recommandVideosEntity != null) {
                    type_pid = recommandVideosEntity.getType_pid();
                    icon_type = recommandVideosEntity.getIcon_type();
                    vod_name = recommandVideosEntity.getVod_name();
                    vod_pic = recommandVideosEntity.getVod_pic();
                } else {
                    vod_pic = null;
                    vod_name = null;
                    type_pid = 0;
                    icon_type = 0;
                }
                z = type_pid != 1;
                boolean z2 = icon_type == 0;
                if (j2 != 0) {
                    j |= z2 ? 1024L : 512L;
                }
                int i2 = z2 ? 8 : 0;
                if ((j & 386) == 0) {
                    str7 = null;
                } else {
                    if (y2Var != null) {
                        observableField6 = y2Var.f;
                    } else {
                        observableField6 = null;
                    }
                    updateRegistration(1, observableField6);
                    if (observableField6 != null) {
                        str7 = (String) observableField6.get();
                    } else {
                        str7 = null;
                    }
                }
                if ((j & 388) == 0) {
                    spannableString = null;
                } else {
                    if (y2Var != null) {
                        observableField5 = y2Var.h;
                    } else {
                        observableField5 = null;
                    }
                    updateRegistration(2, observableField5);
                    if (observableField5 != null) {
                        spannableString = (SpannableString) observableField5.get();
                    } else {
                        spannableString = null;
                    }
                }
                if ((j & 392) == 0) {
                    str5 = null;
                } else {
                    if (y2Var != null) {
                        observableField4 = y2Var.d;
                    } else {
                        observableField4 = null;
                    }
                    updateRegistration(3, observableField4);
                    if (observableField4 != null) {
                        str5 = (String) observableField4.get();
                    } else {
                        str5 = null;
                    }
                }
                if ((j & 400) == 0) {
                    str6 = null;
                } else {
                    if (y2Var != null) {
                        observableField3 = y2Var.c;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(4, observableField3);
                    if (observableField3 != null) {
                        str6 = (String) observableField3.get();
                    } else {
                        str6 = null;
                    }
                }
                if ((j & 416) == 0) {
                    str8 = null;
                } else {
                    if (y2Var != null) {
                        observableField2 = y2Var.i;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(5, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.get();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & 448) != 0) {
                    if (y2Var != null) {
                        observableField = y2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(6, observableField);
                    if (observableField != null) {
                        str9 = (String) observableField.get();
                    }
                }
                str3 = str8;
                str2 = str9;
                i = i2;
                str = vod_name;
            } else {
                vod_pic = null;
                bVar = null;
                drawable = null;
                vod_name = null;
                z = false;
            }
            if ((j & 386) == 0) {
                str7 = null;
            } else {
                if (y2Var != null) {
                    observableField6 = y2Var.f;
                } else {
                    observableField6 = null;
                }
                updateRegistration(1, observableField6);
                if (observableField6 != null) {
                    str7 = (String) observableField6.get();
                } else {
                    str7 = null;
                }
            }
            if ((j & 388) == 0) {
                spannableString = null;
            } else {
                if (y2Var != null) {
                    observableField5 = y2Var.h;
                } else {
                    observableField5 = null;
                }
                updateRegistration(2, observableField5);
                if (observableField5 != null) {
                    spannableString = (SpannableString) observableField5.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 392) == 0) {
                str5 = null;
            } else {
                if (y2Var != null) {
                    observableField4 = y2Var.d;
                } else {
                    observableField4 = null;
                }
                updateRegistration(3, observableField4);
                if (observableField4 != null) {
                    str5 = (String) observableField4.get();
                } else {
                    str5 = null;
                }
            }
            if ((j & 400) == 0) {
                str6 = null;
            } else {
                if (y2Var != null) {
                    observableField3 = y2Var.c;
                } else {
                    observableField3 = null;
                }
                updateRegistration(4, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.get();
                } else {
                    str6 = null;
                }
            }
            if ((j & 416) == 0) {
                str8 = null;
            } else {
                if (y2Var != null) {
                    observableField2 = y2Var.i;
                } else {
                    observableField2 = null;
                }
                updateRegistration(5, observableField2);
                if (observableField2 != null) {
                    str8 = (String) observableField2.get();
                } else {
                    str8 = null;
                }
            }
            if ((j & 448) != 0) {
                if (y2Var != null) {
                    observableField = y2Var.e;
                } else {
                    observableField = null;
                }
                updateRegistration(6, observableField);
                if (observableField != null) {
                    str9 = (String) observableField.get();
                }
            }
            str3 = str8;
            str2 = str9;
            i = i2;
            str = vod_name;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            vod_pic = null;
            bVar = null;
            str5 = null;
            str6 = null;
            drawable = null;
            str7 = null;
            spannableString = null;
            z = false;
            i = 0;
        }
        if ((j & 384) != 0) {
            a.a(((ItemVideoMoreListBinding) this).a, vod_pic, R.drawable.ic_video_default);
            ((ItemVideoMoreListBinding) this).b.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(((ItemVideoMoreListBinding) this).b, drawable);
            rj.a.b(this.m, bVar, false);
            rj.a.a(this.n, Boolean.valueOf(z));
            rj.a.a(((ItemVideoMoreListBinding) this).g, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).j, str);
        }
        if ((j & 392) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).d, str5);
        }
        if ((448 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).e, str2);
        }
        if ((400 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).f, str6);
        }
        if ((416 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).g, str3);
        }
        if ((388 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).h, spannableString);
        }
        if ((j & 385) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).i, str4);
        }
        if ((j & 386) != 0) {
            TextViewBindingAdapter.setText(((ItemVideoMoreListBinding) this).k, str7);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 1;
        }
        return true;
    }

    public final boolean g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.o |= 2;
        }
        return true;
    }

    public void h(@Nullable y2 y2Var) {
        ((ItemVideoMoreListBinding) this).l = y2Var;
        synchronized (this) {
            this.o |= 128;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return f((ObservableField) obj, i2);
            case 1:
                return g((ObservableField) obj, i2);
            case 2:
                return d((ObservableField) obj, i2);
            case 3:
                return a((ObservableField) obj, i2);
            case 4:
                return c((ObservableField) obj, i2);
            case 5:
                return e((ObservableField) obj, i2);
            case 6:
                return b((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
