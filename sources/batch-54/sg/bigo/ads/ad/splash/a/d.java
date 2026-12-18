package sg.bigo.ads.ad.splash.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Iterator;
import sg.bigo.ads.R;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.a.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f51l = 20.0f;
    private sg.bigo.ads.common.q.b m;
    private boolean n;
    private float o;
    private float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f52q;
    private final float[] r;
    private long s;
    private boolean t;
    private View.OnTouchListener u;

    public d(sg.bigo.ads.api.core.g gVar, @NonNull m mVar, m mVar2, @NonNull sg.bigo.ads.ad.splash.b bVar) {
        super(gVar, mVar, mVar2, bVar);
        this.n = true;
        this.o = 0.0f;
        this.p = 0.0f;
        this.f52q = -1.0f;
        this.r = new float[]{-1.0f, -1.0f, -1.0f};
        this.s = 0L;
        this.u = new View.OnTouchListener() { // from class: sg.bigo.ads.ad.splash.a.d.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    sg.bigo.ads.common.t.a.a(0, 3, "splashSlide", "down...");
                    d.this.o = motionEvent.getX();
                    d.this.p = motionEvent.getY();
                    return true;
                }
                if (action == 1) {
                    int iA = d.a(Math.round(d.this.o), Math.round(d.this.p), Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
                    sg.bigo.ads.common.t.a.a(0, 3, "splashSlide", "up...".concat(String.valueOf(iA)));
                    if (iA > 30) {
                        d.c(d.this);
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static /* synthetic */ float a(int i) {
        if (i != 4) {
            return (i == 9 || i == 1) ? 4.0f : 20.0f;
        }
        return 20.0f;
    }

    public static /* synthetic */ int a(int i, int i2, int i3, int i4) {
        return Math.max(Math.abs(i - i3), Math.abs(i2 - i4));
    }

    public static /* synthetic */ void c(d dVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = jElapsedRealtime - dVar.s;
        if (!dVar.n || j4 <= 2000) {
            return;
        }
        dVar.s = jElapsedRealtime;
        ((b) dVar).h.w.a(8, 22);
    }

    private int l() {
        return sg.bigo.ads.ad.splash.a.b(((b) this).b) ? R.layout.bigo_ad_splash_style_halfscreen_interaction : R.layout.bigo_ad_splash_style_fullscreen_interaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int m() {
        m mVar = ((b) this).c;
        if (mVar == null) {
            return 0;
        }
        return mVar.a("video_play_page.interactive_method", 0);
    }

    public final void a(boolean z) {
        super.a(z);
        this.n = z;
    }

    public final void a(boolean z, @NonNull ViewGroup viewGroup, int i) {
        super.a(z, viewGroup, i);
        if (!z || this.t) {
            return;
        }
        sg.bigo.ads.ad.splash.a.a = true;
        this.t = true;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.inter_fl_interaction_container);
        int i2 = R.layout.bigo_ad_item_interaction_vertical;
        if (((b) this).h.getStyle() == SplashAd.Style.HORIZONTAL) {
            i2 = R.layout.bigo_ad_item_interaction_horizontal;
        }
        if (viewGroup2 != null) {
            View viewA = sg.bigo.ads.common.utils.a.a(viewGroup2.getContext(), i2, viewGroup2, false);
            viewGroup2.removeAllViews();
            viewGroup2.addView(viewA);
            ImageView imageView = (ImageView) viewA.findViewById(R.id.inter_iv_interaction_arrow);
            ImageView imageView2 = (ImageView) viewA.findViewById(R.id.inter_iv_interaction_phone);
            TextView textView = (TextView) viewA.findViewById(R.id.inter_tv_interaction_type);
            if (imageView != null && imageView2 != null && textView != null) {
                int iM = m();
                int i3 = R.drawable.bigo_ad_interaction_shake_arrow;
                int i4 = R.drawable.bigo_ad_interaction_shake_phone;
                String string = viewA.getContext().getString(R.string.bigo_ad_interaction_shake);
                if (iM != 1) {
                    if (iM == 2) {
                        i4 = R.drawable.bigo_ad_interaction_slide_hand;
                        i3 = R.drawable.bigo_ad_interaction_slide_line;
                        string = viewA.getContext().getString(R.string.bigo_ad_interaction_slide);
                    } else if (iM == 3) {
                        i3 = R.drawable.bigo_ad_interaction_twist_arrow;
                        string = viewA.getContext().getString(R.string.bigo_ad_interaction_twist);
                        i4 = sg.bigo.ads.ad.splash.a.b() ? R.drawable.bigo_ad_interaction_twist_landscape_phone : R.drawable.bigo_ad_interaction_twist_phone;
                    }
                } else if (sg.bigo.ads.ad.splash.a.b()) {
                    i4 = R.drawable.bigo_ad_interaction_shake_landscape_phone;
                }
                imageView.setImageResource(i3);
                imageView2.setImageResource(i4);
                textView.setText(string);
                if (iM == 1) {
                    sg.bigo.ads.ad.splash.a.b(imageView2);
                } else if (iM == 2) {
                    imageView2.setTranslationY(sg.bigo.ads.common.utils.e.a(imageView2.getContext(), 60));
                    sg.bigo.ads.ad.splash.a.a(imageView2, imageView2.getTranslationY());
                } else if (iM == 3) {
                    sg.bigo.ads.ad.splash.a.a(imageView2);
                }
            }
        }
        View viewFindViewById = viewGroup.findViewById(R.id.bigo_ad_splash_media);
        if (2 == m()) {
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this.u);
            }
            if (viewGroup2 != null) {
                viewGroup2.setOnTouchListener(this.u);
            }
        }
        Context context = viewGroup.getContext();
        int iM2 = m();
        int iIntValue = 4;
        if (this.m == null && context != null && (1 == iM2 || 3 == iM2)) {
            this.m = new sg.bigo.ads.common.q.b(context, Arrays.asList(4, 9, 1), new sg.bigo.ads.common.q.a() { // from class: sg.bigo.ads.ad.splash.a.d.2
                public final void a(int i5, @NonNull float[] fArr, @NonNull float[] fArr2) {
                    char c;
                    if (i5 == 4) {
                        c = 2;
                        fArr = fArr2;
                    } else {
                        c = 0;
                    }
                    if (fArr.length == 3) {
                        int iM3 = d.this.m();
                        if (iM3 != 1) {
                            if (iM3 != 3) {
                                return;
                            }
                            float f = fArr[c];
                            if (-1.0f == d.this.r[c]) {
                                d.this.r[c] = f;
                            }
                            if (Math.abs(f - d.this.r[c]) > d.a(i5)) {
                                d.this.r[c] = f;
                                d.c(d.this);
                                return;
                            }
                            return;
                        }
                        for (int i6 = 0; i6 < fArr.length; i6++) {
                            float f2 = fArr[i6];
                            if (-1.0f == d.this.r[i6]) {
                                d.this.r[i6] = f2;
                            }
                            if (Math.abs(f2 - d.this.r[i6]) > d.a(i5)) {
                                d.this.r[i6] = f2;
                                d.c(d.this);
                                return;
                            }
                        }
                    }
                }
            });
        }
        sg.bigo.ads.common.q.b bVar = this.m;
        if (bVar != null) {
            try {
                bVar.c = (SensorManager) ((Context) bVar.a.get()).getApplicationContext().getSystemService("sensor");
                Sensor defaultSensor = null;
                Iterator it = bVar.f.iterator();
                while (it.hasNext() && (defaultSensor = bVar.c.getDefaultSensor((iIntValue = ((Integer) it.next()).intValue()))) == null) {
                }
                bVar.c.registerListener(bVar.g, defaultSensor, iIntValue);
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        super.c();
        sg.bigo.ads.common.q.b bVar = this.m;
        if (bVar != null) {
            SensorManager sensorManager = bVar.c;
            if (sensorManager != null) {
                sensorManager.unregisterListener(bVar.g);
                bVar.g = null;
                bVar.c = null;
            }
            bVar.b = null;
            this.m = null;
        }
        this.u = null;
    }

    public final int e() {
        if (((b) this).c != null && f()) {
            return sg.bigo.ads.ad.splash.a.b(((b) this).b) ? R.layout.bigo_ad_splash_style_halfscreen_interaction : R.layout.bigo_ad_splash_style_fullscreen_interaction_immersive;
        }
        return l();
    }

    public final boolean g() {
        return false;
    }
}
