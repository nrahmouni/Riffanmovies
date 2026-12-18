package q3;

import e5.h;
import java.io.IOException;
import java.util.Objects;
import o3.l;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends o3.a {

    /* JADX INFO: renamed from: q3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    public static final class C0009b implements o3.a.f {
        public final h a;
        public final int b;
        public final l.a c;

        public C0009b(h hVar, int i) {
            this.a = hVar;
            this.b = i;
            this.c = new l.a();
        }

        public o3.a.e a(o3.h hVar, long j2) throws InterruptedException, IOException {
            long position = hVar.getPosition();
            long jB = b(hVar);
            long peekPosition = hVar.getPeekPosition();
            hVar.advancePeekPosition(Math.max(6, this.a.c));
            long jB2 = b(hVar);
            long peekPosition2 = hVar.getPeekPosition();
            if (jB <= j2 && jB2 > j2) {
                return o3.a.e.e(peekPosition);
            }
            if (jB2 <= j2) {
                return o3.a.e.f(jB2, peekPosition2);
            }
            return o3.a.e.d(jB, position);
        }

        public final long b(o3.h hVar) throws InterruptedException, IOException {
            while (hVar.getPeekPosition() < hVar.getLength() - 6 && !l.h(hVar, this.a, this.b, this.c)) {
                hVar.advancePeekPosition(1);
            }
            if (hVar.getPeekPosition() >= hVar.getLength() - 6) {
                hVar.advancePeekPosition((int) (hVar.getLength() - hVar.getPeekPosition()));
                return this.a.j;
            }
            return this.c.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final h hVar, int i, long j2, long j3) {
        super(new o3.a.d() { // from class: q3.a
            public final long timeUsToTargetTime(long j4) {
                return hVar.k(j4);
            }
        }, new C0009b(hVar, i), hVar.h(), 0L, hVar.j, j2, j3, hVar.e(), Math.max(6, hVar.c));
        Objects.requireNonNull(hVar);
    }
}
