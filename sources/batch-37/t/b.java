package t;

import android.app.Activity;
import android.media.AudioManager;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import chuangyuan.ycj.videolibrary.R;
import e5.h0;
import j3.t0;
import java.lang.ref.WeakReference;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import q.f;
import q.g;
import q.h;
import q.i;
import q.j;

/* JADX INFO: compiled from: GestureModule.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b implements q.a, f {
    public final Activity a;
    public int b;
    public AudioManager h;
    public final GestureDetector i;
    public int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Formatter f66l;
    public i m;
    public g n;
    public j o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f67p;
    public final t.a q;
    public float c = -1.0f;
    public int d = -1;
    public long e = -1L;
    public float f = 0.0f;
    public boolean g = false;
    public StringBuilder k = new StringBuilder();

    /* JADX INFO: renamed from: t.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GestureModule.java */
    public class C0036b extends GestureDetector.SimpleOnGestureListener {
        public boolean a;
        public boolean b;
        public boolean c;
        public WeakReference<b> d;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            this.a = true;
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            long j;
            if (!b.this.g) {
                WeakReference<b> weakReference = this.d;
                if (weakReference == null || weakReference.get() == null) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY() - motionEvent2.getY();
                float x2 = x - motionEvent2.getX();
                if (this.a) {
                    this.c = Math.abs(f) >= Math.abs(f2);
                    this.b = x > ((float) b.this.j) * 0.5f;
                    this.a = false;
                }
                if (this.c) {
                    boolean z = motionEvent.getX() <= motionEvent2.getX();
                    long jZ = b.this.q.z();
                    long jA = b.this.q.A();
                    long j2 = (int) (jZ + ((((-x2) / 5.0f) * jA) / b.this.j));
                    if (j2 > jA) {
                        j = jA;
                    } else {
                        j = j2 <= 0 ? 0L : j2;
                    }
                    b bVar = b.this;
                    bVar.Q(z, j, jA, h0.Q(bVar.k, b.this.f66l, j), h0.Q(b.this.k, b.this.f66l, jA));
                } else {
                    float fD = y / s.e.d(b.this.a);
                    if (this.b) {
                        b.this.R(fD);
                    } else {
                        b.this.O(fD);
                    }
                }
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }

        public C0036b(b bVar) {
            this.d = new WeakReference<>(bVar);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            if (b.this.q != null && b.this.q.H()) {
                b.this.g = true;
                b bVar = b.this;
                bVar.f = bVar.q.D().N().a;
                b.this.P();
            }
        }
    }

    public final void I() {
        this.d = -1;
        this.c = -1.0f;
        this.g = false;
        long j = this.e;
        if (j >= 0) {
            i iVar = this.m;
            if (iVar != null) {
                iVar.b(j);
                this.e = -1L;
            } else {
                this.q.V(j);
                this.e = -1L;
            }
        }
        if (this.f67p != null) {
            float f = this.f;
            if (f > 0.0f) {
                this.q.a0(f, 1.0f);
                this.f = 0.0f;
            }
        }
        Iterator<q.d> it = this.q.E().iterator();
        while (it.hasNext()) {
            it.next().k(8);
        }
    }

    public final synchronized void O(float f) {
        if (this.c < 0.0f) {
            float f2 = this.a.getWindow().getAttributes().screenBrightness;
            this.c = f2;
            if (f2 <= 0.0f) {
                this.c = 0.5f;
            } else if (f2 < 0.01f) {
                this.c = 0.01f;
            }
        }
        WindowManager.LayoutParams attributes = this.a.getWindow().getAttributes();
        float f3 = this.c + f;
        attributes.screenBrightness = f3;
        if (f3 > 1.0d) {
            attributes.screenBrightness = 1.0f;
        } else if (f3 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        this.a.getWindow().setAttributes(attributes);
        g gVar = this.n;
        if (gVar != null) {
            gVar.b(100, (int) (attributes.screenBrightness * 100.0f));
        } else {
            Iterator<q.d> it = this.q.E().iterator();
            while (it.hasNext()) {
                it.next().b(100, (int) (attributes.screenBrightness * 100.0f));
            }
        }
    }

    public void o(t0 t0Var) {
    }

    public void onDestroy() {
        this.h = null;
        this.k = null;
        Formatter formatter = this.f66l;
        if (formatter != null) {
            formatter.close();
        }
        this.f66l = null;
        this.n = null;
        this.m = null;
        this.o = null;
        this.f67p = null;
    }

    public void J(g gVar) {
        this.n = gVar;
    }

    public void K(h hVar) {
        this.f67p = hVar;
    }

    public void L(i iVar) {
        this.m = iVar;
    }

    public void M(j jVar) {
        this.o = jVar;
    }

    public final void P() {
        h hVar = this.f67p;
        if (hVar != null) {
            hVar.a(2);
            return;
        }
        Iterator<q.d> it = this.q.E().iterator();
        while (it.hasNext()) {
            it.next().i(2);
        }
    }

    public final void Q(boolean z, long j, long j2, String str, String str2) {
        this.e = j;
        i iVar = this.m;
        if (iVar != null) {
            iVar.a(j, j2, str, str2);
            return;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(this.a, R.color.simple_exo_style_color));
        SpannableString spannableString = new SpannableString(str + "/" + str2);
        spannableString.setSpan(foregroundColorSpan, 0, str.length(), 33);
        Iterator<q.d> it = this.q.E().iterator();
        while (it.hasNext()) {
            it.next().p(z, spannableString);
        }
    }

    public final void R(float f) {
        int i = 0;
        if (this.d == -1) {
            int streamVolume = this.h.getStreamVolume(3);
            this.d = streamVolume;
            if (streamVolume < 0) {
                this.d = 0;
            }
        }
        int i2 = this.b;
        int i3 = ((int) (f * i2 * 6.0f)) + (this.d * 6);
        if (i3 > i2 * 6) {
            i = i2 * 6;
        } else if (i3 >= 0) {
            i = i3;
        }
        this.h.setStreamVolume(3, i / 6, 4);
        j jVar = this.o;
        if (jVar != null) {
            jVar.a(this.b * 6, i);
            return;
        }
        Iterator<q.d> it = this.q.E().iterator();
        while (it.hasNext()) {
            it.next().a(this.b * 6, i);
        }
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.i;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
    }

    public b(@NonNull Activity activity, @NonNull t.a aVar) {
        this.q = aVar;
        this.a = activity;
        N(activity, -1);
        this.f66l = new Formatter(this.k, Locale.getDefault());
        AudioManager audioManager = (AudioManager) activity.getSystemService("audio");
        this.h = audioManager;
        this.b = audioManager.getStreamMaxVolume(3);
        this.j = activity.getResources().getDisplayMetrics().heightPixels;
        this.i = new GestureDetector(activity, new C0036b(this));
    }

    public static void N(Activity activity, int i) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        if (i == -1) {
            attributes.screenBrightness = -1.0f;
        } else {
            if (i < 10) {
                i = 10;
            }
            attributes.screenBrightness = Float.valueOf(i / 255.0f).floatValue();
            Settings.System.putInt(activity.getContentResolver(), "screen_brightness", i);
        }
        activity.getWindow().setAttributes(attributes);
    }

    public void r() {
        I();
    }
}
