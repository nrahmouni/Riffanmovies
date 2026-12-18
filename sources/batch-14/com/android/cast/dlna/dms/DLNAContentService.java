package com.android.cast.dlna.dms;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import java.nio.charset.Charset;
import java.util.UUID;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import ql.e;
import ql.f;
import ql.g;
import ql.h;
import ul.s;
import ul.w;
import ul.z;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: DLNAContentService.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DLNAContentService extends AndroidUpnpServiceImpl {
    public static final a g = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v.b f49c = v.b.b.a("LocalContentService");
    public final b d = new b();
    public e e;
    public a0.a f;

    /* JADX INFO: compiled from: DLNAContentService.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final void startService(Context context) {
            p.g(context, "context");
            context.getApplicationContext().startService(new Intent(context, (Class<?>) DLNAContentService.class));
        }
    }

    /* JADX INFO: compiled from: DLNAContentService.kt */
    public final class b extends AndroidUpnpServiceImpl.b {
        public b() {
            super(DLNAContentService.this);
        }
    }

    /* JADX INFO: compiled from: DLNAContentService.kt */
    public static final class c extends cl.d {
        public s[] q() {
            return null;
        }
    }

    /* JADX INFO: compiled from: DLNAContentService.kt */
    public static final class d extends il.b<cm.a> {
        public final /* synthetic */ DLNAContentService g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(f<cm.a> fVar, DLNAContentService dLNAContentService) {
            super(fVar);
            this.g = dLNAContentService;
        }

        @Override // il.b
        /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
        public cm.a f() {
            a0.a aVar = this.g.f;
            if (aVar == null) {
                p.y("contentControl");
                aVar = null;
            }
            return new a0.c(aVar);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    public bl.c a() {
        return new c();
    }

    public e d(String str) {
        z zVar;
        p.g(str, "baseUrl");
        String str2 = "DLNA_ContentService-" + str + '-' + Build.MODEL + '-' + Build.MANUFACTURER;
        try {
            Charset charset = fi.c.b;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str2.getBytes(charset);
            p.f(bytes, "(this as java.lang.String).getBytes(charset)");
            zVar = new z(UUID.nameUUIDFromBytes(bytes));
            v.b.f(this.f49c, "create local device: [MediaServer][" + zVar + "](" + str + ')', null, 2, null);
            ql.c cVar = new ql.c(zVar);
            w wVar = new w("MediaServer", 1);
            StringBuilder sb = new StringBuilder();
            sb.append("DMS (");
            String str3 = Build.MODEL;
            sb.append(str3);
            sb.append(')');
            return new e(cVar, wVar, new ql.b(sb.toString(), new g(Build.MANUFACTURER), new h(str3, "MSI MediaServer", "v1", str)), new ql.d[0], e());
        } catch (Exception unused) {
            zVar = new z(UUID.randomUUID());
        }
    }

    public f<?>[] e() {
        f<?> fVarB = new el.b().b(cm.a.class);
        p.e(fVarB, "null cannot be cast to non-null type org.fourthline.cling.model.meta.LocalService<org.fourthline.cling.support.contentdirectory.AbstractContentDirectoryService>");
        fVarB.v(new d(fVarB, this));
        return new f[]{fVarB};
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.d;
    }

    @Override // android.app.Service
    public void onCreate() {
        v.b.f(this.f49c, "DLNAContentService create.", null, 2, null);
        super.onCreate();
        this.f = new a0.b(this);
        try {
            this.e = d(v.e.b(v.e.a, this, 0, 2, null));
            ((AndroidUpnpServiceImpl) this).a.getRegistry().u(this.e);
        } catch (Exception e) {
            e.printStackTrace();
            stopSelf();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        v.b.i(this.f49c, "DLNAContentService destroy.", null, 2, null);
        e eVar = this.e;
        if (eVar != null) {
            ((AndroidUpnpServiceImpl) this).a.getRegistry().q(eVar);
        }
        super.onDestroy();
    }
}
