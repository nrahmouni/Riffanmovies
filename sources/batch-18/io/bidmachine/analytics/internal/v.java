package io.bidmachine.analytics.internal;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class v extends d {
    public static final a h = new a(null);
    private final String g = "aexs";

    public File a(ReaderConfig.Rule rule) {
        return new File(s0.b(rule.getPath()));
    }

    public void d(Context context) {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public String a() {
        return this.g;
    }
}
