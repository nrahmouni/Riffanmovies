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
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import bk.c;
import com.esmoviecine.movie_es.R;
import com.ironsource.mediationsdk.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.widgets.cardbanner.view.RoundedImageView;
import com.ruffian.library.widget.RTextView;
import i9.p2;
import i9.u2;
import me.goldze.mvvmhabit.binding.viewadapter.recyclerview.ViewAdapter;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ItemHomeContentSearchTvBindingImpl extends ItemHomeContentSearchTvBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts r = null;

    @Nullable
    public static final SparseIntArray s;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final LinearLayout l;

    @NonNull
    public final RecyclerView m;

    @NonNull
    public final RTextView n;

    @NonNull
    public final ImageView o;

    @NonNull
    public final TextView p;
    public long q;

    public ItemHomeContentSearchTvBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, r, s));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.q = 2048L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        k((p2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        s = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 14);
    }

    public ItemHomeContentSearchTvBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 10, (RoundedImageView) objArr[2], (RelativeLayout) objArr[14], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[8]);
        this.q = -1L;
        ((ItemHomeContentSearchTvBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.k = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.l = linearLayout2;
        linearLayout2.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[13];
        this.m = recyclerView;
        recyclerView.setTag(null);
        RTextView rTextView = (RTextView) objArr[3];
        this.n = rTextView;
        rTextView.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.o = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.p = textView;
        textView.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).c.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).d.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).e.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).f.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).g.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).h.setTag(null);
        ((ItemHomeContentSearchTvBinding) this).i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 4;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 16;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 64;
        }
        return true;
    }

    public final boolean d(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 8;
        }
        return true;
    }

    public final boolean e(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 512;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0145 */
    /* JADX WARN: Code duplicated, block: B:103:0x014c */
    /* JADX WARN: Code duplicated, block: B:106:0x0156 */
    /* JADX WARN: Code duplicated, block: B:107:0x0158 */
    /* JADX WARN: Code duplicated, block: B:108:0x0161 */
    /* JADX WARN: Code duplicated, block: B:110:0x016d */
    /* JADX WARN: Code duplicated, block: B:113:0x017e */
    /* JADX WARN: Code duplicated, block: B:114:0x0180 */
    /* JADX WARN: Code duplicated, block: B:115:0x0185 */
    /* JADX WARN: Code duplicated, block: B:118:0x0190 */
    /* JADX WARN: Code duplicated, block: B:119:0x0197 */
    /* JADX WARN: Code duplicated, block: B:123:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:124:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:125:0x01aa */
    /* JADX WARN: Code duplicated, block: B:128:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:16:0x003f */
    /* JADX WARN: Code duplicated, block: B:25:0x005b */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:78:0x0103 */
    /* JADX WARN: Code duplicated, block: B:79:0x0105 */
    /* JADX WARN: Code duplicated, block: B:80:0x0108 */
    /* JADX WARN: Code duplicated, block: B:83:0x0110 */
    /* JADX WARN: Code duplicated, block: B:84:0x0117 */
    /* JADX WARN: Code duplicated, block: B:87:0x011f */
    /* JADX WARN: Code duplicated, block: B:88:0x0121 */
    /* JADX WARN: Code duplicated, block: B:89:0x0125 */
    /* JADX WARN: Code duplicated, block: B:93:0x012c */
    /* JADX WARN: Code duplicated, block: B:94:0x012f */
    /* JADX WARN: Code duplicated, block: B:97:0x0138 */
    /* JADX WARN: Code duplicated, block: B:98:0x013a */
    /* JADX WARN: Code duplicated, block: B:99:0x013d */
    public void executeBindings() {
        long j;
        String str;
        b bVar;
        String str2;
        SpannableString spannableString;
        String str3;
        SpannableString spannableString2;
        SpannableString spannableString3;
        String str4;
        Drawable drawable;
        String str5;
        c cVar;
        ObservableList observableList;
        String str6;
        boolean z;
        int i;
        int i2;
        String str7;
        String str8;
        b bVar2;
        String vod_pic;
        boolean z2;
        long j2;
        ObservableList observableList2;
        c cVar2;
        String str9;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        Boolean bool;
        boolean zSafeUnbox;
        long j3;
        ObservableField observableField5;
        RecommandVideosEntity recommandVideosEntity;
        int type_pid;
        int icon_type;
        synchronized (this) {
            j = this.q;
            this.q = 0L;
        }
        p2 p2Var = ((ItemHomeContentSearchTvBinding) this).j;
        SpannableString spannableString4 = null;
        if ((4095 & j) != 0) {
            if ((j & 3073) == 0) {
                str7 = null;
            } else {
                ObservableField observableField6 = p2Var != null ? p2Var.f : null;
                updateRegistration(0, observableField6);
                if (observableField6 != null) {
                    str7 = (String) observableField6.get();
                } else {
                    str7 = null;
                }
            }
            if ((j & 3074) == 0) {
                str8 = null;
            } else {
                ObservableField observableField7 = p2Var != null ? p2Var.h : null;
                updateRegistration(1, observableField7);
                if (observableField7 != null) {
                    str8 = (String) observableField7.get();
                } else {
                    str8 = null;
                }
            }
            if ((j & 3076) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField8 = p2Var != null ? p2Var.j : null;
                updateRegistration(2, observableField8);
                if (observableField8 != null) {
                    spannableString = (SpannableString) observableField8.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 3080) == 0) {
                spannableString3 = null;
            } else {
                ObservableField observableField9 = p2Var != null ? p2Var.g : null;
                updateRegistration(3, observableField9);
                if (observableField9 != null) {
                    spannableString3 = (SpannableString) observableField9.get();
                } else {
                    spannableString3 = null;
                }
            }
            long j4 = j & 3072;
            if (j4 != 0) {
                if (p2Var != null) {
                    drawable = p2Var.n;
                    recommandVideosEntity = p2Var.d;
                    bVar2 = p2Var.r;
                } else {
                    bVar2 = null;
                    recommandVideosEntity = null;
                    drawable = null;
                }
                if (recommandVideosEntity != null) {
                    type_pid = recommandVideosEntity.getType_pid();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    icon_type = recommandVideosEntity.getIcon_type();
                } else {
                    vod_pic = null;
                    type_pid = 0;
                    icon_type = 0;
                }
                z2 = type_pid != 1;
                boolean z3 = icon_type == 0;
                if (j4 != 0) {
                    j |= z3 ? 8192L : 4096L;
                }
                i = z3 ? 8 : 0;
                if ((j & 3088) == 0) {
                    str4 = null;
                } else {
                    if (p2Var != null) {
                        observableField5 = p2Var.i;
                    } else {
                        observableField5 = null;
                    }
                    updateRegistration(4, observableField5);
                    if (observableField5 != null) {
                        str4 = (String) observableField5.get();
                    } else {
                        str4 = null;
                    }
                }
                j2 = j & 3104;
                if (j2 == 0) {
                    i2 = 0;
                } else {
                    if (p2Var != null) {
                        observableField4 = p2Var.q;
                    } else {
                        observableField4 = null;
                    }
                    updateRegistration(5, observableField4);
                    if (observableField4 != null) {
                        bool = (Boolean) observableField4.get();
                    } else {
                        bool = null;
                    }
                    zSafeUnbox = ViewDataBinding.safeUnbox(bool);
                    if (j2 != 0) {
                        if (zSafeUnbox) {
                            j3 = 32768;
                        } else {
                            j3 = 16384;
                        }
                        j |= j3;
                    }
                    if (zSafeUnbox) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                }
                if ((j & 3136) == 0) {
                    str3 = null;
                } else {
                    if (p2Var != null) {
                        observableField3 = p2Var.p;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(6, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.get();
                    } else {
                        str3 = null;
                    }
                }
                if ((j & 3200) != 0) {
                    if (p2Var != null) {
                        cVar2 = p2Var.m;
                        observableList2 = p2Var.l;
                    } else {
                        observableList2 = null;
                        cVar2 = null;
                    }
                    updateRegistration(7, observableList2);
                } else {
                    bVar2 = bVar2;
                    z2 = z2;
                    observableList2 = null;
                    cVar2 = null;
                }
                if ((j & 3328) != 0) {
                    if (p2Var != null) {
                        observableField2 = p2Var.k;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(8, observableField2);
                    if (observableField2 != null) {
                        str9 = (String) observableField2.get();
                    }
                    if ((j & 3584) != 0) {
                        if (p2Var != null) {
                            observableField = p2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(9, observableField);
                        if (observableField != null) {
                            spannableString4 = (SpannableString) observableField.get();
                        }
                    }
                    str6 = str8;
                    observableList = observableList2;
                    spannableString2 = spannableString4;
                    str = vod_pic;
                    z = z2;
                    cVar = cVar2;
                    str5 = str7;
                    str2 = str9;
                    bVar = bVar2;
                } else {
                    observableList2 = observableList2;
                }
                str9 = null;
                if ((j & 3584) != 0) {
                    if (p2Var != null) {
                        observableField = p2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(9, observableField);
                    if (observableField != null) {
                        spannableString4 = (SpannableString) observableField.get();
                    }
                }
                str6 = str8;
                observableList = observableList2;
                spannableString2 = spannableString4;
                str = vod_pic;
                z = z2;
                cVar = cVar2;
                str5 = str7;
                str2 = str9;
                bVar = bVar2;
            } else {
                bVar2 = null;
                drawable = null;
                vod_pic = null;
                z2 = false;
            }
            if ((j & 3088) == 0) {
                str4 = null;
            } else {
                if (p2Var != null) {
                    observableField5 = p2Var.i;
                } else {
                    observableField5 = null;
                }
                updateRegistration(4, observableField5);
                if (observableField5 != null) {
                    str4 = (String) observableField5.get();
                } else {
                    str4 = null;
                }
            }
            j2 = j & 3104;
            if (j2 == 0) {
                i2 = 0;
            } else {
                if (p2Var != null) {
                    observableField4 = p2Var.q;
                } else {
                    observableField4 = null;
                }
                updateRegistration(5, observableField4);
                if (observableField4 != null) {
                    bool = (Boolean) observableField4.get();
                } else {
                    bool = null;
                }
                zSafeUnbox = ViewDataBinding.safeUnbox(bool);
                if (j2 != 0) {
                    if (zSafeUnbox) {
                        j3 = 32768;
                    } else {
                        j3 = 16384;
                    }
                    j |= j3;
                }
                if (zSafeUnbox) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            if ((j & 3136) == 0) {
                str3 = null;
            } else {
                if (p2Var != null) {
                    observableField3 = p2Var.p;
                } else {
                    observableField3 = null;
                }
                updateRegistration(6, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.get();
                } else {
                    str3 = null;
                }
            }
            if ((j & 3200) != 0) {
                if (p2Var != null) {
                    cVar2 = p2Var.m;
                    observableList2 = p2Var.l;
                } else {
                    observableList2 = null;
                    cVar2 = null;
                }
                updateRegistration(7, observableList2);
            } else {
                bVar2 = bVar2;
                z2 = z2;
                observableList2 = null;
                cVar2 = null;
            }
            if ((j & 3328) != 0) {
                if (p2Var != null) {
                    observableField2 = p2Var.k;
                } else {
                    observableField2 = null;
                }
                updateRegistration(8, observableField2);
                if (observableField2 != null) {
                    str9 = (String) observableField2.get();
                }
                if ((j & 3584) != 0) {
                    if (p2Var != null) {
                        observableField = p2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(9, observableField);
                    if (observableField != null) {
                        spannableString4 = (SpannableString) observableField.get();
                    }
                }
                str6 = str8;
                observableList = observableList2;
                spannableString2 = spannableString4;
                str = vod_pic;
                z = z2;
                cVar = cVar2;
                str5 = str7;
                str2 = str9;
                bVar = bVar2;
            } else {
                observableList2 = observableList2;
            }
            str9 = null;
            if ((j & 3584) != 0) {
                if (p2Var != null) {
                    observableField = p2Var.e;
                } else {
                    observableField = null;
                }
                updateRegistration(9, observableField);
                if (observableField != null) {
                    spannableString4 = (SpannableString) observableField.get();
                }
            }
            str6 = str8;
            observableList = observableList2;
            spannableString2 = spannableString4;
            str = vod_pic;
            z = z2;
            cVar = cVar2;
            str5 = str7;
            str2 = str9;
            bVar = bVar2;
        } else {
            str = null;
            bVar = null;
            str2 = null;
            spannableString = null;
            str3 = null;
            spannableString2 = null;
            spannableString3 = null;
            str4 = null;
            drawable = null;
            str5 = null;
            cVar = null;
            observableList = null;
            str6 = null;
            z = false;
            i = 0;
            i2 = 0;
        }
        if ((j & 3072) != 0) {
            a.a(((ItemHomeContentSearchTvBinding) this).a, str, R.drawable.ic_video_default);
            rj.a.b(this.l, bVar, false);
            this.o.setVisibility(i);
            ImageViewBindingAdapter.setImageDrawable(this.o, drawable);
            rj.a.a(this.p, Boolean.valueOf(z));
            rj.a.b(((ItemHomeContentSearchTvBinding) this).g, bVar, false);
        }
        if ((2048 & j) != 0) {
            ViewAdapter.b(this.m, me.goldze.mvvmhabit.binding.viewadapter.recyclerview.a.a(6));
        }
        if ((j & 3200) != 0) {
            me.tatarka.bindingcollectionadapter2.a.a(this.m, cVar, observableList, null, null, null, null);
        }
        if ((j & 3136) != 0) {
            TextViewBindingAdapter.setText(this.n, str3);
        }
        if ((3104 & j) != 0) {
            this.n.setVisibility(i2);
        }
        if ((3328 & j) != 0) {
            TextViewBindingAdapter.setText(this.p, str2);
        }
        if ((j & 3076) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).c, spannableString);
        }
        if ((3088 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).d, str4);
        }
        if ((3080 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).e, spannableString3);
        }
        if ((3584 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).f, spannableString2);
        }
        if ((j & 3073) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).h, str5);
        }
        if ((j & 3074) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchTvBinding) this).i, str6);
        }
    }

    public final boolean f(ObservableList<u2> observableList, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 128;
        }
        return true;
    }

    public final boolean g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 256;
        }
        return true;
    }

    public final boolean h(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 32;
        }
        return true;
    }

    public final boolean i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 1;
        }
        return true;
    }

    public final boolean j(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.q |= 2;
        }
        return true;
    }

    public void k(@Nullable p2 p2Var) {
        ((ItemHomeContentSearchTvBinding) this).j = p2Var;
        synchronized (this) {
            this.q |= 1024;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return i((ObservableField) obj, i2);
            case 1:
                return j((ObservableField) obj, i2);
            case 2:
                return a((ObservableField) obj, i2);
            case 3:
                return d((ObservableField) obj, i2);
            case 4:
                return b((ObservableField) obj, i2);
            case 5:
                return h((ObservableField) obj, i2);
            case l.o /* 6 */:
                return c((ObservableField) obj, i2);
            case RendererCapabilities.FORMAT_SUPPORT_MASK /* 7 */:
                return f((ObservableList) obj, i2);
            case 8:
                return g((ObservableField) obj, i2);
            case CampaignEx.LINK_TYPE_9 /* 9 */:
                return e((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
