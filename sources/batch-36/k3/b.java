package k3;

import a5.c;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import i4.b0;
import i4.r;
import j3.k0;
import j3.u0;
import java.io.IOException;
import m3.d;

/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface b {
    default void A(a aVar, int i) {
    }

    default void B(a aVar, b0.b bVar, b0.c cVar, IOException iOException, boolean z) {
    }

    default void C(a aVar, b0.c cVar) {
    }

    default void D(a aVar, TrackGroupArray trackGroupArray, c cVar) {
    }

    default void E(a aVar, @Nullable Surface surface) {
    }

    default void F(a aVar, int i) {
    }

    default void G(a aVar, b0.b bVar, b0.c cVar) {
    }

    default void H(a aVar, boolean z) {
    }

    default void I(a aVar, int i, long j2, long j4) {
    }

    default void J(a aVar) {
    }

    default void K(a aVar) {
    }

    default void L(a aVar, boolean z) {
    }

    default void M(a aVar, int i, long j2, long j4) {
    }

    default void a(a aVar) {
    }

    default void b(a aVar) {
    }

    default void c(a aVar, boolean z) {
    }

    default void d(a aVar, boolean z, int i) {
    }

    default void e(a aVar, int i, d dVar) {
    }

    default void f(a aVar, b0.b bVar, b0.c cVar) {
    }

    default void g(a aVar) {
    }

    default void h(a aVar, int i, long j2) {
    }

    default void i(a aVar, int i, int i2, int i3, float f) {
    }

    default void j(a aVar, ExoPlaybackException exoPlaybackException) {
    }

    default void k(a aVar, int i) {
    }

    default void l(a aVar) {
    }

    default void m(a aVar, int i) {
    }

    default void n(a aVar, k0 k0Var) {
    }

    default void o(a aVar, int i, Format format) {
    }

    default void p(a aVar, int i) {
    }

    default void q(a aVar, int i, String str, long j2) {
    }

    default void r(a aVar, Metadata metadata) {
    }

    default void s(a aVar, Exception exc) {
    }

    default void t(a aVar) {
    }

    default void u(a aVar) {
    }

    default void v(a aVar, int i, d dVar) {
    }

    default void w(a aVar, b0.b bVar, b0.c cVar) {
    }

    default void x(a aVar, b0.c cVar) {
    }

    default void y(a aVar) {
    }

    default void z(a aVar, int i, int i2) {
    }

    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class a {
        public final long a;
        public final u0 b;
        public final int c;

        @Nullable
        public final r.a d;
        public final long e;
        public final long f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f116g;

        public a(long j2, u0 u0Var, int i, @Nullable r.a aVar, long j4, long j5, long j6) {
            this.a = j2;
            this.b = u0Var;
            this.c = i;
            this.d = aVar;
            this.e = j4;
            this.f = j5;
            this.f116g = j6;
        }
    }
}
