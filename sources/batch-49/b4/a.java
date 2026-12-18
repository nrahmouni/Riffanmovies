package b4;

import a4.c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e5.r;
import java.nio.ByteBuffer;
import java.util.Arrays;
import m3.e;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a implements a4.a {
    @Override // a4.a
    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(((e) cVar).b);
        return new Metadata(new Metadata.Entry[]{b(new r(byteBuffer.array(), byteBuffer.limit()))});
    }

    public EventMessage b(r rVar) {
        return new EventMessage((String) e5.a.e(rVar.s()), (String) e5.a.e(rVar.s()), rVar.A(), rVar.A(), Arrays.copyOfRange(rVar.a, rVar.c(), rVar.d()));
    }
}
