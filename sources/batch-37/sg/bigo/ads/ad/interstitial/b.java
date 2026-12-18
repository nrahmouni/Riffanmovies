package sg.bigo.ads.ad.interstitial;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Init of enum field 'b' uses external variables
	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public static final b a;
    public static final b b;
    public static final b c;
    public static final b d;
    public static final b e;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ b[] f24p;

    @ColorInt
    public final int f;

    @ColorInt
    public final int g;
    private final int h;

    @Nullable
    private final sg.bigo.ads.common.ab.b i;
    private final int j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @ColorInt
    private final int f25l;

    @ColorInt
    private final int m;
    private final int n;
    private final int o;

    static {
        b bVar = new b("WHITE", 0, null, d.b, -10525849, 2, 1, 1);
        a = bVar;
        sg.bigo.ads.common.ab.b bVarA = sg.bigo.ads.common.ab.b.a(1, 1, sg.bigo.ads.common.w.b.a(-16777216, 0.3f));
        int i = d.a;
        b bVar2 = new b("DKGRAY_TRANSLUCENT", 1, bVarA, i, i, 0, 2, 2);
        b = bVar2;
        sg.bigo.ads.common.ab.b bVarA2 = sg.bigo.ads.common.ab.b.a(1, 1, sg.bigo.ads.common.w.b.a(-16777216, 0.3f));
        int i2 = d.a;
        b bVar3 = new b("MAIN_COLOR_TRANSLUCENT", 2, bVarA2, i2, i2, 0, 2, 2);
        c = bVar3;
        sg.bigo.ads.common.ab.b bVarA3 = sg.bigo.ads.common.ab.b.a(4, 2, sg.bigo.ads.common.w.b.a(-16777216, 0.3f));
        int i3 = d.a;
        b bVar4 = new b("LTGRAY_BLUR", 3, bVarA3, i3, i3, 0, 2, 2);
        d = bVar4;
        sg.bigo.ads.common.ab.b bVarA4 = sg.bigo.ads.common.ab.b.a(4, 2, sg.bigo.ads.common.w.b.a(-16777216, 0.3f));
        int i4 = d.a;
        b bVar5 = new b("MAIN_COLOR_BLUR", 4, bVarA4, i4, i4, 0, 2, 2);
        e = bVar5;
        f24p = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    /* JADX WARN: Incorrect types in method signature: (Lsg/bigo/ads/common/ab/b;IIIIIII)V */
    private b(String str, int i, @Nullable sg.bigo.ads.common.ab.b bVar, int i2, int i3, int i4, int i5, int i6) {
        super(str, i);
        this.i = bVar;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.j = i5;
        this.k = i6;
        this.f25l = -1;
        this.m = 134217728;
        this.n = 1;
        this.o = 8;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f24p.clone();
    }

    public final void a(View view) {
        if (view != null) {
            sg.bigo.ads.common.e.a.a(view, sg.bigo.ads.common.utils.e.a(view.getContext(), this.j));
        }
    }

    public final void a(TextView textView, TextView textView2) {
        if (textView == null && textView2 == null) {
            return;
        }
        Context context = null;
        if (textView != null) {
            context = textView.getContext();
            textView.setTextColor(this.f);
        }
        if (textView2 != null) {
            if (context == null) {
                context = textView2.getContext();
            }
            textView2.setTextColor(this.g);
        }
        sg.bigo.ads.common.ab.b bVar = this.i;
        if (bVar == null) {
            if (textView != null) {
                textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
            if (textView2 != null) {
                textView2.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            return;
        }
        int iA = sg.bigo.ads.common.utils.e.a(context, bVar.a);
        int iA2 = sg.bigo.ads.common.utils.e.a(context, bVar.b);
        int iA3 = sg.bigo.ads.common.utils.e.a(context, bVar.c);
        if (textView != null) {
            textView.setShadowLayer(iA, iA2, iA3, bVar.d);
        }
        if (textView2 != null) {
            textView2.setShadowLayer(iA, iA2, iA3, bVar.d);
        }
    }

    public final void a(RoundedImageView roundedImageView) {
        if (roundedImageView == null) {
            return;
        }
        roundedImageView.setCornerRadius(sg.bigo.ads.common.utils.e.a(roundedImageView.getContext(), this.o));
    }

    public final void b(View view) {
        if (view != null) {
            sg.bigo.ads.common.e.a.a(view, sg.bigo.ads.common.utils.e.a(view.getContext(), this.h));
        }
    }
}
