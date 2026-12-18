package io.bidmachine.rendering.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.Border;
import io.bidmachine.rendering.model.ElementLayoutParams;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.util.ViewUtilsKt;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d {
    private final AdPhaseParams a;
    private final z b;
    private ViewGroup c;

    public d(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdPhaseParams adPhaseParams) {
        z zVarA;
        wh.p.g(context, "context");
        wh.p.g(aVar, "repository");
        wh.p.g(adPhaseParams, "adPhaseParams");
        this.a = adPhaseParams;
        Background background = adPhaseParams.getBackground();
        if (background != null) {
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "context.applicationContext");
            zVarA = a0.a(background, applicationContext, aVar);
        } else {
            zVarA = null;
        }
        this.b = zVarA;
    }

    public final void a(Context context, ViewGroup viewGroup, io.bidmachine.rendering.internal.view.e eVar, List list, c cVar) {
        wh.p.g(context, "context");
        wh.p.g(viewGroup, "rootContainer");
        wh.p.g(eVar, "elementsContainer");
        wh.p.g(list, "adElements");
        wh.p.g(cVar, "adElement");
        View viewK = cVar.k();
        if (viewK == null) {
            return;
        }
        ElementLayoutParams elementLayoutParams = cVar.h().getElementLayoutParams();
        int widthPx = elementLayoutParams.getWidthPx(context);
        int heightPx = elementLayoutParams.getHeightPx(context);
        if (widthPx <= 0) {
            widthPx = -1;
        }
        if (heightPx <= 0) {
            heightPx = -1;
        }
        io.bidmachine.rendering.internal.view.e.a aVar = new io.bidmachine.rendering.internal.view.e.a(widthPx, heightPx);
        aVar.a(context, elementLayoutParams, list);
        eVar.addView(viewK, aVar);
        try {
            cVar.a(viewGroup);
        } catch (Throwable th) {
            o.b(th);
        }
    }

    public final AdPhaseParams b() {
        return this.a;
    }

    public final ViewGroup c() {
        return this.c;
    }

    public final void a() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            ViewUtilsKt.removeFromParent(viewGroup);
        }
        this.c = null;
    }

    public final boolean a(ViewGroup viewGroup, List list, List list2) {
        wh.p.g(viewGroup, "rootContainer");
        wh.p.g(list, "ads");
        wh.p.g(list2, "controls");
        Context context = viewGroup.getContext();
        a();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(UiUtils.generateViewId());
        z zVar = this.b;
        if (zVar != null) {
            z.a(zVar, frameLayout, (Integer) null, (Border) null, 6, (Object) null);
        } else {
            ViewUtilsKt.setBackgroundColorSafely(frameLayout, this.a.getBackgroundColor());
        }
        this.c = frameLayout;
        io.bidmachine.rendering.internal.view.e eVar = new io.bidmachine.rendering.internal.view.e(context);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            wh.p.f(context, "context");
            a(context, viewGroup, eVar, list, cVar);
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.addView(eVar, ViewUtils.createMatchParentParams());
        }
        io.bidmachine.rendering.internal.view.e eVar2 = new io.bidmachine.rendering.internal.view.e(context);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            c cVar2 = (c) it2.next();
            wh.p.f(context, "context");
            a(context, viewGroup, eVar2, list2, cVar2);
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            viewGroup3.addView(eVar2, ViewUtils.createMatchParentParams());
        }
        viewGroup.addView(this.c, 0, ViewUtils.createMatchParentParams());
        return true;
    }
}
