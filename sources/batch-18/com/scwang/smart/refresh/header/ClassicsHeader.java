package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.classics.R;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import lb.d;
import lb.f;
import pb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements d {
    public static final int H = R.id.srl_classics_update;
    public static String I = null;
    public static String J = null;
    public static String K = null;
    public static String L = null;
    public static String M = null;
    public static String N = null;
    public static String O = null;
    public static String P = null;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String t;
    public Date u;
    public TextView v;
    public SharedPreferences w;
    public DateFormat x;
    public boolean y;
    public String z;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        FragmentManager supportFragmentManager;
        super(context, attributeSet, 0);
        this.t = "LAST_UPDATE_TIME";
        this.y = true;
        View.inflate(context, R.layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        ((ClassicsAbstract) this).e = imageView;
        TextView textView = (TextView) findViewById(R.id.srl_classics_update);
        this.v = textView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        ((ClassicsAbstract) this).f = imageView2;
        ((ClassicsAbstract) this).d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextTimeMarginTop, b.c(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlDrawableMarginRight, b.c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = R.styleable.ClassicsHeader_srlDrawableArrowSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = R.styleable.ClassicsHeader_srlDrawableProgressSize;
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = R.styleable.ClassicsHeader_srlDrawableSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        ((ClassicsAbstract) this).m = typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsHeader_srlFinishDuration, ((ClassicsAbstract) this).m);
        this.y = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ClassicsHeader_srlEnableLastTime, this.y);
        ((ob.b) this).b = mb.b.i[typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, ((ob.b) this).b.a)];
        int i6 = R.styleable.ClassicsHeader_srlDrawableArrow;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            ((ClassicsAbstract) this).e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i6));
        } else if (((ClassicsAbstract) this).e.getDrawable() == null) {
            kb.a aVar = new kb.a();
            ((ClassicsAbstract) this).h = aVar;
            aVar.a(-10066330);
            ((ClassicsAbstract) this).e.setImageDrawable(((ClassicsAbstract) this).h);
        }
        int i7 = R.styleable.ClassicsHeader_srlDrawableProgress;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            ((ClassicsAbstract) this).f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i7));
        } else if (((ClassicsAbstract) this).f.getDrawable() == null) {
            jb.b bVar = new jb.b();
            ((ClassicsAbstract) this).i = bVar;
            bVar.a(-10066330);
            ((ClassicsAbstract) this).f.setImageDrawable(((ClassicsAbstract) this).i);
        }
        int i8 = R.styleable.ClassicsHeader_srlTextSizeTitle;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            ((ClassicsAbstract) this).d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(i8, b.c(16.0f)));
        }
        int i9 = R.styleable.ClassicsHeader_srlTextSizeTime;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            this.v.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(i9, b.c(12.0f)));
        }
        int i10 = R.styleable.ClassicsHeader_srlPrimaryColor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            super.t(typedArrayObtainStyledAttributes.getColor(i10, 0));
        }
        int i11 = R.styleable.ClassicsHeader_srlAccentColor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            s(typedArrayObtainStyledAttributes.getColor(i11, 0));
        }
        int i12 = R.styleable.ClassicsHeader_srlTextPulling;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.z = typedArrayObtainStyledAttributes.getString(i12);
        } else {
            String str = I;
            if (str != null) {
                this.z = str;
            } else {
                this.z = context.getString(R.string.srl_header_pulling);
            }
        }
        int i13 = R.styleable.ClassicsHeader_srlTextLoading;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.B = typedArrayObtainStyledAttributes.getString(i13);
        } else {
            String str2 = K;
            if (str2 != null) {
                this.B = str2;
            } else {
                this.B = context.getString(R.string.srl_header_loading);
            }
        }
        int i14 = R.styleable.ClassicsHeader_srlTextRelease;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.C = typedArrayObtainStyledAttributes.getString(i14);
        } else {
            String str3 = L;
            if (str3 != null) {
                this.C = str3;
            } else {
                this.C = context.getString(R.string.srl_header_release);
            }
        }
        int i15 = R.styleable.ClassicsHeader_srlTextFinish;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.D = typedArrayObtainStyledAttributes.getString(i15);
        } else {
            String str4 = M;
            if (str4 != null) {
                this.D = str4;
            } else {
                this.D = context.getString(R.string.srl_header_finish);
            }
        }
        int i16 = R.styleable.ClassicsHeader_srlTextFailed;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.E = typedArrayObtainStyledAttributes.getString(i16);
        } else {
            String str5 = N;
            if (str5 != null) {
                this.E = str5;
            } else {
                this.E = context.getString(R.string.srl_header_failed);
            }
        }
        int i17 = R.styleable.ClassicsHeader_srlTextSecondary;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            this.G = typedArrayObtainStyledAttributes.getString(i17);
        } else {
            String str6 = P;
            if (str6 != null) {
                this.G = str6;
            } else {
                this.G = context.getString(R.string.srl_header_secondary);
            }
        }
        int i18 = R.styleable.ClassicsHeader_srlTextRefreshing;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            this.A = typedArrayObtainStyledAttributes.getString(i18);
        } else {
            String str7 = J;
            if (str7 != null) {
                this.A = str7;
            } else {
                this.A = context.getString(R.string.srl_header_refreshing);
            }
        }
        int i19 = R.styleable.ClassicsHeader_srlTextUpdate;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            this.F = typedArrayObtainStyledAttributes.getString(i19);
        } else {
            String str8 = O;
            if (str8 != null) {
                this.F = str8;
            } else {
                this.F = context.getString(R.string.srl_header_update);
            }
        }
        this.x = new SimpleDateFormat(this.F, Locale.getDefault());
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.y ? 0 : 8);
        ((ClassicsAbstract) this).d.setText(isInEditMode() ? this.A : this.z);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                w(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.t += context.getClass().getName();
        this.w = context.getSharedPreferences("ClassicsHeader", 0);
        w(new Date(this.w.getLong(this.t, System.currentTimeMillis())));
    }

    public int c(@NonNull f fVar, boolean z) {
        if (z) {
            ((ClassicsAbstract) this).d.setText(this.D);
            if (this.u != null) {
                w(new Date());
            }
        } else {
            ((ClassicsAbstract) this).d.setText(this.E);
        }
        return super.c(fVar, z);
    }

    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = ((ClassicsAbstract) this).e;
        TextView textView = this.v;
        switch (a.a[refreshState2.ordinal()]) {
            case 1:
                textView.setVisibility(this.y ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                ((ClassicsAbstract) this).d.setText(this.A);
                imageView.setVisibility(8);
                return;
            case 5:
                ((ClassicsAbstract) this).d.setText(this.C);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                ((ClassicsAbstract) this).d.setText(this.G);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.y ? 4 : 8);
                ((ClassicsAbstract) this).d.setText(this.B);
                return;
            default:
                return;
        }
        ((ClassicsAbstract) this).d.setText(this.z);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public ClassicsHeader s(@ColorInt int i) {
        this.v.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.s(i);
    }

    public ClassicsHeader w(Date date) {
        this.u = date;
        this.v.setText(this.x.format(date));
        if (this.w != null && !isInEditMode()) {
            this.w.edit().putLong(this.t, date.getTime()).apply();
        }
        return this;
    }
}
