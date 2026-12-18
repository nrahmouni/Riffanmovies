package io.bidmachine.rendering.internal.adform.countdown;

import android.content.Context;
import android.view.View;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.internal.view.b;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.utils.Utils;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends io.bidmachine.rendering.internal.adform.a {
    private final b r;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.countdown.a$a, reason: collision with other inner class name */
    public final class C0000a implements b.d {
        public C0000a() {
        }

        public void a() {
            a.this.q().a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, io.bidmachine.rendering.internal.event.b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2) {
        super(context, aVar, adElementParams, cVar, bVar, aVar2);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        b bVar2 = new b(context);
        bVar2.setListener(new C0000a());
        this.r = bVar2;
    }

    public void a(String str) {
        Integer intOrNull = Utils.toIntOrNull(str);
        if (intOrNull == null) {
            o.a("Can't obtain time to start", new Object[0]);
        } else {
            this.r.setDuration(intOrNull.intValue());
            this.r.f();
        }
    }

    public void c() {
        t().b(this);
    }

    public void d() {
        this.r.e();
        super.d();
    }

    public void f() {
        super.f();
        this.r.g();
    }

    public View x() {
        return this.r;
    }

    public void z() {
        this.r.b();
    }
}
