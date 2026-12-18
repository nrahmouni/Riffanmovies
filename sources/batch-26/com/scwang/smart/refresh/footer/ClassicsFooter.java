package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.squareup.picasso.Dispatcher;
import lb.c;
import lb.f;
import pb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements c {
    public static String B;
    public static String C;
    public static String D;
    public static String E;
    public static String F;
    public static String G;
    public static String H;
    public boolean A;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public ClassicsFooter(Context context) {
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
                a[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.A = false;
        View.inflate(context, R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        ((ClassicsAbstract) this).e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        ((ClassicsAbstract) this).f = imageView2;
        ((ClassicsAbstract) this).d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsFooter_srlDrawableMarginRight, b.c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = R.styleable.ClassicsFooter_srlDrawableArrowSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = R.styleable.ClassicsFooter_srlDrawableProgressSize;
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = R.styleable.ClassicsFooter_srlDrawableSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        ((ClassicsAbstract) this).m = typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsFooter_srlFinishDuration, ((ClassicsAbstract) this).m);
        ((ob.b) this).b = mb.b.i[typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, ((ob.b) this).b.a)];
        int i4 = R.styleable.ClassicsFooter_srlDrawableArrow;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            ((ClassicsAbstract) this).e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i4));
        } else if (((ClassicsAbstract) this).e.getDrawable() == null) {
            kb.a aVar = new kb.a();
            ((ClassicsAbstract) this).h = aVar;
            aVar.a(-10066330);
            ((ClassicsAbstract) this).e.setImageDrawable(((ClassicsAbstract) this).h);
        }
        int i5 = R.styleable.ClassicsFooter_srlDrawableProgress;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            ((ClassicsAbstract) this).f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(i5));
        } else if (((ClassicsAbstract) this).f.getDrawable() == null) {
            jb.b bVar = new jb.b();
            ((ClassicsAbstract) this).i = bVar;
            bVar.a(-10066330);
            ((ClassicsAbstract) this).f.setImageDrawable(((ClassicsAbstract) this).i);
        }
        int i6 = R.styleable.ClassicsFooter_srlTextSizeTitle;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            ((ClassicsAbstract) this).d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(i6, b.c(16.0f)));
        }
        int i7 = R.styleable.ClassicsFooter_srlPrimaryColor;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            super.t(typedArrayObtainStyledAttributes.getColor(i7, 0));
        }
        int i8 = R.styleable.ClassicsFooter_srlAccentColor;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            super.s(typedArrayObtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = R.styleable.ClassicsFooter_srlTextPulling;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            this.t = typedArrayObtainStyledAttributes.getString(i9);
        } else {
            String str = B;
            if (str != null) {
                this.t = str;
            } else {
                this.t = context.getString(R.string.srl_footer_pulling);
            }
        }
        int i10 = R.styleable.ClassicsFooter_srlTextRelease;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.u = typedArrayObtainStyledAttributes.getString(i10);
        } else {
            String str2 = C;
            if (str2 != null) {
                this.u = str2;
            } else {
                this.u = context.getString(R.string.srl_footer_release);
            }
        }
        int i11 = R.styleable.ClassicsFooter_srlTextLoading;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.v = typedArrayObtainStyledAttributes.getString(i11);
        } else {
            String str3 = D;
            if (str3 != null) {
                this.v = str3;
            } else {
                this.v = context.getString(R.string.srl_footer_loading);
            }
        }
        int i12 = R.styleable.ClassicsFooter_srlTextRefreshing;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.w = typedArrayObtainStyledAttributes.getString(i12);
        } else {
            String str4 = E;
            if (str4 != null) {
                this.w = str4;
            } else {
                this.w = context.getString(R.string.srl_footer_refreshing);
            }
        }
        int i13 = R.styleable.ClassicsFooter_srlTextFinish;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.x = typedArrayObtainStyledAttributes.getString(i13);
        } else {
            String str5 = F;
            if (str5 != null) {
                this.x = str5;
            } else {
                this.x = context.getString(R.string.srl_footer_finish);
            }
        }
        int i14 = R.styleable.ClassicsFooter_srlTextFailed;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.y = typedArrayObtainStyledAttributes.getString(i14);
        } else {
            String str6 = G;
            if (str6 != null) {
                this.y = str6;
            } else {
                this.y = context.getString(R.string.srl_footer_failed);
            }
        }
        int i15 = R.styleable.ClassicsFooter_srlTextNothing;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.z = typedArrayObtainStyledAttributes.getString(i15);
        } else {
            String str7 = H;
            if (str7 != null) {
                this.z = str7;
            } else {
                this.z = context.getString(R.string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        ((ClassicsAbstract) this).d.setText(isInEditMode() ? this.v : this.t);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public boolean b(boolean z) {
        if (this.A == z) {
            return true;
        }
        this.A = z;
        ImageView imageView = ((ClassicsAbstract) this).e;
        if (z) {
            ((ClassicsAbstract) this).d.setText(this.z);
            imageView.setVisibility(8);
            return true;
        }
        ((ClassicsAbstract) this).d.setText(this.t);
        imageView.setVisibility(0);
        return true;
    }

    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = ((ClassicsAbstract) this).e;
        if (this.A) {
            return;
        }
        switch (a.a[refreshState2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                ((ClassicsAbstract) this).d.setText(this.v);
                return;
            case Dispatcher.HUNTER_RETRY /* 5 */:
                ((ClassicsAbstract) this).d.setText(this.u);
                imageView.animate().rotation(0.0f);
                return;
            case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                ((ClassicsAbstract) this).d.setText(this.w);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        ((ClassicsAbstract) this).d.setText(this.t);
        imageView.animate().rotation(180.0f);
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (((ob.b) this).b == mb.b.f) {
            super.setPrimaryColors(iArr);
        }
    }

    public int c(@NonNull f fVar, boolean z) {
        String str;
        super.c(fVar, z);
        if (!this.A) {
            TextView textView = ((ClassicsAbstract) this).d;
            if (z) {
                str = this.x;
            } else {
                str = this.y;
            }
            textView.setText(str);
            return ((ClassicsAbstract) this).m;
        }
        return 0;
    }
}
