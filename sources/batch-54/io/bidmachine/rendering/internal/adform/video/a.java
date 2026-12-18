package io.bidmachine.rendering.internal.adform.video;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import ih.s;
import io.bidmachine.rendering.internal.adform.c;
import io.bidmachine.rendering.internal.adform.video.player.d;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.Resource;
import io.bidmachine.rendering.model.ResourceSource;
import io.bidmachine.rendering.model.UrlResourceSource;
import io.bidmachine.rendering.utils.UiUtils;
import uf.e;
import uf.f;
import uf.g;
import uf.h;
import uf.i;
import uf.j;
import uf.k;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends io.bidmachine.rendering.internal.adform.a {
    private final VideoMeasurer r;
    private io.bidmachine.rendering.internal.adform.video.player.b s;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.a$a, reason: collision with other inner class name */
    public final class C0001a implements d {
        public C0001a() {
        }

        public void a(io.bidmachine.rendering.internal.adform.video.player.b bVar, boolean z) {
            p.g(bVar, "player");
            io.bidmachine.rendering.internal.event.b bVarQ = a.this.q();
            if (z) {
                bVarQ.f();
            } else {
                bVarQ.c();
            }
        }

        public void b(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            a.this.B();
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaResumed();
            }
            a.this.q().b();
        }

        public void c(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaPaused();
            }
            a.this.q().h();
        }

        public void d(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaSkipped();
            }
            a.this.q().e();
        }

        public void e(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaThirdQuartile();
            }
            a.this.q().d();
        }

        public void f(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onViewReady(bVar.p());
            }
            a.this.t().b(a.this);
        }

        public void g(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaStarted(bVar.g(), bVar.getVolume());
            }
            a.this.q().l();
        }

        public void h(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaMidpoint();
            }
            a.this.q().i();
        }

        public void i(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaCompleted();
            }
            a.this.q().a();
        }

        public void a(io.bidmachine.rendering.internal.adform.video.player.b bVar, Error error) {
            p.g(bVar, "player");
            p.g(error, "error");
            a.this.b(error);
        }

        public void b(io.bidmachine.rendering.internal.adform.video.player.b bVar, Error error) {
            p.g(bVar, "player");
            p.g(error, "error");
            a.this.a(error);
        }

        public void a(io.bidmachine.rendering.internal.adform.video.player.b bVar, long j4) {
            p.g(bVar, "player");
            a.this.q().a(bVar.g(), j4);
        }

        public void a(io.bidmachine.rendering.internal.adform.video.player.b bVar) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaFirstQuartile();
            }
            a.this.q().k();
        }

        public void a(io.bidmachine.rendering.internal.adform.video.player.b bVar, float f) {
            p.g(bVar, "player");
            VideoMeasurer videoMeasurer = a.this.r;
            if (videoMeasurer != null) {
                videoMeasurer.onMediaVolumeChanged(f);
            }
        }
    }

    public final class b implements io.bidmachine.rendering.internal.repository.a.a {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(Uri uri) {
            p.g(uri, "uri");
            UiUtils.onUiThread(new k(a.this, uri));
        }

        public void onError(Error error) {
            p.g(error, "error");
            a.this.a(error);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(a aVar, Uri uri) {
            p.g(aVar, "this$0");
            p.g(uri, "$uri");
            try {
                io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
                if (bVar != null) {
                    bVar.a(uri);
                    bVar.prepare();
                }
            } catch (Throwable th) {
                o.b(th);
                aVar.a(Error.Companion.create(th));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, io.bidmachine.rendering.internal.repository.a aVar, AdElementParams adElementParams, c cVar, io.bidmachine.rendering.internal.event.b bVar, io.bidmachine.rendering.internal.detector.brokencreative.a aVar2, VideoMeasurer videoMeasurer) {
        super(context, aVar, adElementParams, cVar, bVar, aVar2);
        p.g(context, "context");
        p.g(aVar, "repository");
        p.g(adElementParams, "adElementParams");
        p.g(cVar, "adFormListener");
        p.g(bVar, "eventCallback");
        this.r = videoMeasurer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.a();
        }
        aVar.s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(a aVar) {
        p.g(aVar, "this$0");
        aVar.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.play();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(a aVar) {
        p.g(aVar, "this$0");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        if (bVar != null) {
            bVar.i();
        }
    }

    public void B() {
        super.B();
        VideoMeasurer videoMeasurer = this.r;
        if (videoMeasurer != null) {
            videoMeasurer.onShown();
        }
    }

    public final void E() {
        UiUtils.onUiThread(new f(this));
    }

    @Override // io.bidmachine.rendering.internal.y, io.bidmachine.rendering.internal.q
    public void l() {
        UiUtils.onUiThread(new h(this));
    }

    @Override // io.bidmachine.rendering.internal.y, io.bidmachine.rendering.internal.t
    public void m() {
        UiUtils.onUiThread(new e(this));
    }

    public View x() {
        io.bidmachine.rendering.internal.adform.video.player.b bVar = this.s;
        if (bVar != null) {
            return bVar.p();
        }
        return null;
    }

    public void y() {
        super.y();
        VideoMeasurer videoMeasurer = this.r;
        if (videoMeasurer != null) {
            videoMeasurer.onClicked();
        }
    }

    public void z() {
        s sVar;
        VideoMeasurer videoMeasurer = this.r;
        if (videoMeasurer != null) {
            videoMeasurer.destroy(new g(this));
            sVar = s.a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            E();
        }
    }

    @Override // io.bidmachine.rendering.internal.c
    public void c() {
        Resource resource = h().getResource();
        String source = null;
        ResourceSource source2 = resource != null ? resource.getSource() : null;
        if (source2 == null) {
            source = h().getSource();
        } else if (source2 instanceof UrlResourceSource) {
            source = ((UrlResourceSource) source2).getUrl();
        } else {
            b("Invalid resource type (" + source2.getClass().getSimpleName() + "), it should be UrlResourceSource");
        }
        MediaSource mediaSourceFromUrl = MediaSource.Companion.fromUrl(source);
        if (mediaSourceFromUrl != null) {
            UiUtils.onUiThread(new uf.a(this, mediaSourceFromUrl.getDeliveryType() == MediaSource.DeliveryType.STREAM ? "exo" : h().getCustomParam("player")));
            w().c(mediaSourceFromUrl, new b());
            return;
        }
        a(new Error("Invalid adm url (" + source + ')'));
    }

    @Override // io.bidmachine.rendering.internal.c
    public void d() {
        UiUtils.onUiThread(new uf.c(this));
    }

    @Override // io.bidmachine.rendering.internal.y, io.bidmachine.rendering.internal.w
    public void e() {
        UiUtils.onUiThread(new uf.b(this));
    }

    @Override // io.bidmachine.rendering.internal.c
    public void f() {
        super.f();
        UiUtils.onUiThread(new i(this));
    }

    @Override // io.bidmachine.rendering.internal.y, io.bidmachine.rendering.internal.q
    public void i() {
        UiUtils.onUiThread(new uf.d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar, String str) {
        p.g(aVar, "this$0");
        try {
            io.bidmachine.rendering.internal.adform.video.player.b bVarA = io.bidmachine.rendering.internal.adform.video.player.c.a(aVar.v(), str);
            bVarA.a(aVar.new C0001a());
            VideoMeasurer videoMeasurer = aVar.r;
            if (videoMeasurer != null) {
                videoMeasurer.onViewCreated(bVarA.p());
            }
            aVar.s = bVarA;
        } catch (Throwable th) {
            o.b(th);
            aVar.a(Error.Companion.create(th));
        }
    }

    @Override // io.bidmachine.rendering.internal.y, io.bidmachine.rendering.internal.g
    public void b() {
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Error error) {
        VideoMeasurer videoMeasurer = this.r;
        if (videoMeasurer != null) {
            videoMeasurer.onError(error);
        }
        t().a(this, error);
    }

    @Override // io.bidmachine.rendering.internal.c
    public void a(ViewGroup viewGroup) {
        p.g(viewGroup, "viewGroup");
        UiUtils.onUiThread(new j(this, viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a aVar, ViewGroup viewGroup) {
        p.g(aVar, "this$0");
        p.g(viewGroup, "$viewGroup");
        io.bidmachine.rendering.internal.adform.video.player.b bVar = aVar.s;
        VideoMeasurer videoMeasurer = aVar.r;
        if (videoMeasurer == null || bVar == null) {
            return;
        }
        videoMeasurer.onViewAddedToContainer(bVar.p(), viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Error error) {
        VideoMeasurer videoMeasurer = this.r;
        if (videoMeasurer != null) {
            videoMeasurer.onError(error);
        }
        t().c(this, error);
    }
}
