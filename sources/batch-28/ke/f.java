package ke;

import io.bidmachine.media3.datasource.DataSource;
import io.bidmachine.media3.exoplayer.source.DefaultMediaSourceFactory;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class f implements k5.p {
    public final /* synthetic */ Class a;
    public final /* synthetic */ DataSource.Factory b;

    public /* synthetic */ f(Class cls, DataSource.Factory factory) {
        this.a = cls;
        this.b = factory;
    }

    public final Object get() {
        return DefaultMediaSourceFactory.a.b(this.a, this.b);
    }
}
