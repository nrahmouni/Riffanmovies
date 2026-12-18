package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.view.RoundedImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class g extends a {
    public View o;
    public RoundedImageView p;
    public TextView q;
    public TextView r;
    public Button s;

    public g(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    public void a(double d) {
        if (d <= 3.0d) {
            TextView textView = ((a) this).l;
            if (textView != null) {
                textView.setTextColor(sg.bigo.ads.common.w.b.a(sg.bigo.ads.ad.interstitial.d.b, 0.6f));
                return;
            }
            return;
        }
        TextView textView2 = ((a) this).l;
        if (textView2 != null) {
            textView2.setTextColor(sg.bigo.ads.common.w.b.a(sg.bigo.ads.ad.interstitial.d.a, 0.6f));
        }
    }

    public void a(int i) {
        Button button = (Button) ((a) this).k.findViewById(R.id.inter_btn_cta);
        this.s = button;
        if (button != null) {
            float fA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 8);
            this.s.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, (Rect) null, i));
            sg.bigo.ads.ad.interstitial.d.a(this.s, sg.bigo.ads.common.w.b.a(i));
            sg.bigo.ads.ad.interstitial.b.a.a(this.s);
        }
    }

    public void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(this.o, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.o, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).j, this.o, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
        sg.bigo.ads.ad.b.a.a(((a) this).k, 9);
        if (z2) {
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((a) this).k, 4, ((sg.bigo.ads.ad.interstitial.u) this).f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(((a) this).j, ((a) this).k, 4, sg.bigo.ads.ad.interstitial.q.F, 0);
        }
    }

    public void a(final Runnable runnable) {
        final Runnable runnable2 = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.g.1
            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                g.this.m();
            }
        };
        if (((a) this).k == null) {
            runnable2.run();
        } else {
            sg.bigo.ads.common.utils.u.c(this.o, 0, 0);
            ((a) this).k.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.g.2
                @Override // java.lang.Runnable
                public final void run() {
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.addTransition(new sg.bigo.ads.common.utils.b.a() { // from class: sg.bigo.ads.ad.interstitial.c.g.2.1
                        public final void a(TransitionValues transitionValues, TransitionValues transitionValues2) {
                            if (transitionValues.view == g.this.o) {
                                Rect rect = (Rect) transitionValues2.values.get("android:changeBounds:bounds");
                                transitionValues.values.put("android:changeBounds:bounds", new Rect(rect.centerX(), rect.centerY(), rect.centerX(), rect.centerY()));
                            }
                        }
                    });
                    transitionSet.setDuration(300L);
                    TransitionManager.beginDelayedTransition(((a) g.this).k, transitionSet);
                    sg.bigo.ads.ad.interstitial.c.a(((a) g.this).k, 0.1f, 1.0f, new sg.bigo.ads.common.utils.b.c() { // from class: sg.bigo.ads.ad.interstitial.c.g.2.2
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            super.onAnimationEnd(animation);
                            runnable2.run();
                        }
                    });
                    sg.bigo.ads.common.utils.u.c(g.this.o, -1, -2);
                }
            });
        }
    }

    public final void b(Runnable runnable) {
        super.a(runnable);
    }

    public void d(sg.bigo.ads.ad.interstitial.q qVar) {
        ViewGroup viewGroup = ((a) this).k;
        if (viewGroup == null) {
            return;
        }
        this.o = viewGroup.findViewById(R.id.inter_end_page);
        l();
        this.q = (TextView) ((a) this).k.findViewById(R.id.inter_title);
        this.r = (TextView) ((a) this).k.findViewById(R.id.inter_description);
        this.p = (RoundedImageView) ((a) this).k.findViewById(R.id.inter_icon);
        sg.bigo.ads.ad.interstitial.b bVar = sg.bigo.ads.ad.interstitial.b.a;
        bVar.a(this.q, this.r);
        bVar.a(this.p);
        a(f(qVar));
    }

    public final boolean f() {
        return true;
    }

    public int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_14_15;
    }

    public final void i() {
        String strI = ((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.interstitial.u) this).f.f()).i();
        TextView textView = (TextView) ((a) this).k.findViewById(R.id.inter_advertiser);
        if (TextUtils.isEmpty(strI)) {
            textView.setVisibility(8);
        } else {
            textView.setText(strI);
        }
    }

    public void l() {
        if (this.o != null) {
            float fA = sg.bigo.ads.common.utils.e.a(((a) this).k.getContext(), 16);
            this.o.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, (Rect) null, -1));
            sg.bigo.ads.ad.interstitial.b.a.b(this.o);
        }
    }

    public void m() {
        if (this.s == null || !j()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.c.e(this.s);
    }
}
