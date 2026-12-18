package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class tq implements tv {
    private final gm a;

    public static final class a extends Lambda implements vh.a<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.d("Load task config is null");
        }
    }

    public tq(gm gmVar) {
        this.a = gmVar;
    }

    @Override // com.ironsource.tv
    public void a() {
        a(this.a != null, a.a);
    }
}
