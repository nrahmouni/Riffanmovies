package com.mgs.carparking.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.MINEVIEWMODEL;
import com.mgs.carparking.widgets.CircularImageView;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class FragmentMineBindingImpl extends FragmentMineBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts C = null;

    @Nullable
    public static final SparseIntArray D;

    @NonNull
    public final RelativeLayout A;
    public long B;

    @NonNull
    public final ScrollView l;

    @NonNull
    public final ConstraintLayout m;

    @NonNull
    public final RelativeLayout n;

    @NonNull
    public final RelativeLayout o;

    @NonNull
    public final RelativeLayout p;

    @NonNull
    public final RelativeLayout q;

    @NonNull
    public final RelativeLayout r;

    @NonNull
    public final RelativeLayout s;

    @NonNull
    public final View t;

    @NonNull
    public final RelativeLayout u;

    @NonNull
    public final RelativeLayout v;

    @NonNull
    public final ImageView w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f456x;

    @NonNull
    public final ConstraintLayout y;

    @NonNull
    public final RelativeLayout z;

    public FragmentMineBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, C, D));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.B = 256L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        h((MINEVIEWMODEL) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.vipBg, 20);
        sparseIntArray.put(R.id.tvTopVp, 21);
        sparseIntArray.put(R.id.tvBottomVp, 22);
        sparseIntArray.put(R.id.llRightLayout, 23);
        sparseIntArray.put(R.id.view_18, 24);
        sparseIntArray.put(R.id.swh_status, 25);
    }

    public FragmentMineBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (CircularImageView) objArr[2], (LinearLayout) objArr[19], (LinearLayout) objArr[23], (Switch) objArr[25], (LinearLayout) objArr[4], (TextView) objArr[22], (TextView) objArr[3], (TextView) objArr[21], (RelativeLayout) objArr[24], (ConstraintLayout) objArr[20]);
        this.B = -1L;
        ((FragmentMineBinding) this).a.setTag(null);
        ((FragmentMineBinding) this).b.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.l = scrollView;
        scrollView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[10];
        this.n = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[11];
        this.o = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[12];
        this.p = relativeLayout3;
        relativeLayout3.setTag(null);
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[13];
        this.q = relativeLayout4;
        relativeLayout4.setTag(null);
        RelativeLayout relativeLayout5 = (RelativeLayout) objArr[14];
        this.r = relativeLayout5;
        relativeLayout5.setTag(null);
        RelativeLayout relativeLayout6 = (RelativeLayout) objArr[15];
        this.s = relativeLayout6;
        relativeLayout6.setTag(null);
        View view2 = (View) objArr[16];
        this.t = view2;
        view2.setTag(null);
        RelativeLayout relativeLayout7 = (RelativeLayout) objArr[17];
        this.u = relativeLayout7;
        relativeLayout7.setTag(null);
        RelativeLayout relativeLayout8 = (RelativeLayout) objArr[18];
        this.v = relativeLayout8;
        relativeLayout8.setTag(null);
        ImageView imageView = (ImageView) objArr[5];
        this.w = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.f456x = textView;
        textView.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[7];
        this.y = constraintLayout2;
        constraintLayout2.setTag(null);
        RelativeLayout relativeLayout9 = (RelativeLayout) objArr[8];
        this.z = relativeLayout9;
        relativeLayout9.setTag(null);
        RelativeLayout relativeLayout10 = (RelativeLayout) objArr[9];
        this.A = relativeLayout10;
        relativeLayout10.setTag(null);
        ((FragmentMineBinding) this).e.setTag(null);
        ((FragmentMineBinding) this).g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    public final boolean b(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    public final boolean c(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    public final boolean d(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 64;
        }
        return true;
    }

    public final boolean e(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0199 */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:105:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:106:0x01ab */
    /* JADX WARN: Code duplicated, block: B:109:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:110:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:113:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:114:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:115:0x01cb */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:119:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:137:0x025c */
    /* JADX WARN: Code duplicated, block: B:142:0x026a */
    /* JADX WARN: Code duplicated, block: B:145:0x0271 */
    /* JADX WARN: Code duplicated, block: B:146:0x0273 */
    /* JADX WARN: Code duplicated, block: B:147:0x0275 */
    /* JADX WARN: Code duplicated, block: B:150:0x027c */
    /* JADX WARN: Code duplicated, block: B:151:0x027e */
    /* JADX WARN: Code duplicated, block: B:152:0x0281 */
    /* JADX WARN: Code duplicated, block: B:153:0x0291 */
    /* JADX WARN: Code duplicated, block: B:156:0x029e */
    /* JADX WARN: Code duplicated, block: B:157:0x02ac */
    /* JADX WARN: Code duplicated, block: B:160:0x02b8 */
    /* JADX WARN: Code duplicated, block: B:162:0x02bf */
    /* JADX WARN: Code duplicated, block: B:163:0x02cb */
    /* JADX WARN: Code duplicated, block: B:166:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:169:0x031c */
    /* JADX WARN: Code duplicated, block: B:172:0x032a */
    /* JADX WARN: Code duplicated, block: B:175:0x0337 */
    /* JADX WARN: Code duplicated, block: B:178:0x0345 */
    /* JADX WARN: Code duplicated, block: B:180:0x034e */
    /* JADX WARN: Code duplicated, block: B:187:? */
    /* JADX WARN: Code duplicated, block: B:64:0x011b */
    /* JADX WARN: Code duplicated, block: B:65:0x011d */
    /* JADX WARN: Code duplicated, block: B:66:0x0122 */
    /* JADX WARN: Code duplicated, block: B:69:0x012b */
    /* JADX WARN: Code duplicated, block: B:70:0x0132 */
    /* JADX WARN: Code duplicated, block: B:73:0x0139 */
    /* JADX WARN: Code duplicated, block: B:74:0x013b */
    /* JADX WARN: Code duplicated, block: B:75:0x013f */
    /* JADX WARN: Code duplicated, block: B:78:0x0146 */
    /* JADX WARN: Code duplicated, block: B:79:0x0150 */
    /* JADX WARN: Code duplicated, block: B:81:0x015e */
    /* JADX WARN: Code duplicated, block: B:84:0x016d */
    /* JADX WARN: Code duplicated, block: B:85:0x016f */
    /* JADX WARN: Code duplicated, block: B:86:0x0174 */
    /* JADX WARN: Code duplicated, block: B:89:0x017d */
    /* JADX WARN: Code duplicated, block: B:90:0x0184 */
    /* JADX WARN: Code duplicated, block: B:93:0x018b */
    /* JADX WARN: Code duplicated, block: B:94:0x018d */
    /* JADX WARN: Code duplicated, block: B:95:0x0190 */
    /* JADX WARN: Code duplicated, block: B:99:0x0196 */
    public void executeBindings() {
        long j;
        b bVar;
        int i;
        b bVar2;
        b bVar3;
        b bVar4;
        Drawable drawable;
        b bVar5;
        b bVar6;
        b bVar7;
        b bVar8;
        b bVar9;
        b bVar10;
        String str;
        int i2;
        Drawable drawable2;
        Boolean bool;
        b bVar11;
        boolean z;
        b bVar12;
        String string;
        b bVar13;
        b bVar14;
        long j2;
        long j3;
        boolean z2;
        int i3;
        ObservableField observableField;
        b bVar15;
        b bVar16;
        b bVar17;
        b bVar18;
        b bVar19;
        b bVar20;
        b bVar21;
        b bVar22;
        b bVar23;
        b bVar24;
        b bVar25;
        int colorFromResource;
        Drawable drawable3;
        long j4;
        long j5;
        int i4;
        Drawable drawable4;
        long j6;
        int i5;
        String str2;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        Boolean bool2;
        boolean zSafeUnbox;
        long j7;
        ObservableField observableField5;
        Boolean bool3;
        boolean zSafeUnbox2;
        Context context;
        int i6;
        long j8;
        long j9;
        long j10;
        TextView textView;
        int i7;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        MINEVIEWMODEL mineviewmodel = ((FragmentMineBinding) this).k;
        if ((511 & j) != 0) {
            if ((j & 384) == 0 || mineviewmodel == null) {
                bVar15 = null;
                bVar16 = null;
                bVar17 = null;
                bVar18 = null;
                bVar19 = null;
                bVar20 = null;
                bVar21 = null;
                bVar22 = null;
                bVar23 = null;
                bVar24 = null;
                bVar25 = null;
            } else {
                bVar16 = mineviewmodel.z;
                bVar18 = mineviewmodel.E;
                bVar17 = mineviewmodel.v;
                bVar19 = mineviewmodel.y;
                bVar20 = mineviewmodel.B;
                bVar21 = mineviewmodel.D;
                bVar22 = mineviewmodel.u;
                bVar23 = mineviewmodel.x;
                bVar24 = mineviewmodel.C;
                bVar25 = mineviewmodel.A;
                bVar15 = mineviewmodel.w;
            }
            long j11 = j & 386;
            b bVar26 = bVar15;
            if (j11 != 0) {
                ObservableField observableField6 = mineviewmodel != null ? mineviewmodel.g : null;
                updateRegistration(1, observableField6);
                boolean zSafeUnbox3 = ViewDataBinding.safeUnbox(observableField6 != null ? (Boolean) observableField6.get() : null);
                if (j11 != 0) {
                    j |= zSafeUnbox3 ? 1024L : 512L;
                }
                if (zSafeUnbox3) {
                    textView = this.f456x;
                    i7 = R.color.color_9d5b00;
                } else {
                    textView = this.f456x;
                    i7 = R.color.color_939393;
                }
                colorFromResource = ViewDataBinding.getColorFromResource(textView, i7);
            } else {
                bVar16 = bVar16;
                colorFromResource = 0;
            }
            if ((j & 389) != 0) {
                ObservableField observableField7 = mineviewmodel != null ? mineviewmodel.e : null;
                updateRegistration(2, observableField7);
                boolean zSafeUnbox4 = ViewDataBinding.safeUnbox(observableField7 != null ? (Boolean) observableField7.get() : null);
                if ((j & 388) != 0) {
                    if (zSafeUnbox4) {
                        j9 = j | 16384;
                        j10 = 262144;
                    } else {
                        j9 = j | 8192;
                        j10 = 131072;
                    }
                    j = j9 | j10;
                }
                if ((j & 389) != 0) {
                    j = zSafeUnbox4 ? j | 65536 : j | 32768;
                }
                if ((j & 388) != 0) {
                    z = zSafeUnbox4;
                    j4 = 392;
                    drawable3 = zSafeUnbox4 ? AppCompatResources.getDrawable(((FragmentMineBinding) this).e.getContext(), R.drawable.ic_mine_top_vip_bg) : AppCompatResources.getDrawable(((FragmentMineBinding) this).e.getContext(), R.drawable.ic_mine_top_nologin_bg);
                    j = j;
                } else {
                    z = zSafeUnbox4;
                    drawable3 = null;
                }
                j5 = j & j4;
                i4 = colorFromResource;
                if (j5 != 0) {
                    if (mineviewmodel != null) {
                        observableField5 = mineviewmodel.f;
                    } else {
                        observableField5 = null;
                    }
                    updateRegistration(3, observableField5);
                    if (observableField5 != null) {
                        bool3 = (Boolean) observableField5.get();
                    } else {
                        bool3 = null;
                    }
                    zSafeUnbox2 = ViewDataBinding.safeUnbox(bool3);
                    if (j5 != 0) {
                        if (zSafeUnbox2) {
                            j8 = 1048576;
                        } else {
                            j8 = 524288;
                        }
                        j |= j8;
                    }
                    if (zSafeUnbox2) {
                        context = this.w.getContext();
                        i6 = R.drawable.ic_mine_login_vp;
                    } else {
                        context = this.w.getContext();
                        i6 = R.drawable.ic_mine_nologin_vp;
                    }
                    drawable4 = AppCompatResources.getDrawable(context, i6);
                } else {
                    drawable3 = drawable3;
                    drawable4 = null;
                }
                j6 = j & 400;
                drawable2 = drawable4;
                if (j6 != 0) {
                    if (mineviewmodel != null) {
                        observableField4 = mineviewmodel.p;
                    } else {
                        observableField4 = null;
                    }
                    updateRegistration(4, observableField4);
                    if (observableField4 != null) {
                        bool2 = (Boolean) observableField4.get();
                    } else {
                        bool2 = null;
                    }
                    zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
                    if (j6 != 0) {
                        if (zSafeUnbox) {
                            j7 = 4096;
                        } else {
                            j7 = 2048;
                        }
                        j |= j7;
                    }
                    if (zSafeUnbox) {
                        i5 = 8;
                    }
                    if ((j & 416) == 0) {
                        str2 = null;
                    } else {
                        if (mineviewmodel != null) {
                            observableField3 = mineviewmodel.j;
                        } else {
                            observableField3 = null;
                        }
                        updateRegistration(5, observableField3);
                        if (observableField3 != null) {
                            str2 = (String) observableField3.get();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j & 448) != 0) {
                        if (mineviewmodel != null) {
                            observableField2 = mineviewmodel.k;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(6, observableField2);
                        if (observableField2 != null) {
                            Boolean bool4 = (Boolean) observableField2.get();
                            bVar2 = bVar26;
                            str = str2;
                            i = i5;
                            bVar = bVar24;
                            bVar9 = bVar19;
                            drawable = drawable3;
                            bVar11 = bVar18;
                            bVar4 = bVar22;
                            bVar7 = bVar17;
                            bVar3 = bVar23;
                            bVar8 = bVar25;
                            bVar10 = bVar20;
                            bVar5 = bVar21;
                            bVar6 = bVar16;
                            i2 = i4;
                            bool = bool4;
                            j = j;
                        }
                    } else {
                        j = j;
                    }
                    bVar2 = bVar26;
                    j = j;
                    str = str2;
                    i = i5;
                    bVar = bVar24;
                    bVar9 = bVar19;
                    drawable = drawable3;
                    bVar11 = bVar18;
                    bVar4 = bVar22;
                    bVar7 = bVar17;
                    bVar3 = bVar23;
                    bVar8 = bVar25;
                    bVar10 = bVar20;
                    bVar5 = bVar21;
                    bVar6 = bVar16;
                    i2 = i4;
                    bool = null;
                } else {
                    z = z;
                }
                i5 = 0;
                if ((j & 416) == 0) {
                    str2 = null;
                } else {
                    if (mineviewmodel != null) {
                        observableField3 = mineviewmodel.j;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(5, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j & 448) != 0) {
                    if (mineviewmodel != null) {
                        observableField2 = mineviewmodel.k;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(6, observableField2);
                    if (observableField2 != null) {
                        Boolean bool5 = (Boolean) observableField2.get();
                        bVar2 = bVar26;
                        str = str2;
                        i = i5;
                        bVar = bVar24;
                        bVar9 = bVar19;
                        drawable = drawable3;
                        bVar11 = bVar18;
                        bVar4 = bVar22;
                        bVar7 = bVar17;
                        bVar3 = bVar23;
                        bVar8 = bVar25;
                        bVar10 = bVar20;
                        bVar5 = bVar21;
                        bVar6 = bVar16;
                        i2 = i4;
                        bool = bool5;
                        j = j;
                    }
                } else {
                    j = j;
                }
                bVar2 = bVar26;
                j = j;
                str = str2;
                i = i5;
                bVar = bVar24;
                bVar9 = bVar19;
                drawable = drawable3;
                bVar11 = bVar18;
                bVar4 = bVar22;
                bVar7 = bVar17;
                bVar3 = bVar23;
                bVar8 = bVar25;
                bVar10 = bVar20;
                bVar5 = bVar21;
                bVar6 = bVar16;
                i2 = i4;
                bool = null;
            } else {
                drawable3 = null;
                z = false;
            }
            j4 = 392;
            j5 = j & j4;
            i4 = colorFromResource;
            if (j5 != 0) {
                if (mineviewmodel != null) {
                    observableField5 = mineviewmodel.f;
                } else {
                    observableField5 = null;
                }
                updateRegistration(3, observableField5);
                if (observableField5 != null) {
                    bool3 = (Boolean) observableField5.get();
                } else {
                    bool3 = null;
                }
                zSafeUnbox2 = ViewDataBinding.safeUnbox(bool3);
                if (j5 != 0) {
                    if (zSafeUnbox2) {
                        j8 = 1048576;
                    } else {
                        j8 = 524288;
                    }
                    j |= j8;
                }
                if (zSafeUnbox2) {
                    context = this.w.getContext();
                    i6 = R.drawable.ic_mine_login_vp;
                } else {
                    context = this.w.getContext();
                    i6 = R.drawable.ic_mine_nologin_vp;
                }
                drawable4 = AppCompatResources.getDrawable(context, i6);
            } else {
                drawable3 = drawable3;
                drawable4 = null;
            }
            j6 = j & 400;
            drawable2 = drawable4;
            if (j6 != 0) {
                if (mineviewmodel != null) {
                    observableField4 = mineviewmodel.p;
                } else {
                    observableField4 = null;
                }
                updateRegistration(4, observableField4);
                if (observableField4 != null) {
                    bool2 = (Boolean) observableField4.get();
                } else {
                    bool2 = null;
                }
                zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
                if (j6 != 0) {
                    if (zSafeUnbox) {
                        j7 = 4096;
                    } else {
                        j7 = 2048;
                    }
                    j |= j7;
                }
                if (zSafeUnbox) {
                    i5 = 8;
                }
                if ((j & 416) == 0) {
                    str2 = null;
                } else {
                    if (mineviewmodel != null) {
                        observableField3 = mineviewmodel.j;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(5, observableField3);
                    if (observableField3 != null) {
                        str2 = (String) observableField3.get();
                    } else {
                        str2 = null;
                    }
                }
                if ((j & 448) != 0) {
                    if (mineviewmodel != null) {
                        observableField2 = mineviewmodel.k;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(6, observableField2);
                    if (observableField2 != null) {
                        Boolean bool6 = (Boolean) observableField2.get();
                        bVar2 = bVar26;
                        str = str2;
                        i = i5;
                        bVar = bVar24;
                        bVar9 = bVar19;
                        drawable = drawable3;
                        bVar11 = bVar18;
                        bVar4 = bVar22;
                        bVar7 = bVar17;
                        bVar3 = bVar23;
                        bVar8 = bVar25;
                        bVar10 = bVar20;
                        bVar5 = bVar21;
                        bVar6 = bVar16;
                        i2 = i4;
                        bool = bool6;
                        j = j;
                    }
                } else {
                    j = j;
                }
                bVar2 = bVar26;
                j = j;
                str = str2;
                i = i5;
                bVar = bVar24;
                bVar9 = bVar19;
                drawable = drawable3;
                bVar11 = bVar18;
                bVar4 = bVar22;
                bVar7 = bVar17;
                bVar3 = bVar23;
                bVar8 = bVar25;
                bVar10 = bVar20;
                bVar5 = bVar21;
                bVar6 = bVar16;
                i2 = i4;
                bool = null;
            } else {
                z = z;
            }
            i5 = 0;
            if ((j & 416) == 0) {
                str2 = null;
            } else {
                if (mineviewmodel != null) {
                    observableField3 = mineviewmodel.j;
                } else {
                    observableField3 = null;
                }
                updateRegistration(5, observableField3);
                if (observableField3 != null) {
                    str2 = (String) observableField3.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 448) != 0) {
                if (mineviewmodel != null) {
                    observableField2 = mineviewmodel.k;
                } else {
                    observableField2 = null;
                }
                updateRegistration(6, observableField2);
                if (observableField2 != null) {
                    Boolean bool7 = (Boolean) observableField2.get();
                    bVar2 = bVar26;
                    str = str2;
                    i = i5;
                    bVar = bVar24;
                    bVar9 = bVar19;
                    drawable = drawable3;
                    bVar11 = bVar18;
                    bVar4 = bVar22;
                    bVar7 = bVar17;
                    bVar3 = bVar23;
                    bVar8 = bVar25;
                    bVar10 = bVar20;
                    bVar5 = bVar21;
                    bVar6 = bVar16;
                    i2 = i4;
                    bool = bool7;
                    j = j;
                }
            } else {
                j = j;
            }
            bVar2 = bVar26;
            j = j;
            str = str2;
            i = i5;
            bVar = bVar24;
            bVar9 = bVar19;
            drawable = drawable3;
            bVar11 = bVar18;
            bVar4 = bVar22;
            bVar7 = bVar17;
            bVar3 = bVar23;
            bVar8 = bVar25;
            bVar10 = bVar20;
            bVar5 = bVar21;
            bVar6 = bVar16;
            i2 = i4;
            bool = null;
        } else {
            bVar = null;
            i = 0;
            bVar2 = null;
            bVar3 = null;
            bVar4 = null;
            drawable = null;
            bVar5 = null;
            bVar6 = null;
            bVar7 = null;
            bVar8 = null;
            bVar9 = null;
            bVar10 = null;
            str = null;
            i2 = 0;
            drawable2 = null;
            bool = null;
            bVar11 = null;
            z = false;
        }
        if ((j & 65536) != 0) {
            bVar12 = bVar7;
            if (mineviewmodel != null) {
                observableField = mineviewmodel.h;
                i3 = 0;
            } else {
                i3 = 0;
                observableField = null;
            }
            updateRegistration(i3, observableField);
            string = observableField != null ? (String) observableField.get() : null;
            if ((j & 8192) != 0 || mineviewmodel == null) {
                bVar13 = null;
            } else {
                bVar13 = mineviewmodel.F;
            }
            if ((j & 16384) != 0 || mineviewmodel == null) {
                bVar14 = null;
            } else {
                bVar14 = mineviewmodel.H;
            }
            j2 = j & 388;
            if (j2 != 0) {
                bVar13 = null;
            } else if (z) {
                bVar13 = bVar14;
            }
            j3 = j & 389;
            if (j3 != 0) {
                string = null;
            } else if (z) {
                string = ((FragmentMineBinding) this).g.getResources().getString(R.string.text_App_name);
            }
            if ((j & 256) != 0) {
                a.a(((FragmentMineBinding) this).a, null, R.drawable.ic_avatar_default);
            }
            if ((j & 400) != 0) {
                ((FragmentMineBinding) this).b.setVisibility(i);
            }
            if (j2 != 0) {
                z2 = false;
                rj.a.b(this.m, bVar13, false);
                ViewBindingAdapter.setBackground(((FragmentMineBinding) this).e, drawable);
            } else {
                z2 = false;
            }
            if ((j & 384) != 0) {
                rj.a.b(this.n, bVar, z2);
                rj.a.b(this.o, bVar9, z2);
                rj.a.b(this.p, bVar4, z2);
                rj.a.b(this.q, bVar8, z2);
                rj.a.b(this.r, bVar6, z2);
                rj.a.b(this.s, bVar3, z2);
                rj.a.b(this.u, bVar5, z2);
                rj.a.b(this.v, bVar10, z2);
                rj.a.b(this.y, bVar2, z2);
                rj.a.b(this.z, bVar12, z2);
                rj.a.b(this.A, bVar11, z2);
            }
            if ((448 & j) != 0) {
                rj.a.a(this.t, bool);
            }
            if ((392 & j) != 0) {
                ViewBindingAdapter.setBackground(this.w, drawable2);
            }
            if ((j & 386) != 0) {
                this.f456x.setTextColor(i2);
            }
            if ((j & 416) != 0) {
                TextViewBindingAdapter.setText(this.f456x, str);
            }
            if (j3 != 0) {
                TextViewBindingAdapter.setText(((FragmentMineBinding) this).g, string);
            }
        }
        bVar2 = bVar2;
        bVar12 = bVar7;
        if ((j & 8192) != 0) {
            bVar13 = null;
        } else {
            bVar13 = null;
        }
        if ((j & 16384) != 0) {
            bVar14 = null;
        } else {
            bVar14 = null;
        }
        j2 = j & 388;
        if (j2 != 0) {
            bVar13 = null;
        } else if (z) {
            bVar13 = bVar14;
        }
        j3 = j & 389;
        if (j3 != 0) {
            string = null;
        } else if (z) {
            string = ((FragmentMineBinding) this).g.getResources().getString(R.string.text_App_name);
        }
        if ((j & 256) != 0) {
            a.a(((FragmentMineBinding) this).a, null, R.drawable.ic_avatar_default);
        }
        if ((j & 400) != 0) {
            ((FragmentMineBinding) this).b.setVisibility(i);
        }
        if (j2 != 0) {
            z2 = false;
            rj.a.b(this.m, bVar13, false);
            ViewBindingAdapter.setBackground(((FragmentMineBinding) this).e, drawable);
        } else {
            z2 = false;
        }
        if ((j & 384) != 0) {
            rj.a.b(this.n, bVar, z2);
            rj.a.b(this.o, bVar9, z2);
            rj.a.b(this.p, bVar4, z2);
            rj.a.b(this.q, bVar8, z2);
            rj.a.b(this.r, bVar6, z2);
            rj.a.b(this.s, bVar3, z2);
            rj.a.b(this.u, bVar5, z2);
            rj.a.b(this.v, bVar10, z2);
            rj.a.b(this.y, bVar2, z2);
            rj.a.b(this.z, bVar12, z2);
            rj.a.b(this.A, bVar11, z2);
        }
        if ((448 & j) != 0) {
            rj.a.a(this.t, bool);
        }
        if ((392 & j) != 0) {
            ViewBindingAdapter.setBackground(this.w, drawable2);
        }
        if ((j & 386) != 0) {
            this.f456x.setTextColor(i2);
        }
        if ((j & 416) != 0) {
            TextViewBindingAdapter.setText(this.f456x, str);
        }
        if (j3 != 0) {
            TextViewBindingAdapter.setText(((FragmentMineBinding) this).g, string);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    public final boolean g(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    public void h(@Nullable MINEVIEWMODEL mineviewmodel) {
        ((FragmentMineBinding) this).k = mineviewmodel;
        synchronized (this) {
            this.B |= 128;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return e((ObservableField) obj, i2);
            case 1:
                return b((ObservableField) obj, i2);
            case 2:
                return c((ObservableField) obj, i2);
            case 3:
                return g((ObservableField) obj, i2);
            case 4:
                return a((ObservableField) obj, i2);
            case 5:
                return f((ObservableField) obj, i2);
            case 6:
                return d((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
