package io.bidmachine.rendering.internal.adform;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.bidmachine.rendering.internal.a0;
import io.bidmachine.rendering.internal.e;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.internal.z;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.Padding;
import io.bidmachine.rendering.model.PaddingKt;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.VisibilityChanger;
import io.bidmachine.util.ViewUtilsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import jh.n;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a extends y implements io.bidmachine.rendering.internal.c, View.OnClickListener, VisibilityChanger {
    public static final C0005a p = new C0005a(null);
    private static final AdElementType[] q = {AdElementType.Image, AdElementType.Label};
    private final io.bidmachine.rendering.internal.repository.a c;
    private final AdElementParams d;
    private final c e;
    private final io.bidmachine.rendering.internal.detector.brokencreative.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f56g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppearanceParams f57h;
    private final z i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f58j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f59k;
    private volatile boolean l;
    private volatile boolean m;
    private volatile boolean n;
    private volatile boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, io.bidmachine.rendering.internal.event.b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2) {
        super(bVar);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.c = aVar;
        this.d = adElementParams;
        this.e = cVar;
        this.f = aVar2;
        Context applicationContext = context.getApplicationContext();
        p.f(applicationContext, "context.applicationContext");
        this.f56g = applicationContext;
        AppearanceParams appearanceParams = adElementParams.getAppearanceParams();
        this.f57h = appearanceParams;
        Background background = appearanceParams.getBackground();
        this.i = background != null ? a0.a(background, applicationContext, aVar) : null;
        this.f58j = new AtomicBoolean(false);
        this.m = true;
        this.o = this.m;
    }

    public final void A() {
        this.l = false;
        s();
    }

    public void B() {
        this.l = true;
        s();
    }

    public final void C() {
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f;
        if (aVar != null) {
            aVar.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D() {
        View viewX = x();
        if (viewX == 0) {
            return false;
        }
        Padding padding = this.f57h.getPadding();
        if (padding != null && !padding.isZero()) {
            FrameLayout frameLayout = new FrameLayout(this.f56g);
            frameLayout.setId(UiUtils.generateViewId());
            PaddingKt.setPadding(frameLayout, padding);
            frameLayout.addView(viewX, new FrameLayout.LayoutParams(-1, -1));
            this.f59k = frameLayout;
        }
        View viewK = k();
        if (viewK == null) {
            return false;
        }
        viewK.setId(UiUtils.generateViewId());
        viewK.setTag(this.d.getName());
        Boolean clickable = this.f57h.getClickable();
        if (clickable != null && clickable.booleanValue()) {
            viewK.setOnClickListener(this);
        }
        Boolean visible = this.f57h.getVisible();
        if (visible != null) {
            setVisibility(visible.booleanValue());
        }
        if (viewX instanceof e) {
            ((e) viewX).a(this.f57h);
            return true;
        }
        a(viewX, this.i);
        return true;
    }

    public void a() {
        super.a();
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f;
        if (aVar != null) {
            aVar.c();
        }
        z();
    }

    public final void b(String str) {
        p.g(str, "message");
        o.a(r(), str, new Object[0]);
    }

    public abstract /* synthetic */ void c();

    public void d() {
        B();
    }

    public void f() {
        A();
    }

    public final AdElementParams h() {
        return this.d;
    }

    public boolean j() {
        return this.o;
    }

    public View k() {
        ViewGroup viewGroup = this.f59k;
        return viewGroup != null ? viewGroup : x();
    }

    public void lockVisibility(boolean z) {
        setVisibility(z);
        this.n = true;
    }

    public void o() {
        y();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        y();
    }

    public String r() {
        return this.d.getName();
    }

    public final void s() {
        View viewX = x();
        if (viewX == null) {
            return;
        }
        if (this.o && this.l) {
            if (this.f58j.compareAndSet(false, true)) {
                a(viewX);
            }
        } else if (this.f58j.compareAndSet(true, false)) {
            C();
        }
    }

    public void setVisibility(boolean z) {
        this.m = z;
        if (this.n) {
            return;
        }
        View viewK = k();
        if (z) {
            ViewUtilsKt.showViewSafely(viewK);
        } else {
            ViewUtilsKt.hideViewSafely(viewK);
        }
        this.o = z;
        s();
    }

    public final c t() {
        return this.e;
    }

    public String toString() {
        return "type - " + this.d.getAdElementType() + ", name - " + this.d.getName();
    }

    public final AppearanceParams u() {
        return this.f57h;
    }

    public void unlockVisibility() {
        this.n = false;
        setVisibility(this.m);
    }

    public final Context v() {
        return this.f56g;
    }

    public final io.bidmachine.rendering.internal.repository.a w() {
        return this.c;
    }

    public abstract View x();

    public void y() {
        io.bidmachine.rendering.internal.event.b bVarQ = q();
        View viewX = x();
        bVarQ.a(viewX != null ? viewX.getId() : -1);
    }

    public void z() {
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.a$a, reason: collision with other inner class name */
    public static final class C0005a {
        private C0005a() {
        }

        public /* synthetic */ C0005a(i iVar) {
            this();
        }
    }

    public void a(ViewGroup viewGroup) {
        io.bidmachine.rendering.internal.c.a.a(this, viewGroup);
    }

    public final void a(View view) {
        p.g(view, "view");
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f;
        if (aVar != null) {
            aVar.a(view);
        }
        this.e.a(this);
    }

    public void a(View view, z zVar) {
        p.g(view, "view");
        if (zVar != null) {
            z.a(zVar, view, null, null, 6, null);
            return;
        }
        Integer backgroundColor = this.f57h.getBackgroundColor();
        if (backgroundColor == null || n.v(q, this.d.getAdElementType())) {
            return;
        }
        ViewUtilsKt.setBackgroundColorSafely(view, backgroundColor);
    }
}
