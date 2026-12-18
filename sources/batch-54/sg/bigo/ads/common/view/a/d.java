package sg.bigo.ads.common.view.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.Set;
import java.util.WeakHashMap;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d<T extends View> implements c<T> {
    public static final long a = r.a.a(1) / 60;
    public final T b;
    public final Context c;
    public final sg.bigo.ads.common.view.a.a d;
    public boolean e;
    public View f;
    public boolean g;
    private final sg.bigo.ads.common.c.a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Canvas f65j;
    private Bitmap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f66l;
    private long m;
    public final ViewTreeObserver.OnPreDrawListener h = new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.common.view.a.d.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - d.this.m) < d.a) {
                return true;
            }
            d.b(d.this);
            d.this.m = jElapsedRealtime;
            return true;
        }
    };
    private int n = -1;
    private final WeakHashMap<TextureView, Object> o = new WeakHashMap<>();

    public static class a extends BitmapDrawable {
        public final d a;
        private final Paint b;

        private a(d dVar, Bitmap bitmap) {
            super(dVar.b.getResources(), bitmap);
            this.a = dVar;
            this.b = new Paint();
        }

        public /* synthetic */ a(d dVar, Bitmap bitmap, byte b) {
            this(dVar, bitmap);
        }

        @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            super.draw(canvas);
            b bVar = this.a.d.b;
            if (bVar != null) {
                this.b.setColor(bVar.b());
                canvas.drawRect(getBounds(), this.b);
            }
        }
    }

    public d(T t) {
        this.b = t;
        Context context = t.getContext();
        this.c = context;
        this.i = new sg.bigo.ads.common.c.b(context);
        this.d = new sg.bigo.ads.common.view.a.a();
    }

    public static /* synthetic */ void b(d dVar) {
        b bVar;
        Bitmap bitmap;
        if (dVar.e) {
            return;
        }
        sg.bigo.ads.common.view.a.a aVar = dVar.d;
        Drawable drawable = ((sg.bigo.ads.common.i.a) aVar).a;
        byte b = 0;
        if ((drawable == null || (drawable instanceof a)) && (bVar = aVar.b) != null && bVar.c() > 0.0f && u.c(dVar.b) && sg.bigo.ads.common.ab.a.a(dVar.b, new Rect())) {
            b bVar2 = dVar.d.b;
            if (bVar2 == null) {
                dVar.b();
                return;
            }
            View view = dVar.f;
            if (view == null || !dVar.b.isShown()) {
                dVar.b();
                return;
            }
            Rect rect = new Rect();
            bVar2.a(rect);
            if (dVar.f65j == null || dVar.f66l == null || dVar.k == null) {
                dVar.b();
                int measuredWidth = (dVar.b.getMeasuredWidth() - rect.left) - rect.right;
                int measuredHeight = (dVar.b.getMeasuredHeight() - rect.top) - rect.bottom;
                int iMax = Math.max(1, (int) (measuredWidth / bVar2.d()));
                int iMax2 = Math.max(1, (int) (measuredHeight / bVar2.d()));
                dVar.k = sg.bigo.ads.common.utils.d.a(iMax, iMax2, Bitmap.Config.ARGB_8888);
                dVar.f66l = new a(dVar, sg.bigo.ads.common.utils.d.a(iMax, iMax2, Bitmap.Config.ARGB_8888), b);
                if (dVar.k == null) {
                    return;
                }
                dVar.f65j = new Canvas(dVar.k);
                dVar.d.a(dVar.f66l);
                if (!dVar.i.a(dVar.k, bVar2.c())) {
                    return;
                }
            }
            Point pointA = u.a(view, dVar.b);
            dVar.k.eraseColor(bVar2.b() & (-1));
            float alpha = dVar.b.getAlpha();
            dVar.b.setAlpha(0.0f);
            dVar.e = true;
            float fD = 1.0f / bVar2.d();
            int iSave = dVar.f65j.save();
            try {
                dVar.f65j.scale(fD, fD);
                dVar.f65j.translate((-pointA.x) - rect.left, (-pointA.y) - rect.top);
                if (view.getBackground() != null) {
                    view.getBackground().draw(dVar.f65j);
                }
                view.draw(dVar.f65j);
            } catch (Exception unused) {
            } catch (Throwable th) {
                dVar.f65j.restoreToCount(iSave);
                throw th;
            }
            dVar.f65j.restoreToCount(iSave);
            dVar.a();
            Set<TextureView> setKeySet = dVar.o.keySet();
            if (!k.a(setKeySet)) {
                int i = pointA.x;
                Rect rect2 = new Rect(rect.left + i, pointA.y + rect.top, (i + dVar.b.getMeasuredWidth()) - rect.right, (pointA.y + dVar.b.getMeasuredHeight()) - rect.bottom);
                for (TextureView textureView : setKeySet) {
                    if (textureView != null && textureView.isOpaque() && u.d(textureView)) {
                        Point pointA2 = u.a(view, textureView);
                        int i2 = pointA2.x;
                        Rect rect3 = new Rect(i2, pointA2.y, textureView.getMeasuredWidth() + i2, pointA2.y + textureView.getMeasuredHeight());
                        Rect rect4 = new Rect(rect3);
                        if (rect4.intersect(rect2) && (bitmap = textureView.getBitmap()) != null) {
                            int i3 = rect4.left - rect3.left;
                            int i4 = rect4.top - rect3.top;
                            Rect rect5 = new Rect(i3, i4, rect4.width() + i3, rect4.height() + i4);
                            int i5 = rect4.left - rect2.left;
                            int i6 = rect4.top - rect2.top;
                            Rect rect6 = new Rect(i5, i6, rect4.width() + i5, rect4.height() + i6);
                            int iSave2 = dVar.f65j.save();
                            try {
                                dVar.f65j.scale(fD, fD);
                                dVar.f65j.drawBitmap(bitmap, rect5, rect6, new Paint());
                            } catch (Exception unused2) {
                            } finally {
                                dVar.f65j.restoreToCount(iSave2);
                            }
                            break;
                        }
                    }
                }
            }
            dVar.e = false;
            dVar.b.setAlpha(alpha);
            dVar.i.a(dVar.k, dVar.f66l.getBitmap());
            dVar.d.invalidateSelf();
        }
    }

    public static /* synthetic */ int d(d dVar) {
        int i = dVar.n;
        dVar.n = i + 1;
        return i;
    }

    public final void a() {
        if (!(this.f instanceof ViewGroup) || this.n == this.o.size()) {
            return;
        }
        this.n = 0;
        this.o.clear();
        u.a((ViewGroup) this.f, new sg.bigo.ads.common.d<View>() { // from class: sg.bigo.ads.common.view.a.d.2
            public final /* synthetic */ void a(Object obj) {
                View view = (View) obj;
                if (view instanceof TextureView) {
                    d.this.o.put((TextureView) view, d.this);
                    d.d(d.this);
                }
            }
        });
    }

    public final void b() {
        Bitmap bitmap = this.k;
        if (bitmap != null) {
            bitmap.recycle();
            this.k = null;
        }
        if (this.f66l != null) {
            this.f66l = null;
        }
        this.i.a();
    }

    @Override // sg.bigo.ads.common.view.a.c
    public final void setBlurStyle(b bVar) {
        sg.bigo.ads.common.view.a.a aVar = this.d;
        boolean z = false;
        if ((bVar != null || aVar.b != null) && bVar != aVar.b) {
            aVar.b = bVar;
            aVar.invalidateSelf();
            z = true;
        }
        if (z) {
            this.m = 0L;
            b();
        }
    }
}
