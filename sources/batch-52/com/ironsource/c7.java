package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c7 implements tv {
    private final gm a;
    private final AdSize b;

    public static final class a extends Lambda implements vh.a<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.a("Load task config is null");
        }
    }

    public static final class b extends Lambda implements vh.a<IronSourceError> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final IronSourceError invoke() {
            return tb.a.l();
        }
    }

    public c7(gm gmVar, AdSize adSize) {
        this.a = gmVar;
        this.b = adSize;
    }

    public void a() {
        a(this.a != null, a.a);
        a(this.b != null, b.a);
    }
}
