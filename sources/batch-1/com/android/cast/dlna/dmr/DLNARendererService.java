package com.android.cast.dlna.dmr;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import dm.l;
import java.io.IOException;
import java.util.UUID;
import jh.b0;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import org.fourthline.cling.model.ValidationException;
import ql.g;
import ql.h;
import ul.w;
import ul.z;
import wh.i;
import wh.p;
import z.f;

/* JADX INFO: compiled from: DLNARendererService.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class DLNARendererService extends AndroidUpnpServiceImpl {
    public static final a h = new a(null);
    public final v.b c = v.c.a("RendererService");
    public final b d = new b();
    public f e;
    public z.c f;
    public ql.e g;

    /* JADX INFO: compiled from: DLNARendererService.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final void startService(Context context) {
            p.g(context, "context");
            context.getApplicationContext().startService(new Intent(context, (Class<?>) DLNARendererService.class));
        }
    }

    /* JADX INFO: compiled from: DLNARendererService.kt */
    public final class b extends AndroidUpnpServiceImpl.b implements y.b {
        public b() {
            super();
        }

        public DLNARendererService a() {
            return DLNARendererService.this;
        }
    }

    /* JADX INFO: compiled from: DLNARendererService.kt */
    public static final class c extends cl.d {
        public int m() {
            return 5000;
        }
    }

    /* JADX INFO: compiled from: DLNARendererService.kt */
    public static final class d extends l<z.b> {
        public final /* synthetic */ DLNARendererService h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ql.f<z.b> fVar, DLNARendererService dLNARendererService, bm.a aVar) {
            super(fVar, aVar);
            this.h = dLNARendererService;
        }

        /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
        public z.b f() {
            f fVar = this.h.e;
            if (fVar == null) {
                p.y("avTransportControl");
                fVar = null;
            }
            return new z.b(fVar);
        }
    }

    /* JADX INFO: compiled from: DLNARendererService.kt */
    public static final class e extends l<z.e> {
        public final /* synthetic */ DLNARendererService h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ql.f<z.e> fVar, DLNARendererService dLNARendererService, hm.i iVar) {
            super(fVar, iVar);
            this.h = dLNARendererService;
        }

        /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
        public z.e f() {
            z.c cVar = this.h.f;
            if (cVar == null) {
                p.y("audioControl");
                cVar = null;
            }
            return new z.e(cVar);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl
    public bl.c a() {
        return new c();
    }

    public final void e(y.a aVar) {
        f fVar = this.e;
        if (fVar == null) {
            p.y("avTransportControl");
            fVar = null;
        }
        z.a aVar2 = fVar instanceof z.a ? (z.a) fVar : null;
        if (aVar2 != null) {
            aVar2.g(aVar);
        }
    }

    public final ql.e f(String str) throws ValidationException, IOException {
        z zVar;
        p.g(str, "baseUrl");
        try {
            byte[] bytes = ("DLNA_MediaPlayer-" + str + '-' + Build.MODEL + '-' + Build.MANUFACTURER).getBytes(fi.c.b);
            p.f(bytes, "this as java.lang.String).getBytes(charset)");
            zVar = new z(UUID.nameUUIDFromBytes(bytes));
        } catch (Exception unused) {
            zVar = new z(UUID.randomUUID());
        }
        v.b bVar = this.c;
        StringBuilder sb = new StringBuilder();
        sb.append("create local device: [MediaRenderer][");
        String strA = zVar.a();
        p.f(strA, "getIdentifierString(...)");
        sb.append((String) b0.h0(fi.b0.K0(strA, new String[]{"-"}, false, 0, 6, null)));
        sb.append("](");
        sb.append(str);
        sb.append(')');
        v.b.f(bVar, sb.toString(), null, 2, null);
        ql.c cVar = new ql.c(zVar);
        w wVar = new w("MediaRenderer", 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DMR (");
        String str2 = Build.MODEL;
        sb2.append(str2);
        sb2.append(')');
        return new ql.e(cVar, wVar, new ql.b(sb2.toString(), new g(Build.MANUFACTURER), new h(str2, "MPI MediaPlayer", "v1", str)), new ql.d[0], g());
    }

    public ql.f<?>[] g() {
        el.b bVar = new el.b();
        ql.f<?> fVarB = bVar.b(z.b.class);
        p.e(fVarB, "null cannot be cast to non-null type org.fourthline.cling.model.meta.LocalService<com.android.cast.dlna.dmr.service.AVTransportServiceImpl>");
        fVarB.v(new d(fVarB, this, new bm.a()));
        ql.f<?> fVarB2 = bVar.b(z.e.class);
        p.e(fVarB2, "null cannot be cast to non-null type org.fourthline.cling.model.meta.LocalService<com.android.cast.dlna.dmr.service.AudioRenderServiceImpl>");
        fVarB2.v(new e(fVarB2, this, new hm.i()));
        return new ql.f[]{fVarB, fVarB2};
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public IBinder onBind(Intent intent) {
        p.g(intent, "intent");
        return this.d;
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public void onCreate() {
        v.b.f(this.c, "DLNARendererService create.", null, 2, null);
        super.onCreate();
        Context applicationContext = getApplicationContext();
        p.f(applicationContext, "getApplicationContext(...)");
        this.e = new z.a(applicationContext);
        Context applicationContext2 = getApplicationContext();
        p.f(applicationContext2, "getApplicationContext(...)");
        this.f = new z.d(applicationContext2);
        try {
            v.e eVar = v.e.a;
            Context applicationContext3 = getApplicationContext();
            p.f(applicationContext3, "getApplicationContext(...)");
            this.g = f(v.e.b(eVar, applicationContext3, 0, 2, null));
            this.a.getRegistry().u(this.g);
        } catch (Exception e2) {
            e2.printStackTrace();
            stopSelf();
        }
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public void onDestroy() {
        v.b.i(this.c, "DLNARendererService destroy.", null, 2, null);
        ql.e eVar = this.g;
        if (eVar != null) {
            this.a.getRegistry().q(eVar);
        }
        f fVar = this.e;
        if (fVar == null) {
            p.y("avTransportControl");
            fVar = null;
        }
        z.a aVar = fVar instanceof z.a ? (z.a) fVar : null;
        if (aVar != null) {
            aVar.g(null);
        }
        super.onDestroy();
    }
}
