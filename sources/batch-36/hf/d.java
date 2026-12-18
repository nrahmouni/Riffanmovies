package hf;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Consumer;
import io.bidmachine.media3.extractor.text.CuesWithTiming;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d implements Consumer {
    public final /* synthetic */ ImmutableList.a a;

    public /* synthetic */ d(ImmutableList.a aVar) {
        this.a = aVar;
    }

    public final void accept(Object obj) {
        this.a.i((CuesWithTiming) obj);
    }
}
