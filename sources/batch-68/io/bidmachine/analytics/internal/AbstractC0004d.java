package io.bidmachine.analytics.internal;

import io.bidmachine.analytics.ReaderConfig;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class AbstractC0004d extends i {
    public abstract File a(ReaderConfig.Rule rule);

    public Object a(ReaderConfig.Rule rule, mh.c<? super String> cVar) {
        return a(this, rule, cVar);
    }

    public static /* synthetic */ Object a(AbstractC0004d abstractC0004d, ReaderConfig.Rule rule, mh.c<? super String> cVar) throws FileNotFoundException {
        File fileA = abstractC0004d.a(rule);
        if (!fileA.exists()) {
            throw new FileNotFoundException();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(fileA.lastModified());
        sb.append('_');
        sb.append(fileA.length());
        return sb.toString();
    }
}
