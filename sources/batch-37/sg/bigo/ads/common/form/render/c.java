package sg.bigo.ads.common.form.render;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.api.a.e;
import sg.bigo.ads.api.a.f;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.HeightScrollView;
import sg.bigo.ads.common.view.MixtureTextView;
import sg.bigo.ads.common.view.PrivacyCheckBox;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.c$1, reason: invalid class name */
    public static class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ a b;

        public AnonymousClass1(View view, a aVar) {
            this.a = view;
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            u.b(this.a);
            a aVar = this.b;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.c$2, reason: invalid class name */
    public static class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ e d;
        public final /* synthetic */ a e;

        public AnonymousClass2(View view, ViewGroup viewGroup, Context context, e eVar, a aVar) {
            this.a = view;
            this.b = viewGroup;
            this.c = context;
            this.d = eVar;
            this.e = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            u.b(this.a);
            c.a(this.b, this.c, this.d, this.e, 2);
            a aVar = this.e;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.c$3, reason: invalid class name */
    public static class AnonymousClass3 implements PrivacyCheckBox.d {
        public final /* synthetic */ TextView a;

        public AnonymousClass3(TextView textView) {
            this.a = textView;
        }

        public final void a(boolean z) {
            int i;
            if (z) {
                i = R.drawable.bigo_ad_btn_background;
            } else {
                i = sg.bigo.ads.common.form.render.a.a ? R.drawable.bigo_ad_btn_background_white_dark : R.drawable.bigo_ad_btn_background_white;
            }
            this.a.setBackgroundResource(i);
            this.a.setClickable(z);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.c$6, reason: invalid class name */
    public static class AnonymousClass6 implements HeightScrollView.a {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ int b;

        public AnonymousClass6(FrameLayout frameLayout, int i) {
            this.a = frameLayout;
            this.b = i;
        }

        public final void a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
            marginLayoutParams.topMargin = this.b - i;
            this.a.setLayoutParams(marginLayoutParams);
        }
    }

    public interface a {
        void a();

        void a(String str);

        void b();

        void b(int i);

        void b(String str);

        void c();

        void c(String str);
    }

    private static double a(int i, int i2) {
        if (i2 == 0) {
            return 1.0d;
        }
        double d = ((double) i) / ((double) i2);
        if (d < 0.25d || d > 1.0d) {
            return d < 0.25d ? 0.25d : 1.0d;
        }
        return d;
    }

    public static int a(@NonNull Context context, @NonNull e eVar) {
        f fVarJ = eVar.j();
        if (fVarJ == null) {
            return 0;
        }
        return (int) (((double) context.getResources().getDisplayMetrics().widthPixels) * a(fVarJ.b(), fVarJ.a()));
    }

    public static PrivacyCheckBox a(@NonNull View view, @NonNull e eVar, @Nullable Map<String, Object> map, final a aVar) {
        MixtureTextView mixtureTextView = (MixtureTextView) view.findViewById(R.id.inter_form_privacy_desc);
        final PrivacyCheckBox privacyCheckBox = (PrivacyCheckBox) view.findViewById(R.id.inter_form_check_box);
        TextView textView = (TextView) view.findViewById(R.id.inter_form_privacy_notice);
        if (mixtureTextView == null || privacyCheckBox == null || textView == null) {
            return null;
        }
        textView.setText(sg.bigo.ads.common.form.a.a(textView.getContext(), R.string.bigo_ad_form_privacy_notice));
        privacyCheckBox.a(sg.bigo.ads.common.form.a.a(map));
        View viewFindViewById = view.findViewById(R.id.bigo_ad_check_box_expand);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.common.form.render.c.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PrivacyCheckBox privacyCheckBox2 = privacyCheckBox;
                    privacyCheckBox2.a(!privacyCheckBox2.a);
                }
            });
        }
        e.b bVarL = eVar.l();
        String str = bVarL != null ? bVarL.a : "";
        final String str2 = bVarL != null ? bVarL.b : "";
        String strReplace = "  ".concat(String.valueOf(sg.bigo.ads.common.utils.a.b(mixtureTextView.getContext(), R.string.bigo_ad_form_privacy_content, sg.bigo.ads.common.form.a.b))).replace("{company_name}", str);
        final SpannableString spannableString = new SpannableString(strReplace);
        String[] strArr = {str, "BIGO"};
        for (int i = 0; i < 2; i++) {
            String str3 = strArr[i];
            spannableString.setSpan(new UnderlineSpan() { // from class: sg.bigo.ads.common.form.render.FormViewHelper$5
                @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                }
            }, strReplace.lastIndexOf(str3), strReplace.lastIndexOf(str3) + str3.length(), 33);
        }
        mixtureTextView.setText(spannableString);
        mixtureTextView.setClickListener(new MixtureTextView.a() { // from class: sg.bigo.ads.common.form.render.c.5
            public final void a(UnderlineSpan underlineSpan) {
                if (aVar == null || underlineSpan == null) {
                    return;
                }
                if ("BIGO".equals(spannableString.subSequence(spannableString.getSpanStart(underlineSpan), spannableString.getSpanEnd(underlineSpan)).toString())) {
                    aVar.b("https://www.adsbigo.com/privacy.html");
                } else {
                    aVar.a(str2);
                }
            }
        });
        return privacyCheckBox;
    }

    private static void a(@NonNull View view, @NonNull e eVar, final a aVar) {
        final e.a aVarN = eVar.n();
        TextView textView = (TextView) view.findViewById(R.id.inter_feedback_title);
        if (textView != null) {
            textView.setText(aVarN.a);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.inter_feedback_dec);
        if (textView2 != null) {
            textView2.setText(aVarN.b);
        }
        Button button = (Button) view.findViewById(R.id.inter_feedback_cta);
        if (button != null) {
            button.setText(aVarN.c);
            button.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.common.form.render.c.7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.c(aVarN.d);
                    }
                }
            });
        }
    }

    public static void a(@NonNull ViewGroup viewGroup, Context context, @NonNull e eVar, a aVar, int i) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.inter_submit_success_container);
        View viewA = sg.bigo.ads.common.utils.a.a(context, sg.bigo.ads.common.form.render.a.a(7), null, false);
        if (viewGroup2 == null || viewA == null) {
            return;
        }
        u.a(viewA, viewGroup2, null, -1);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(R.id.inter_form_icon_layout);
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(4);
        }
        HeightScrollView heightScrollView = (HeightScrollView) viewGroup.findViewById(R.id.inter_form_scroll);
        if (heightScrollView != null) {
            heightScrollView.setVisibility(4);
        }
        a(viewA, eVar, aVar);
        if (aVar == null || i == 5) {
            return;
        }
        aVar.b(i);
    }
}
