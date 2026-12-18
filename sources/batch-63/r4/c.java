package r4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class c extends m3.g<h, i, SubtitleDecoderException> implements f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f45n;

    public c(String str) {
        super(new h[2], new i[2]);
        this.f45n = str;
        q(1024);
    }

    @Override // r4.f
    public void setPositionUs(long j2) {
    }

    public abstract e v(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public final h c() {
        return new h();
    }

    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public final i d() {
        return new d(this);
    }

    /* JADX INFO: renamed from: t, reason: from bridge method before code generation */
    public final SubtitleDecoderException e(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public final SubtitleDecoderException f(h hVar, i iVar, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(((m3.e) hVar).b);
            iVar.a(((m3.e) hVar).d, v(byteBuffer.array(), byteBuffer.limit(), z), hVar.g);
            iVar.clearFlag(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    public final void w(i iVar) {
        super.n(iVar);
    }
}
