package sg.bigo.ads.ad.interstitial.b;

import androidx.annotation.CallSuper;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.utils.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public sg.bigo.ads.ad.b.c a;
    public w b;
    public n f;
    public InterfaceC0016a g;
    public boolean d = false;
    public boolean e = false;
    public boolean h = true;
    public int c = 1;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.b.a$1, reason: invalid class name */
    public class AnonymousClass1 extends c {
        public AnonymousClass1(VideoController.b bVar) {
            super(bVar, (byte) 0);
        }

        @Override // sg.bigo.ads.ad.interstitial.b.a.c
        public final void onVideoEnd() {
            a aVar = a.this;
            aVar.d = true;
            a.a(aVar);
            super.onVideoEnd();
        }

        @Override // sg.bigo.ads.ad.interstitial.b.a.c
        public final void onVideoPause() {
            a.this.b(true);
            super.onVideoPause();
        }

        @Override // sg.bigo.ads.ad.interstitial.b.a.c
        public final void onVideoPlay() {
            a.this.a(true);
            super.onVideoPlay();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.b.a$2, reason: invalid class name */
    public class AnonymousClass2 extends b {
        public AnonymousClass2(VideoController.d dVar) {
            super(dVar, (byte) 0);
        }

        @Override // sg.bigo.ads.ad.interstitial.b.a.b
        public final void a(int i, int i2) {
            a aVar = a.this;
            if (aVar.g != null && !aVar.a()) {
                a.this.g.b(i2 - i);
            }
            super.a(i, i2);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.b.a$3, reason: invalid class name */
    public class AnonymousClass3 extends n {
        public AnonymousClass3(long j, long j2) {
            super(j, j2);
        }

        public final void a() {
            a aVar = a.this;
            aVar.e = true;
            if (aVar.h) {
                a.a(aVar);
            }
        }

        public final void a(long j) {
            a aVar = a.this;
            if (aVar.h && aVar.g != null && aVar.a()) {
                a.this.g.b(j);
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0016a {
        void a(boolean z, boolean z2);

        void ah();

        void ai();

        void b(long j);
    }

    public static class b implements VideoController.d {
        private final VideoController.d a;

        private b(VideoController.d dVar) {
            this.a = dVar;
        }

        public /* synthetic */ b(VideoController.d dVar, byte b) {
            this(dVar);
        }

        @CallSuper
        public void a(int i, int i2) {
            VideoController.d dVar = this.a;
            if (dVar != null) {
                dVar.a(i, i2);
            }
        }
    }

    public static class c implements VideoController.b {
        private final VideoController.b a;

        private c(VideoController.b bVar) {
            this.a = bVar;
        }

        public /* synthetic */ c(VideoController.b bVar, byte b) {
            this(bVar);
        }

        @CallSuper
        public final void a() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @CallSuper
        public final void b() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }

        @CallSuper
        public void onMuteChange(boolean z) {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onMuteChange(z);
            }
        }

        @CallSuper
        public void onVideoEnd() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoEnd();
            }
        }

        @CallSuper
        public void onVideoPause() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoPause();
            }
        }

        @CallSuper
        public void onVideoPlay() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoPlay();
            }
        }

        @CallSuper
        public void onVideoStart() {
            VideoController.b bVar = this.a;
            if (bVar != null) {
                bVar.onVideoStart();
            }
        }
    }

    public static /* synthetic */ void a(a aVar) {
        if (!aVar.a()) {
            if (aVar.d) {
                aVar.b();
                return;
            }
            sg.bigo.ads.common.t.a.a(0, "CountdownHelper", "invalid status, isCountdownIgnoreVideoProgress=" + aVar.a() + ", mVideoEnd=" + aVar.d);
            return;
        }
        if (aVar.e) {
            aVar.b();
            return;
        }
        sg.bigo.ads.ad.b.c cVar = aVar.a;
        VideoController videoController = cVar != null ? cVar.getVideoController() : null;
        if (videoController == null || videoController.isPlaying()) {
            return;
        }
        videoController.play();
    }

    private void b() {
        InterfaceC0016a interfaceC0016a = this.g;
        if (interfaceC0016a != null) {
            interfaceC0016a.a(a(), this.d);
        }
    }

    public final void a(boolean z) {
        if (z && !a()) {
            InterfaceC0016a interfaceC0016a = this.g;
            if (interfaceC0016a != null) {
                interfaceC0016a.ah();
                return;
            }
            return;
        }
        if (z || !a()) {
            return;
        }
        n nVar = this.f;
        if (nVar != null && nVar.e()) {
            this.f.c();
        }
        InterfaceC0016a interfaceC0016a2 = this.g;
        if (interfaceC0016a2 != null) {
            interfaceC0016a2.ah();
        }
    }

    public final boolean a() {
        return this.c == 2;
    }

    public final void b(boolean z) {
        if (z && !a()) {
            InterfaceC0016a interfaceC0016a = this.g;
            if (interfaceC0016a != null) {
                interfaceC0016a.ai();
                return;
            }
            return;
        }
        if (z || !a()) {
            return;
        }
        n nVar = this.f;
        if (nVar != null) {
            nVar.d();
        }
        InterfaceC0016a interfaceC0016a2 = this.g;
        if (interfaceC0016a2 != null) {
            interfaceC0016a2.ai();
        }
    }
}
