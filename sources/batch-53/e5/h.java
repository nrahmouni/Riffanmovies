package e5;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import io.bidmachine.media3.common.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public final int a;
    public final int b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f82h;
    public final int i;
    public final long j;

    @Nullable
    public final a k;

    @Nullable
    public final Metadata l;

    public h(byte[] bArr, int i) {
        q qVar = new q(bArr);
        qVar.o(i * 8);
        this.a = qVar.h(16);
        this.b = qVar.h(16);
        this.c = qVar.h(24);
        this.f80d = qVar.h(24);
        int iH = qVar.h(20);
        this.f81e = iH;
        this.f = l(iH);
        this.g = qVar.h(3) + 1;
        int iH2 = qVar.h(5) + 1;
        this.f82h = iH2;
        this.i = g(iH2);
        this.j = qVar.j(36);
        this.k = null;
        this.l = null;
    }

    public static int g(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int l(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.b = jArr2;
        }
    }

    public h c(@Nullable a aVar) {
        return new h(this.a, this.b, this.c, this.f80d, this.f81e, this.g, this.f82h, this.j, aVar, this.l);
    }

    public long e() {
        long j;
        long j2;
        int i = this.f80d;
        if (i > 0) {
            j = (((long) i) + ((long) this.c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.a;
            j = ((((i2 != this.b || i2 <= 0) ? 4096L : i2) * ((long) this.g)) * ((long) this.f82h)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public int f() {
        return this.f82h * this.f81e * this.g;
    }

    public long h() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.f81e);
    }

    public Format i(byte[] bArr, @Nullable Metadata metadata) {
        bArr[4] = -128;
        int i = this.f80d;
        if (i <= 0) {
            i = -1;
        }
        Metadata metadataJ = j(metadata);
        return Format.n(null, MimeTypes.AUDIO_FLAC, null, f(), i, this.g, this.f81e, -1, 0, 0, Collections.singletonList(bArr), null, 0, null, metadataJ);
    }

    @Nullable
    public Metadata j(@Nullable Metadata metadata) {
        Metadata metadata2 = this.l;
        return metadata2 == null ? metadata : metadata2.b(metadata);
    }

    public long k(long j) {
        return h0.r((j * ((long) this.f81e)) / 1000000, 0L, this.j - 1);
    }

    @Nullable
    public static Metadata a(List<String> list, List<PictureFrame> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrV0 = h0.v0(str, "=");
            if (strArrV0.length != 2) {
                k.h("FlacStreamMetadata", "Failed to parse Vorbis comment: " + str);
            } else {
                arrayList.add(new VorbisComment(strArrV0[0], strArrV0[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public h b(List<PictureFrame> list) {
        return new h(this.a, this.b, this.c, this.f80d, this.f81e, this.g, this.f82h, this.j, this.k, j(a(Collections.emptyList(), list)));
    }

    public h d(List<String> list) {
        return new h(this.a, this.b, this.c, this.f80d, this.f81e, this.g, this.f82h, this.j, this.k, j(a(list, Collections.emptyList())));
    }

    public h(int i, int i2, int i3, int i4, int i5, int i6, int i8, long j, @Nullable a aVar, @Nullable Metadata metadata) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f80d = i4;
        this.f81e = i5;
        this.f = l(i5);
        this.g = i6;
        this.f82h = i8;
        this.i = g(i8);
        this.j = j;
        this.k = aVar;
        this.l = metadata;
    }
}
