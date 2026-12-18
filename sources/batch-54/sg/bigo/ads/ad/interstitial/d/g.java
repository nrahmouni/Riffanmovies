package sg.bigo.ads.ad.interstitial.d;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.view.RealtimeBlurLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g extends b {
    public LinearLayout M;

    @Nullable
    private ImageView N;
    private ImageView O;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.d.g$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[sg.bigo.ads.ad.interstitial.b.values().length];
            a = iArr;
            try {
                iArr[sg.bigo.ads.ad.interstitial.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public g(@NonNull sg.bigo.ads.ad.b.c cVar) {
        super(cVar);
    }

    private void a(sg.bigo.ads.ad.interstitial.g gVar) {
        ImageView imageView;
        if (((b) this).y == null || (imageView = this.N) == null) {
            return;
        }
        Bitmap bitmapA = sg.bigo.ads.ad.interstitial.r.a(imageView.getContext(), ((sg.bigo.ads.ad.interstitial.t) this).c, ((a) this).u, gVar, gVar == sg.bigo.ads.ad.interstitial.g.b);
        if (bitmapA != null) {
            this.N.setVisibility(0);
            this.N.setImageBitmap(bitmapA);
        }
    }

    private void b(sg.bigo.ads.ad.interstitial.g gVar) {
        ImageView imageView;
        if (((b) this).y == null || (imageView = this.O) == null || gVar == null) {
            return;
        }
        imageView.setImageResource(gVar.c);
    }

    public final void D() {
        int iA;
        super.D();
        RealtimeBlurLinearLayout realtimeBlurLinearLayout = ((b) this).y;
        if (realtimeBlurLinearLayout == null || ((b) this).y.getMeasuredWidth() <= (iA = sg.bigo.ads.common.utils.e.a(realtimeBlurLinearLayout.getContext(), 288))) {
            return;
        }
        c(iA);
    }

    public final void E() {
        RealtimeBlurLinearLayout realtimeBlurLinearLayout = ((b) this).y;
        if (realtimeBlurLinearLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = realtimeBlurLinearLayout.getLayoutParams();
        boolean zL = L();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int measuredWidth = ((b) this).y.getMeasuredWidth();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (zL) {
                marginLayoutParams.rightMargin = -(measuredWidth + marginLayoutParams.rightMargin);
            } else {
                marginLayoutParams.leftMargin = -(measuredWidth + marginLayoutParams.leftMargin);
            }
            ((b) this).y.requestLayout();
        }
    }

    public final void F() {
        RealtimeBlurLinearLayout realtimeBlurLinearLayout = ((b) this).y;
        if (realtimeBlurLinearLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = realtimeBlurLinearLayout.getLayoutParams();
        boolean zL = L();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int measuredWidth = ((b) this).y.getMeasuredWidth();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (zL) {
                marginLayoutParams.rightMargin = -(marginLayoutParams.rightMargin + measuredWidth);
            } else {
                marginLayoutParams.leftMargin = -(marginLayoutParams.leftMargin + measuredWidth);
            }
            ((b) this).y.requestLayout();
        }
    }

    public boolean L() {
        return false;
    }

    public final void a(@NonNull ViewGroup viewGroup, @NonNull View view, sg.bigo.ads.ad.interstitial.t.a aVar, int i, int i2, int i3, @Nullable View... viewArr) {
        super.a(viewGroup, view, new sg.bigo.ads.ad.interstitial.t.a() { // from class: sg.bigo.ads.ad.interstitial.d.g.1
            public final Pair<String, String> a(@NonNull TextView textView, @Nullable String str, @Nullable String str2) {
                if (textView != null && textView.getTag() == 6 && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    textView.setVisibility(8);
                }
                return Pair.create(str, str2);
            }
        }, i, i2, i3, viewArr);
    }

    public boolean a(@NonNull sg.bigo.ads.ad.interstitial.b bVar) {
        ViewGroup.LayoutParams layoutParams;
        if (!super.a(bVar) || ((b) this).y == null) {
            return false;
        }
        boolean zL = L();
        RealtimeBlurLinearLayout realtimeBlurLinearLayout = ((b) this).y;
        if (realtimeBlurLinearLayout == null) {
            layoutParams = null;
        } else {
            ViewGroup.LayoutParams layoutParams2 = realtimeBlurLinearLayout.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                if (zL) {
                    layoutParams3.addRule(11);
                    layoutParams3.addRule(9, 0);
                } else {
                    layoutParams3.addRule(11, 0);
                    layoutParams3.addRule(9);
                }
            } else {
                if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams2).gravity = zL ? 5 : 3;
                } else if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams2).gravity = zL ? 5 : 3;
                }
            }
            layoutParams = layoutParams2;
        }
        layoutParams.width = -2;
        ((b) this).y.requestLayout();
        this.M = (LinearLayout) ((b) this).y.findViewById(R.id.inter_text_layout);
        this.N = (ImageView) ((b) this).y.findViewById(R.id.inter_star);
        this.O = (ImageView) ((b) this).y.findViewById(R.id.inter_more);
        sg.bigo.ads.ad.interstitial.g gVar = AnonymousClass3.a[bVar.ordinal()] != 1 ? sg.bigo.ads.ad.interstitial.g.b : sg.bigo.ads.ad.interstitial.g.a;
        a(gVar);
        b(gVar);
        TextView textView = ((b) this).E;
        if (textView != null) {
            sg.bigo.ads.common.utils.u.a(textView, new sg.bigo.ads.common.utils.u.a() { // from class: sg.bigo.ads.ad.interstitial.d.g.2
                public final void a(@NonNull Rect rect) {
                    g gVar2 = g.this;
                    gVar2.b(((b) gVar2).E.getLineCount());
                }
            });
        }
        return true;
    }

    public void b(int i) {
        TextView textView;
        if (i <= 1 || (textView = ((b) this).F) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void b(@NonNull sg.bigo.ads.ad.interstitial.b bVar) {
        Button button = (Button) ((b) this).y.findViewById(R.id.inter_btn_cta);
        ((b) this).G = button;
        if (button != null) {
            float fA = sg.bigo.ads.common.utils.e.a(button.getContext(), 8);
            ((b) this).G.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, null, -1));
            bVar.a(((b) this).G);
        }
    }

    public void c(int i) {
        ((b) this).y.getLayoutParams().width = i;
        ImageView imageView = this.O;
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.addRule(11);
            layoutParams.addRule(1);
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                ((RelativeLayout.LayoutParams) linearLayout.getLayoutParams()).addRule(0, this.O.getId());
            }
        }
        ((b) this).y.requestLayout();
    }

    public final void t() {
        super.t();
        if (((b) this).B != null) {
            boolean z = !L();
            ViewGroup.LayoutParams layoutParams = ((b) this).B.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (z) {
                    layoutParams2.addRule(18, 0);
                    layoutParams2.addRule(19, R.id.inter_media_layout);
                    return;
                } else {
                    layoutParams2.addRule(18, R.id.inter_media_layout);
                    layoutParams2.addRule(19, 0);
                    return;
                }
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = z ? 5 : 3;
            } else if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).gravity = z ? 5 : 3;
            }
        }
    }

    public int z() {
        return R.id.inter_component_24;
    }
}
