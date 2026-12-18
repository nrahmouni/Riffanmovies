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
import com.squareup.picasso.Dispatcher;
import i9.t2;
import oj.b;
import qj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ItemHomeContentSearchVarietyBindingImpl extends ItemHomeContentSearchVarietyBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts s = null;

    @Nullable
    public static final SparseIntArray t;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final LinearLayout l;

    @NonNull
    public final TextView m;

    @NonNull
    public final TextView n;

    @NonNull
    public final RTextView o;

    @NonNull
    public final ImageView p;

    @NonNull
    public final TextView q;
    public long r;

    public ItemHomeContentSearchVarietyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, s, t));
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.r = 8192L;
        }
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (7 != i) {
            return false;
        }
        m((t2) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.rl_top, 15);
    }

    public ItemHomeContentSearchVarietyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 12, (RoundedImageView) objArr[2], (RelativeLayout) objArr[15], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[8]);
        this.r = -1L;
        ((ItemHomeContentSearchVarietyBinding) this).a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.k = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.l = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[13];
        this.m = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[14];
        this.n = textView2;
        textView2.setTag(null);
        RTextView rTextView = (RTextView) objArr[3];
        this.o = rTextView;
        rTextView.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.p = imageView;
        imageView.setTag(null);
        TextView textView3 = (TextView) objArr[5];
        this.q = textView3;
        textView3.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).c.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).d.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).e.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).f.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).g.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).h.setTag(null);
        ((ItemHomeContentSearchVarietyBinding) this).i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 8;
        }
        return true;
    }

    public final boolean b(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 32;
        }
        return true;
    }

    public final boolean c(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 128;
        }
        return true;
    }

    public final boolean d(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 16;
        }
        return true;
    }

    public final boolean e(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 1024;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0158 */
    /* JADX WARN: Code duplicated, block: B:104:0x0160 */
    /* JADX WARN: Code duplicated, block: B:105:0x0163 */
    /* JADX WARN: Code duplicated, block: B:109:0x016e */
    /* JADX WARN: Code duplicated, block: B:110:0x0170 */
    /* JADX WARN: Code duplicated, block: B:111:0x0173 */
    /* JADX WARN: Code duplicated, block: B:114:0x017a */
    /* JADX WARN: Code duplicated, block: B:115:0x0181 */
    /* JADX WARN: Code duplicated, block: B:118:0x018a */
    /* JADX WARN: Code duplicated, block: B:119:0x018c */
    /* JADX WARN: Code duplicated, block: B:120:0x0193 */
    /* JADX WARN: Code duplicated, block: B:123:0x019d */
    /* JADX WARN: Code duplicated, block: B:124:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:129:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:130:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:133:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:134:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:138:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:139:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:140:0x01db */
    /* JADX WARN: Code duplicated, block: B:143:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:144:0x01ec */
    /* JADX WARN: Code duplicated, block: B:148:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:149:0x01fb */
    /* JADX WARN: Code duplicated, block: B:150:0x01fe */
    /* JADX WARN: Code duplicated, block: B:153:0x0206 */
    /* JADX WARN: Code duplicated, block: B:154:0x0222 */
    /* JADX WARN: Code duplicated, block: B:16:0x003e */
    /* JADX WARN: Code duplicated, block: B:25:0x0058 */
    /* JADX WARN: Code duplicated, block: B:34:0x0072 */
    /* JADX WARN: Code duplicated, block: B:43:0x008c */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:89:0x0134 */
    /* JADX WARN: Code duplicated, block: B:90:0x0136 */
    /* JADX WARN: Code duplicated, block: B:91:0x013b */
    /* JADX WARN: Code duplicated, block: B:94:0x0144 */
    /* JADX WARN: Code duplicated, block: B:95:0x014b */
    /* JADX WARN: Code duplicated, block: B:98:0x0152 */
    /* JADX WARN: Code duplicated, block: B:99:0x0154 */
    public void executeBindings() {
        long j;
        b bVar;
        int i;
        boolean z;
        int i2;
        String str;
        String vod_pic;
        b bVar2;
        b bVar3;
        String str2;
        Boolean bool;
        String str3;
        String str4;
        Drawable drawable;
        SpannableString spannableString;
        String str5;
        SpannableString spannableString2;
        SpannableString spannableString3;
        String str6;
        String str7;
        boolean z2;
        long j2;
        long j3;
        int i3;
        String str8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        int i4;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        Boolean bool2;
        boolean zSafeUnbox;
        long j4;
        b bVar4;
        RecommandVideosEntity recommandVideosEntity;
        int i5;
        int icon_type;
        synchronized (this) {
            j = this.r;
            this.r = 0L;
        }
        t2 t2Var = ((ItemHomeContentSearchVarietyBinding) this).j;
        if ((16383 & j) != 0) {
            if ((j & 12289) == 0) {
                str6 = null;
            } else {
                ObservableField observableField7 = t2Var != null ? t2Var.f : null;
                updateRegistration(0, observableField7);
                if (observableField7 != null) {
                    str6 = (String) observableField7.get();
                } else {
                    str6 = null;
                }
            }
            if ((j & 12290) == 0) {
                str7 = null;
            } else {
                ObservableField observableField8 = t2Var != null ? t2Var.h : null;
                updateRegistration(1, observableField8);
                if (observableField8 != null) {
                    str7 = (String) observableField8.get();
                } else {
                    str7 = null;
                }
            }
            if ((j & 12292) == 0) {
                str2 = null;
            } else {
                ObservableField observableField9 = t2Var != null ? t2Var.k : null;
                updateRegistration(2, observableField9);
                if (observableField9 != null) {
                    str2 = (String) observableField9.get();
                } else {
                    str2 = null;
                }
            }
            if ((j & 12296) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField10 = t2Var != null ? t2Var.j : null;
                updateRegistration(3, observableField10);
                if (observableField10 != null) {
                    spannableString = (SpannableString) observableField10.get();
                } else {
                    spannableString = null;
                }
            }
            if ((j & 12304) == 0) {
                spannableString2 = null;
            } else {
                ObservableField observableField11 = t2Var != null ? t2Var.g : null;
                updateRegistration(4, observableField11);
                if (observableField11 != null) {
                    spannableString2 = (SpannableString) observableField11.get();
                } else {
                    spannableString2 = null;
                }
            }
            long j5 = j & 12288;
            if (j5 != 0) {
                if (t2Var != null) {
                    drawable = t2Var.o;
                    bVar4 = t2Var.u;
                    recommandVideosEntity = t2Var.d;
                    bVar2 = t2Var.t;
                    bVar3 = t2Var.s;
                } else {
                    bVar4 = null;
                    recommandVideosEntity = null;
                    bVar2 = null;
                    bVar3 = null;
                    drawable = null;
                }
                if (recommandVideosEntity != null) {
                    int type_pid = recommandVideosEntity.getType_pid();
                    vod_pic = recommandVideosEntity.getVod_pic();
                    icon_type = recommandVideosEntity.getIcon_type();
                    i5 = type_pid;
                } else {
                    i5 = 0;
                    icon_type = 0;
                    vod_pic = null;
                }
                boolean z3 = i5 != 1;
                boolean z4 = icon_type == 0;
                if (j5 != 0) {
                    j |= z4 ? 32768L : 16384L;
                }
                i2 = z4 ? 8 : 0;
                j2 = 12320;
                z2 = z3;
                bVar = bVar4;
            } else {
                bVar = null;
                z2 = false;
                i2 = 0;
                bVar2 = null;
                bVar3 = null;
                drawable = null;
                j2 = 12320;
                vod_pic = null;
            }
            if ((j & j2) != 0) {
                ObservableField observableField12 = t2Var != null ? t2Var.i : null;
                updateRegistration(5, observableField12);
                str5 = observableField12 != null ? (String) observableField12.get() : null;
                j3 = j & 12352;
                if (j3 != 0) {
                    if (t2Var != null) {
                        observableField6 = t2Var.r;
                    } else {
                        observableField6 = null;
                    }
                    updateRegistration(6, observableField6);
                    if (observableField6 != null) {
                        bool2 = (Boolean) observableField6.get();
                    } else {
                        bool2 = null;
                    }
                    zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
                    if (j3 != 0) {
                        if (zSafeUnbox) {
                            j4 = 131072;
                        } else {
                            j4 = 65536;
                        }
                        j |= j4;
                    }
                    if (zSafeUnbox) {
                        i3 = 8;
                    }
                    if ((j & 12416) == 0) {
                        str8 = null;
                    } else {
                        if (t2Var != null) {
                            observableField5 = t2Var.q;
                        } else {
                            observableField5 = null;
                        }
                        updateRegistration(7, observableField5);
                        if (observableField5 != null) {
                            str8 = (String) observableField5.get();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j & 12544) != 0) {
                        if (t2Var != null) {
                            observableField4 = t2Var.l;
                            i4 = 8;
                        } else {
                            i4 = 8;
                            observableField4 = null;
                        }
                        updateRegistration(i4, observableField4);
                        str = observableField4 != null ? (String) observableField4.get() : null;
                        if ((j & 12800) != 0) {
                            if (t2Var != null) {
                                observableField3 = t2Var.n;
                            } else {
                                observableField3 = null;
                            }
                            updateRegistration(9, observableField3);
                            str4 = observableField3 != null ? (String) observableField3.get() : null;
                            if ((j & 13312) != 0) {
                                if (t2Var != null) {
                                    observableField2 = t2Var.m;
                                } else {
                                    observableField2 = null;
                                }
                                updateRegistration(10, observableField2);
                                Boolean bool3 = observableField2 != null ? (Boolean) observableField2.get() : null;
                                if ((j & 14336) == 0) {
                                    spannableString3 = null;
                                } else {
                                    if (t2Var != null) {
                                        observableField = t2Var.e;
                                    } else {
                                        observableField = null;
                                    }
                                    updateRegistration(11, observableField);
                                    if (observableField != null) {
                                        spannableString3 = (SpannableString) observableField.get();
                                    } else {
                                        spannableString3 = null;
                                    }
                                }
                                bool = bool3;
                                str3 = str8;
                                i = i3;
                                z = z2;
                            } else {
                                str4 = str4;
                            }
                            if ((j & 14336) == 0) {
                                spannableString3 = null;
                            } else {
                                if (t2Var != null) {
                                    observableField = t2Var.e;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    spannableString3 = (SpannableString) observableField.get();
                                } else {
                                    spannableString3 = null;
                                }
                            }
                            bool = bool3;
                            str3 = str8;
                            i = i3;
                            z = z2;
                        } else {
                            str = str;
                        }
                        if ((j & 13312) != 0) {
                            if (t2Var != null) {
                                observableField2 = t2Var.m;
                            } else {
                                observableField2 = null;
                            }
                            updateRegistration(10, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j & 14336) == 0) {
                                spannableString3 = null;
                            } else {
                                if (t2Var != null) {
                                    observableField = t2Var.e;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    spannableString3 = (SpannableString) observableField.get();
                                } else {
                                    spannableString3 = null;
                                }
                            }
                            bool = bool3;
                            str3 = str8;
                            i = i3;
                            z = z2;
                        } else {
                            str4 = str4;
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        i3 = i3;
                    }
                    if ((j & 12800) != 0) {
                        if (t2Var != null) {
                            observableField3 = t2Var.n;
                        } else {
                            observableField3 = null;
                        }
                        updateRegistration(9, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j & 13312) != 0) {
                            if (t2Var != null) {
                                observableField2 = t2Var.m;
                            } else {
                                observableField2 = null;
                            }
                            updateRegistration(10, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j & 14336) == 0) {
                                spannableString3 = null;
                            } else {
                                if (t2Var != null) {
                                    observableField = t2Var.e;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    spannableString3 = (SpannableString) observableField.get();
                                } else {
                                    spannableString3 = null;
                                }
                            }
                            bool = bool3;
                            str3 = str8;
                            i = i3;
                            z = z2;
                        } else {
                            str4 = str4;
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str = str;
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    z2 = z2;
                }
                i3 = 0;
                if ((j & 12416) == 0) {
                    str8 = null;
                } else {
                    if (t2Var != null) {
                        observableField5 = t2Var.q;
                    } else {
                        observableField5 = null;
                    }
                    updateRegistration(7, observableField5);
                    if (observableField5 != null) {
                        str8 = (String) observableField5.get();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & 12544) != 0) {
                    if (t2Var != null) {
                        observableField4 = t2Var.l;
                        i4 = 8;
                    } else {
                        i4 = 8;
                        observableField4 = null;
                    }
                    updateRegistration(i4, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j & 12800) != 0) {
                        if (t2Var != null) {
                            observableField3 = t2Var.n;
                        } else {
                            observableField3 = null;
                        }
                        updateRegistration(9, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j & 13312) != 0) {
                            if (t2Var != null) {
                                observableField2 = t2Var.m;
                            } else {
                                observableField2 = null;
                            }
                            updateRegistration(10, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j & 14336) == 0) {
                                spannableString3 = null;
                            } else {
                                if (t2Var != null) {
                                    observableField = t2Var.e;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    spannableString3 = (SpannableString) observableField.get();
                                } else {
                                    spannableString3 = null;
                                }
                            }
                            bool = bool3;
                            str3 = str8;
                            i = i3;
                            z = z2;
                        } else {
                            str4 = str4;
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str = str;
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    i3 = i3;
                }
                if ((j & 12800) != 0) {
                    if (t2Var != null) {
                        observableField3 = t2Var.n;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(9, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str = str;
                }
                if ((j & 13312) != 0) {
                    if (t2Var != null) {
                        observableField2 = t2Var.m;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str4 = str4;
                }
                if ((j & 14336) == 0) {
                    spannableString3 = null;
                } else {
                    if (t2Var != null) {
                        observableField = t2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        spannableString3 = (SpannableString) observableField.get();
                    } else {
                        spannableString3 = null;
                    }
                }
                bool = bool3;
                str3 = str8;
                i = i3;
                z = z2;
            } else {
                bVar = bVar;
            }
            j3 = j & 12352;
            if (j3 != 0) {
                if (t2Var != null) {
                    observableField6 = t2Var.r;
                } else {
                    observableField6 = null;
                }
                updateRegistration(6, observableField6);
                if (observableField6 != null) {
                    bool2 = (Boolean) observableField6.get();
                } else {
                    bool2 = null;
                }
                zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
                if (j3 != 0) {
                    if (zSafeUnbox) {
                        j4 = 131072;
                    } else {
                        j4 = 65536;
                    }
                    j |= j4;
                }
                if (zSafeUnbox) {
                    i3 = 8;
                }
                if ((j & 12416) == 0) {
                    str8 = null;
                } else {
                    if (t2Var != null) {
                        observableField5 = t2Var.q;
                    } else {
                        observableField5 = null;
                    }
                    updateRegistration(7, observableField5);
                    if (observableField5 != null) {
                        str8 = (String) observableField5.get();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & 12544) != 0) {
                    if (t2Var != null) {
                        observableField4 = t2Var.l;
                        i4 = 8;
                    } else {
                        i4 = 8;
                        observableField4 = null;
                    }
                    updateRegistration(i4, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j & 12800) != 0) {
                        if (t2Var != null) {
                            observableField3 = t2Var.n;
                        } else {
                            observableField3 = null;
                        }
                        updateRegistration(9, observableField3);
                        if (observableField3 != null) {
                        }
                        if ((j & 13312) != 0) {
                            if (t2Var != null) {
                                observableField2 = t2Var.m;
                            } else {
                                observableField2 = null;
                            }
                            updateRegistration(10, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j & 14336) == 0) {
                                spannableString3 = null;
                            } else {
                                if (t2Var != null) {
                                    observableField = t2Var.e;
                                } else {
                                    observableField = null;
                                }
                                updateRegistration(11, observableField);
                                if (observableField != null) {
                                    spannableString3 = (SpannableString) observableField.get();
                                } else {
                                    spannableString3 = null;
                                }
                            }
                            bool = bool3;
                            str3 = str8;
                            i = i3;
                            z = z2;
                        } else {
                            str4 = str4;
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str = str;
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    i3 = i3;
                }
                if ((j & 12800) != 0) {
                    if (t2Var != null) {
                        observableField3 = t2Var.n;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(9, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str = str;
                }
                if ((j & 13312) != 0) {
                    if (t2Var != null) {
                        observableField2 = t2Var.m;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str4 = str4;
                }
                if ((j & 14336) == 0) {
                    spannableString3 = null;
                } else {
                    if (t2Var != null) {
                        observableField = t2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        spannableString3 = (SpannableString) observableField.get();
                    } else {
                        spannableString3 = null;
                    }
                }
                bool = bool3;
                str3 = str8;
                i = i3;
                z = z2;
            } else {
                z2 = z2;
            }
            i3 = 0;
            if ((j & 12416) == 0) {
                str8 = null;
            } else {
                if (t2Var != null) {
                    observableField5 = t2Var.q;
                } else {
                    observableField5 = null;
                }
                updateRegistration(7, observableField5);
                if (observableField5 != null) {
                    str8 = (String) observableField5.get();
                } else {
                    str8 = null;
                }
            }
            if ((j & 12544) != 0) {
                if (t2Var != null) {
                    observableField4 = t2Var.l;
                    i4 = 8;
                } else {
                    i4 = 8;
                    observableField4 = null;
                }
                updateRegistration(i4, observableField4);
                if (observableField4 != null) {
                }
                if ((j & 12800) != 0) {
                    if (t2Var != null) {
                        observableField3 = t2Var.n;
                    } else {
                        observableField3 = null;
                    }
                    updateRegistration(9, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j & 13312) != 0) {
                        if (t2Var != null) {
                            observableField2 = t2Var.m;
                        } else {
                            observableField2 = null;
                        }
                        updateRegistration(10, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j & 14336) == 0) {
                            spannableString3 = null;
                        } else {
                            if (t2Var != null) {
                                observableField = t2Var.e;
                            } else {
                                observableField = null;
                            }
                            updateRegistration(11, observableField);
                            if (observableField != null) {
                                spannableString3 = (SpannableString) observableField.get();
                            } else {
                                spannableString3 = null;
                            }
                        }
                        bool = bool3;
                        str3 = str8;
                        i = i3;
                        z = z2;
                    } else {
                        str4 = str4;
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str = str;
                }
                if ((j & 13312) != 0) {
                    if (t2Var != null) {
                        observableField2 = t2Var.m;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str4 = str4;
                }
                if ((j & 14336) == 0) {
                    spannableString3 = null;
                } else {
                    if (t2Var != null) {
                        observableField = t2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        spannableString3 = (SpannableString) observableField.get();
                    } else {
                        spannableString3 = null;
                    }
                }
                bool = bool3;
                str3 = str8;
                i = i3;
                z = z2;
            } else {
                i3 = i3;
            }
            if ((j & 12800) != 0) {
                if (t2Var != null) {
                    observableField3 = t2Var.n;
                } else {
                    observableField3 = null;
                }
                updateRegistration(9, observableField3);
                if (observableField3 != null) {
                }
                if ((j & 13312) != 0) {
                    if (t2Var != null) {
                        observableField2 = t2Var.m;
                    } else {
                        observableField2 = null;
                    }
                    updateRegistration(10, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j & 14336) == 0) {
                        spannableString3 = null;
                    } else {
                        if (t2Var != null) {
                            observableField = t2Var.e;
                        } else {
                            observableField = null;
                        }
                        updateRegistration(11, observableField);
                        if (observableField != null) {
                            spannableString3 = (SpannableString) observableField.get();
                        } else {
                            spannableString3 = null;
                        }
                    }
                    bool = bool3;
                    str3 = str8;
                    i = i3;
                    z = z2;
                } else {
                    str4 = str4;
                }
                if ((j & 14336) == 0) {
                    spannableString3 = null;
                } else {
                    if (t2Var != null) {
                        observableField = t2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        spannableString3 = (SpannableString) observableField.get();
                    } else {
                        spannableString3 = null;
                    }
                }
                bool = bool3;
                str3 = str8;
                i = i3;
                z = z2;
            } else {
                str = str;
            }
            if ((j & 13312) != 0) {
                if (t2Var != null) {
                    observableField2 = t2Var.m;
                } else {
                    observableField2 = null;
                }
                updateRegistration(10, observableField2);
                if (observableField2 != null) {
                }
                if ((j & 14336) == 0) {
                    spannableString3 = null;
                } else {
                    if (t2Var != null) {
                        observableField = t2Var.e;
                    } else {
                        observableField = null;
                    }
                    updateRegistration(11, observableField);
                    if (observableField != null) {
                        spannableString3 = (SpannableString) observableField.get();
                    } else {
                        spannableString3 = null;
                    }
                }
                bool = bool3;
                str3 = str8;
                i = i3;
                z = z2;
            } else {
                str4 = str4;
            }
            if ((j & 14336) == 0) {
                spannableString3 = null;
            } else {
                if (t2Var != null) {
                    observableField = t2Var.e;
                } else {
                    observableField = null;
                }
                updateRegistration(11, observableField);
                if (observableField != null) {
                    spannableString3 = (SpannableString) observableField.get();
                } else {
                    spannableString3 = null;
                }
            }
            bool = bool3;
            str3 = str8;
            i = i3;
            z = z2;
        } else {
            bVar = null;
            i = 0;
            z = false;
            i2 = 0;
            str = null;
            vod_pic = null;
            bVar2 = null;
            bVar3 = null;
            str2 = null;
            bool = null;
            str3 = null;
            str4 = null;
            drawable = null;
            spannableString = null;
            str5 = null;
            spannableString2 = null;
            spannableString3 = null;
            str6 = null;
            str7 = null;
        }
        if ((j & 12288) != 0) {
            a.a(((ItemHomeContentSearchVarietyBinding) this).a, vod_pic, R.drawable.ic_video_default);
            rj.a.b(this.l, bVar3, false);
            rj.a.b(this.m, bVar2, false);
            rj.a.b(this.n, bVar, false);
            this.p.setVisibility(i2);
            ImageViewBindingAdapter.setImageDrawable(this.p, drawable);
            rj.a.a(this.q, Boolean.valueOf(z));
            rj.a.b(((ItemHomeContentSearchVarietyBinding) this).g, bVar3, false);
        }
        if ((j & 12292) != 0) {
            TextViewBindingAdapter.setText(this.m, str2);
        }
        if ((j & 12544) != 0) {
            TextViewBindingAdapter.setText(this.n, str);
        }
        if ((j & 13312) != 0) {
            rj.a.a(this.n, bool);
        }
        if ((j & 12416) != 0) {
            TextViewBindingAdapter.setText(this.o, str3);
        }
        if ((12352 & j) != 0) {
            this.o.setVisibility(i);
        }
        if ((12800 & j) != 0) {
            TextViewBindingAdapter.setText(this.q, str4);
        }
        if ((j & 12296) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).c, spannableString);
        }
        if ((12320 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).d, str5);
        }
        if ((12304 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).e, spannableString2);
        }
        if ((14336 & j) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).f, spannableString3);
        }
        if ((j & 12289) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).h, str6);
        }
        if ((j & 12290) != 0) {
            TextViewBindingAdapter.setText(((ItemHomeContentSearchVarietyBinding) this).i, str7);
        }
    }

    public final boolean f(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 4;
        }
        return true;
    }

    public final boolean g(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 256;
        }
        return true;
    }

    public final boolean h(ObservableField<SpannableString> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 2048;
        }
        return true;
    }

    public final boolean i(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 512;
        }
        return true;
    }

    public final boolean j(ObservableField<Boolean> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 64;
        }
        return true;
    }

    public final boolean k(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 1;
        }
        return true;
    }

    public final boolean l(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.r |= 2;
        }
        return true;
    }

    public void m(@Nullable t2 t2Var) {
        ((ItemHomeContentSearchVarietyBinding) this).j = t2Var;
        synchronized (this) {
            this.r |= 4096;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return k((ObservableField) obj, i2);
            case 1:
                return l((ObservableField) obj, i2);
            case 2:
                return f((ObservableField) obj, i2);
            case 3:
                return a((ObservableField) obj, i2);
            case 4:
                return d((ObservableField) obj, i2);
            case Dispatcher.HUNTER_RETRY /* 5 */:
                return b((ObservableField) obj, i2);
            case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                return j((ObservableField) obj, i2);
            case Dispatcher.HUNTER_DELAY_NEXT_BATCH /* 7 */:
                return c((ObservableField) obj, i2);
            case 8:
                return g((ObservableField) obj, i2);
            case Dispatcher.NETWORK_STATE_CHANGE /* 9 */:
                return i((ObservableField) obj, i2);
            case 10:
                return e((ObservableField) obj, i2);
            case Dispatcher.TAG_PAUSE /* 11 */:
                return h((ObservableField) obj, i2);
            default:
                return false;
        }
    }
}
