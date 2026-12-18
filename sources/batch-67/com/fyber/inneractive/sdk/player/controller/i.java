package com.fyber.inneractive.sdk.player.controller;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f137a;

    public i(q qVar) {
        this.f137a = qVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        q qVar = this.f137a;
        qVar.getClass();
        IAlog.a("%s onSurfaceTextureAvailable", new Object[]{IAlog.a(qVar)});
        q.a(this.f137a, surfaceTexture);
        x xVar = this.f137a.d;
        if (xVar != null) {
            z zVar = xVar.f149a;
            zVar.getClass();
            IAlog.a("%s onTextureViewAvailable", new Object[]{IAlog.a(zVar)});
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        q qVar = this.f137a;
        qVar.getClass();
        IAlog.a("%s onSurfaceTextureDestroyed", new Object[]{IAlog.a(qVar)});
        this.f137a.i();
        this.f137a.a((Surface) null);
        q qVar2 = this.f137a;
        qVar2.o = true;
        com.fyber.inneractive.sdk.player.enums.b bVar = qVar2.e;
        if (bVar == com.fyber.inneractive.sdk.player.enums.b.Error || bVar == com.fyber.inneractive.sdk.player.enums.b.Idle) {
            IAlog.a("%sReleasing surface texture", new Object[]{IAlog.a(qVar2)});
            this.f137a.k = null;
            return true;
        }
        IAlog.a("%s caching surface texture", new Object[]{IAlog.a(qVar2)});
        q qVar3 = this.f137a;
        qVar3.k = surfaceTexture;
        qVar3.i.post(new h(this));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        q qVar = this.f137a;
        if (qVar.e == com.fyber.inneractive.sdk.player.enums.b.Paused) {
            int iB = qVar.b();
            int iC = qVar.c();
            if (iB <= 0 || iB > iC) {
                return;
            }
            qVar.a(iB - 1, false);
            qVar.a(iB, false);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Surface surface;
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        x xVar = this.f137a.d;
        if (xVar != null && (fVar = xVar.f149a.f151a) != null && (qVar = fVar.a) != null) {
            qVar.i.post(new n(qVar));
        }
        q qVar2 = this.f137a;
        if (!qVar2.o || (surface = qVar2.l) == null) {
            return;
        }
        qVar2.a(surface);
        this.f137a.o = false;
    }
}
