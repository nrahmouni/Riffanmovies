package n4;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.d0;
import e5.r;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: WebvttExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class p implements o3.g {
    public static final Pattern g = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern h = Pattern.compile("MPEGTS:(-?\\d+)");

    @Nullable
    public final String a;
    public final d0 b;
    public o3.i d;
    public int f;
    public final r c = new r();
    public byte[] e = new byte[1024];

    public void release() {
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        hVar.peekFully(this.e, 0, 6, false);
        this.c.J(this.e, 6);
        if (z4.h.b(this.c)) {
            return true;
        }
        hVar.peekFully(this.e, 6, 3, false);
        this.c.J(this.e, 9);
        return z4.h.b(this.c);
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        e5.a.e(this.d);
        int length = (int) hVar.getLength();
        int i = this.f;
        byte[] bArr = this.e;
        if (i == bArr.length) {
            this.e = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.e;
        int i2 = this.f;
        int i3 = hVar.read(bArr2, i2, bArr2.length - i2);
        if (i3 != -1) {
            int i4 = this.f + i3;
            this.f = i4;
            if (length == -1 || i4 != length) {
                return 0;
            }
        }
        e();
        return -1;
    }

    public void c(o3.i iVar) {
        this.d = iVar;
        iVar.c(new s.b(-9223372036854775807L));
    }

    public final u d(long j) {
        u uVarTrack = this.d.track(0, 3);
        uVarTrack.a(Format.z(null, "text/vtt", null, -1, 0, this.a, null, j));
        this.d.endTracks();
        return uVarTrack;
    }

    public final void e() throws ParserException {
        r rVar = new r(this.e);
        z4.h.e(rVar);
        long jF = 0;
        long jD = 0;
        for (String strL = rVar.l(); !TextUtils.isEmpty(strL); strL = rVar.l()) {
            if (strL.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = g.matcher(strL);
                if (!matcher.find()) {
                    throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strL);
                }
                Matcher matcher2 = h.matcher(strL);
                if (!matcher2.find()) {
                    throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strL);
                }
                jD = z4.h.d(matcher.group(1));
                jF = d0.f(Long.parseLong(matcher2.group(1)));
            }
        }
        Matcher matcherA = z4.h.a(rVar);
        if (matcherA == null) {
            d(0L);
            return;
        }
        long jD2 = z4.h.d(matcherA.group(1));
        long jB = this.b.b(d0.i((jF + jD2) - jD));
        u uVarD = d(jB - jD2);
        this.c.J(this.e, this.f);
        uVarD.d(this.c, this.f);
        uVarD.c(jB, 1, this.f, 0, null);
    }

    public void seek(long j, long j2) {
        throw new IllegalStateException();
    }

    public p(@Nullable String str, d0 d0Var) {
        this.a = str;
        this.b = d0Var;
    }
}
