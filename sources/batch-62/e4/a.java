package e4;

import a4.c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import e5.d0;
import e5.q;
import e5.r;
import java.nio.ByteBuffer;
import m3.e;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements a4.a {
    public final r a = new r();
    public final q b = new q();
    public d0 c;

    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(((e) cVar).b);
        d0 d0Var = this.c;
        if (d0Var == null || cVar.g != d0Var.e()) {
            d0 d0Var2 = new d0(((e) cVar).d);
            this.c = d0Var2;
            d0Var2.a(((e) cVar).d - cVar.g);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.J(bArrArray, iLimit);
        this.b.n(bArrArray, iLimit);
        this.b.q(39);
        long jH = (((long) this.b.h(1)) << 32) | ((long) this.b.h(32));
        this.b.q(20);
        int iH = this.b.h(12);
        int iH2 = this.b.h(8);
        Metadata.Entry spliceNullCommand = null;
        this.a.M(14);
        if (iH2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iH2 == 255) {
            spliceNullCommand = PrivateCommand.a(this.a, iH, jH);
        } else if (iH2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.a(this.a);
        } else if (iH2 == 5) {
            spliceNullCommand = SpliceInsertCommand.a(this.a, jH, this.c);
        } else if (iH2 == 6) {
            spliceNullCommand = TimeSignalCommand.a(this.a, jH, this.c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(new Metadata.Entry[]{spliceNullCommand});
    }
}
