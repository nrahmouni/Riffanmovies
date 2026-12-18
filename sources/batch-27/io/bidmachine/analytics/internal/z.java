package io.bidmachine.analytics.internal;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class z extends d {
    public static final a i = new a(null);
    private final File g;
    private final String h = "aints";

    public File a(ReaderConfig.Rule rule) {
        return new File(this.g, s0.b(rule.getPath()));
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
        return this.h;
    }

    public z(File file) {
        this.g = file;
    }
}
