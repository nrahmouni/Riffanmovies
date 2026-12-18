package f5;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.h0;

/* JADX INFO: compiled from: VideoRendererEventListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface q {

    /* JADX INFO: compiled from: VideoRendererEventListener.java */
    public static final class a {

        @Nullable
        public final Handler a;

        @Nullable
        public final q b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(String str, long j, long j2) {
            ((q) h0.i(this.b)).onVideoDecoderInitialized(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(int i, long j) {
            ((q) h0.i(this.b)).onDroppedFrames(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(m3.d dVar) {
            ((q) h0.i(this.b)).h(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(Format format) {
            ((q) h0.i(this.b)).r(format);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Surface surface) {
            ((q) h0.i(this.b)).onRenderedFirstFrame(surface);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(int i, int i2, int i3, float f2) {
            ((q) h0.i(this.b)).onVideoSizeChanged(i, i2, i3, f2);
        }

        public void h(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.m(str, j, j2);
                    }
                });
            }
        }

        public void j(final int i, final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o(i, j);
                    }
                });
            }
        }

        public void k(final m3.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p(dVar);
                    }
                });
            }
        }

        public void l(final Format format) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.q(format);
                    }
                });
            }
        }

        public void t(@Nullable final Surface surface) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.r(surface);
                    }
                });
            }
        }

        public void u(final int i, final int i2, final int i3, final float f2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.s(i, i2, i3, f2);
                    }
                });
            }
        }

        public a(@Nullable Handler handler, @Nullable q qVar) {
            Handler handler2;
            if (qVar != null) {
                handler2 = (Handler) e5.a.e(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(m3.d dVar) {
            dVar.a();
            ((q) h0.i(this.b)).k(dVar);
        }

        public void i(final m3.d dVar) {
            dVar.a();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f5.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.n(dVar);
                    }
                });
            }
        }
    }

    default void h(m3.d dVar) {
    }

    default void k(m3.d dVar) {
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onRenderedFirstFrame(@Nullable Surface surface) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    default void onVideoSizeChanged(int i, int i2, int i3, float f2) {
    }

    default void r(Format format) {
    }
}
