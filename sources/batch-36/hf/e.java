package hf;

import io.bidmachine.media3.common.util.Consumer;
import io.bidmachine.media3.extractor.text.CuesWithTiming;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class e implements Consumer {
    public final /* synthetic */ io.bidmachine.media3.extractor.text.a a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(io.bidmachine.media3.extractor.text.a aVar, long j2, int i) {
        this.a = aVar;
        this.b = j2;
        this.c = i;
    }

    public final void accept(Object obj) {
        io.bidmachine.media3.extractor.text.a.a(this.a, this.b, this.c, (CuesWithTiming) obj);
    }
}
