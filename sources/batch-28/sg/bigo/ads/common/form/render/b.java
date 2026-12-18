package sg.bigo.ads.common.form.render;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.api.a.e;
import sg.bigo.ads.common.n.d;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.HeightScrollView;
import sg.bigo.ads.common.view.PrivacyCheckBox;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b implements sg.bigo.ads.common.form.b.a, c.a {

    @NonNull
    public final Context a;

    @NonNull
    public final e b;
    public final sg.bigo.ads.common.form.render.a.c c;
    public Button d;
    public RelativeLayout e;
    public long f;
    public int g;
    private final WeakReference<a> j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f51k;
    private boolean i = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean[] f52l = new boolean[13];
    public final Runnable h = new Runnable() { // from class: sg.bigo.ads.common.form.render.b.1
        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            RelativeLayout relativeLayout = bVar.e;
            if (relativeLayout == null || bVar.f > 0) {
                d.a(bVar.h);
                return;
            }
            if (!sg.bigo.ads.common.ab.a.a(relativeLayout, new Rect())) {
                d.a(2, b.this.h, 500L);
                return;
            }
            d.a(b.this.h);
            b.this.f = System.currentTimeMillis();
            b bVar2 = b.this;
            bVar2.a(1, bVar2.g, 0L);
        }
    };

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.b$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            d.a(2, b.this.h);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            bVar.a(12, bVar.g, System.currentTimeMillis() - b.this.f);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.common.form.render.b$3, reason: invalid class name */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View viewC;
            GradientDrawable gradientDrawable;
            b bVar = b.this;
            bVar.a(3, bVar.g, System.currentTimeMillis() - b.this.f);
            sg.bigo.ads.common.form.render.a.c cVar = b.this.c;
            if (cVar != null) {
                List list = cVar.g;
                int size = list == null ? 0 : list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        sg.bigo.ads.common.form.render.a.a aVar = (sg.bigo.ads.common.form.render.a.a) cVar.g.get(i);
                        if (aVar != null && aVar.a()) {
                            viewC = aVar.c();
                            break;
                        }
                        i++;
                    } else {
                        viewC = null;
                        break;
                    }
                }
            } else {
                viewC = null;
                break;
            }
            if (viewC != null) {
                RelativeLayout relativeLayout = b.this.e;
                HeightScrollView heightScrollView = (HeightScrollView) relativeLayout.findViewById(R.id.inter_form_scroll);
                View viewFindViewById = relativeLayout.findViewById(R.id.inter_blank_viewholder);
                int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
                if (heightScrollView != null) {
                    heightScrollView.scrollTo(0, viewC.getTop() + height);
                    return;
                }
                return;
            }
            if (b.this.c.b()) {
                b bVar2 = b.this;
                c.a(bVar2.e, bVar2.a, bVar2.b, bVar2, 1);
                return;
            }
            b bVar3 = b.this;
            RelativeLayout relativeLayout2 = bVar3.e;
            Context context = bVar3.a;
            e eVar = bVar3.b;
            ViewGroup viewGroup = (ViewGroup) relativeLayout2.findViewById(R.id.inter_privacy_notice_container);
            View viewA = sg.bigo.ads.common.utils.a.a(context, sg.bigo.ads.common.form.render.a.a(4), null, false);
            if (viewA != null && viewGroup != null) {
                u.a(viewA, viewGroup, null, -1);
                TextView textView = (TextView) viewA.findViewById(R.id.bigo_ad_form_btn_cancel);
                if (textView != null) {
                    if (context == null) {
                        gradientDrawable = null;
                    } else {
                        boolean z = sg.bigo.ads.common.form.render.a.a;
                        int i2 = z ? -14931661 : -1;
                        int i3 = z ? -10456960 : -4009768;
                        gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setStroke(sg.bigo.ads.common.utils.e.a(context, 1), i3);
                        gradientDrawable.setColor(i2);
                        gradientDrawable.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 8));
                    }
                    textView.setBackground(gradientDrawable);
                    textView.setText(sg.bigo.ads.common.form.a.a(context, R.string.bigo_ad_form_cancel));
                    textView.setOnClickListener(new c.1(viewA, bVar3));
                }
                TextView textView2 = (TextView) viewA.findViewById(R.id.bigo_ad_form_btn_agree);
                if (textView2 != null) {
                    textView2.setText(sg.bigo.ads.common.form.a.a(context, R.string.bigo_ad_form_agree));
                    textView2.setOnClickListener(new c.2(viewA, relativeLayout2, context, eVar, bVar3));
                }
                PrivacyCheckBox privacyCheckBox = (PrivacyCheckBox) viewA.findViewById(R.id.inter_form_check_box);
                if (privacyCheckBox != null && textView2 != null) {
                    privacyCheckBox.setOnCheckChangeListener(new c.3(textView2));
                }
                c.a(viewA, eVar, null, bVar3);
            }
            b bVar4 = b.this;
            bVar4.a(4, bVar4.g, System.currentTimeMillis() - b.this.f);
        }
    }

    public interface a {
        void a();

        void a(String str);
    }

    public b(@NonNull Context context, @NonNull e eVar, @Nullable Map<String, Object> map, int i, int i2, a aVar) {
        this.a = context;
        this.b = eVar;
        sg.bigo.ads.common.form.render.a.a = eVar.d() == 1;
        this.c = new sg.bigo.ads.common.form.render.a.c(eVar, map, context, this);
        this.j = new WeakReference<>(aVar);
        this.g = i;
        this.f51k = i2;
    }

    public static void a(TextView textView, @Nullable String str) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
    }

    private void d(String str) {
        if (this.j.get() != null) {
            this.j.get().a(str);
        }
    }

    public final void a() {
        Button button = this.d;
        if (button == null || this.i) {
            return;
        }
        button.setEnabled(true);
        this.d.setBackgroundResource(R.drawable.bigo_ad_btn_background);
        this.d.setTextColor(-1);
        this.i = true;
        a(2, this.g, System.currentTimeMillis() - this.f);
    }

    public final void a(int i) {
        int i2;
        if (i != 1) {
            i2 = i == 2 ? 8 : 7;
            sg.bigo.ads.common.form.a.b(this.f51k);
        }
        a(i2, this.g, System.currentTimeMillis() - this.f);
        sg.bigo.ads.common.form.a.b(this.f51k);
    }

    public final void a(int i, int i2, long j) {
        boolean[] zArr = this.f52l;
        if (i >= zArr.length || zArr[i]) {
            return;
        }
        sg.bigo.ads.core.d.b.a(i, i2, j);
        this.f52l[i] = true;
    }

    public final void a(String str) {
        a(11, this.g, System.currentTimeMillis() - this.f);
        d(str);
    }

    public final void a(Map<String, Object> map) {
        sg.bigo.ads.common.form.a.a(this.f51k, map);
    }

    public final void b() {
        a(5, this.g, System.currentTimeMillis() - this.f);
    }

    public final void b(int i) {
        if (this.j.get() != null) {
            this.j.get().a();
        }
        sg.bigo.ads.common.form.b.a().a(sg.bigo.ads.common.form.a.a(this.b, this.c.b(), this.c.a()), this, i);
    }

    public final void b(String str) {
        a(10, this.g, System.currentTimeMillis() - this.f);
        d(str);
    }

    public final void c() {
        a(6, this.g, System.currentTimeMillis() - this.f);
    }

    public final void c(String str) {
        a(9, this.g, System.currentTimeMillis() - this.f);
        d(str);
    }
}
