package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.h0;
import l3.k;
import l3.l;

/* JADX INFO: compiled from: AudioRendererEventListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioRendererEventListener.java */
    public static final class C0021a {

        @Nullable
        public final Handler a;

        @Nullable
        public final a b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(int i) {
            ((a) h0.i(this.b)).onAudioSessionId(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(int i, long j, long j2) {
            ((a) h0.i(this.b)).onAudioSinkUnderrun(i, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(String str, long j, long j2) {
            ((a) h0.i(this.b)).onAudioDecoderInitialized(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(m3.d dVar) {
            ((a) h0.i(this.b)).e(dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Format format) {
            ((a) h0.i(this.b)).w(format);
        }

        public void g(int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l(this, i));
            }
        }

        public void h(int i, long j, long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l3.h(this, i, j, j2));
            }
        }

        public void i(String str, long j, long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new k(this, str, j, j2));
            }
        }

        public void k(m3.d dVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l3.j(this, dVar));
            }
        }

        public void l(Format format) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l3.i(this, format));
            }
        }

        public C0021a(@Nullable Handler handler, @Nullable a aVar) {
            Handler handler2;
            if (aVar != null) {
                handler2 = (Handler) e5.a.e(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(m3.d dVar) {
            dVar.a();
            ((a) h0.i(this.b)).g(dVar);
        }

        public void j(m3.d dVar) {
            dVar.a();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l3.g(this, dVar));
            }
        }
    }

    default void e(m3.d dVar) {
    }

    default void g(m3.d dVar) {
    }

    default void onAudioDecoderInitialized(String str, long j, long j2) {
    }

    default void onAudioSessionId(int i) {
    }

    default void onAudioSinkUnderrun(int i, long j, long j2) {
    }

    default void w(Format format) {
    }
}
