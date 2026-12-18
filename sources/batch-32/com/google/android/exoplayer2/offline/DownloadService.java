package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.exoplayer2.scheduler.Requirements;
import e5.h0;
import e5.k;
import e5.p;
import h4.d;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class DownloadService extends Service {
    public static final HashMap<Class<? extends DownloadService>, b> k = new HashMap<>();

    @Nullable
    public final c a;

    @Nullable
    public final String b;

    @StringRes
    public final int c;

    @StringRes
    public final int d;
    public com.google.android.exoplayer2.offline.a e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public static final class b implements com.google.android.exoplayer2.offline.a.InterfaceC0019a {
        public final Context a;
        public final com.google.android.exoplayer2.offline.a b;
        public final boolean c;

        @Nullable
        public final d d;
        public final Class<? extends DownloadService> e;

        @Nullable
        public DownloadService f;

        public b(Context context, com.google.android.exoplayer2.offline.a aVar, boolean z, @Nullable d dVar, Class<? extends DownloadService> cls) {
            this.a = context;
            this.b = aVar;
            this.c = z;
            this.d = dVar;
            this.e = cls;
            aVar.b(this);
            j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(DownloadService downloadService) {
            downloadService.k(this.b.c());
        }

        @Override // com.google.android.exoplayer2.offline.a.InterfaceC0019a
        public void b(com.google.android.exoplayer2.offline.a aVar, boolean z) {
            if (!z && !aVar.d() && i()) {
                List<f4.a> listC = aVar.c();
                for (int i = 0; i < listC.size(); i++) {
                    if (listC.get(i).a == 0) {
                        h();
                        break;
                    }
                }
            }
            j();
        }

        public void e(DownloadService downloadService) {
            e5.a.f(this.f == null);
            this.f = downloadService;
            if (this.b.g()) {
                new Handler().postAtFrontOfQueue(new f4.b(this, downloadService));
            }
        }

        public void f(DownloadService downloadService) {
            e5.a.f(this.f == downloadService);
            this.f = null;
            if (this.d == null || this.b.h()) {
                return;
            }
            this.d.cancel();
        }

        public final void h() {
            if (this.c) {
                h0.x0(this.a, DownloadService.g(this.a, this.e, "com.google.android.exoplayer.downloadService.action.RESTART"));
            } else {
                try {
                    this.a.startService(DownloadService.g(this.a, this.e, "com.google.android.exoplayer.downloadService.action.INIT"));
                } catch (IllegalStateException unused) {
                    k.h("DownloadService", "Failed to restart DownloadService (process is idle).");
                }
            }
        }

        public final boolean i() {
            DownloadService downloadService = this.f;
            return downloadService == null || downloadService.i();
        }

        public final void j() {
            if (this.d == null) {
                return;
            }
            if (!this.b.h()) {
                this.d.cancel();
                return;
            }
            String packageName = this.a.getPackageName();
            if (this.d.a(this.b.e(), packageName, "com.google.android.exoplayer.downloadService.action.RESTART")) {
                return;
            }
            k.c("DownloadService", "Scheduling downloads failed.");
        }
    }

    public final class c {
        public final int a;
        public final long b;
        public final Handler c;
        public boolean d;
        public boolean e;
        public final /* synthetic */ DownloadService f;

        public void c() {
            this.d = true;
            update();
        }

        public void d() {
            this.d = false;
            this.c.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void update() {
            List<f4.a> listC = ((com.google.android.exoplayer2.offline.a) e5.a.e(this.f.e)).c();
            DownloadService downloadService = this.f;
            downloadService.startForeground(this.a, downloadService.f(listC));
            this.e = true;
            if (this.d) {
                this.c.removeCallbacksAndMessages(null);
                this.c.postDelayed(new f4.c(this), this.b);
            }
        }

        public void b() {
            if (this.e) {
                return;
            }
            update();
        }
    }

    public static boolean j(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    public abstract com.google.android.exoplayer2.offline.a e();

    public abstract Notification f(List<f4.a> list);

    @Nullable
    public abstract d h();

    @Override // android.app.Service
    public void onDestroy() {
        this.j = true;
        ((b) e5.a.e(k.get(getClass()))).f(this);
        c cVar = this.a;
        if (cVar != null) {
            cVar.d();
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.h = true;
    }

    public static Intent g(Context context, Class<? extends DownloadService> cls, String str) {
        return new Intent(context, cls).setAction(str);
    }

    private static void startService(Context context, Intent intent, boolean z) {
        if (z) {
            h0.x0(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public final boolean i() {
        return this.i;
    }

    public final void k(List<f4.a> list) {
        if (this.a != null) {
            for (int i = 0; i < list.size(); i++) {
                if (j(list.get(i).a)) {
                    this.a.c();
                    return;
                }
            }
        }
    }

    public final void l() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.d();
        }
        if (h0.a >= 28 || !this.h) {
            this.i |= stopSelfResult(this.f);
        } else {
            stopSelf();
            this.i = true;
        }
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.b;
        if (str != null) {
            p.a(this, str, this.c, this.d, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, b> map = k;
        b bVar = map.get(cls);
        if (bVar == null) {
            boolean z = this.a != null;
            d dVarH = z ? h() : null;
            com.google.android.exoplayer2.offline.a aVarE = e();
            this.e = aVarE;
            aVarE.n();
            bVar = new b(getApplicationContext(), this.e, z, dVarH, cls);
            map.put((Class<? extends DownloadService>) cls, bVar);
        } else {
            this.e = bVar.b;
        }
        bVar.e(this);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        String stringExtra;
        c cVar;
        this.f = i2;
        this.h = false;
        String action = null;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.g |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        com.google.android.exoplayer2.offline.a aVar = (com.google.android.exoplayer2.offline.a) e5.a.e(this.e);
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) e5.a.e(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    aVar.a(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    k.c("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                aVar.n();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                aVar.l();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) e5.a.e(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    aVar.p(requirements);
                    break;
                } else {
                    k.c("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                aVar.k();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) e5.a.e(intent)).hasExtra("stop_reason")) {
                    k.c("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    aVar.q(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    aVar.m(stringExtra);
                    break;
                } else {
                    k.c("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            default:
                k.c("DownloadService", "Ignored unrecognized action: " + action);
                break;
        }
        if (h0.a >= 26 && this.g && (cVar = this.a) != null) {
            cVar.b();
        }
        this.i = false;
        if (aVar.f()) {
            l();
        }
        return 1;
    }
}
