package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface q {

    public static final class a {
        private final String a;

        public a(String str) {
            wh.p.g(str, "adFormat");
            this.a = str;
        }

        public final IronSourceError a(h hVar) {
            wh.p.g(hVar, "loadParams");
            h.b bVar = (h.b) hVar;
            if (bVar.f() == null) {
                return new IronSourceError(IronSourceError.ERROR_DO_RV_LOAD_MISSING_ACTIVITY, this.a + " was initialized and loaded without Activity");
            }
            if (bVar.g() == null) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing banner layout");
            }
            if (bVar.g().isDestroyed()) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Banner layout is destroyed");
            }
            ISBannerSize size = bVar.g().getSize();
            if (size == null) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing banner size");
            }
            if ("CUSTOM" == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Unsupported banner size. Height and width must be bigger than 0");
            }
            if (bVar.c() == null) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing instance Id");
            }
            String strB = bVar.b();
            if ((strB == null || strB.length() == 0) && hVar.d()) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing adm");
            }
            return null;
        }
    }

    public static final class b {
        private final String a;

        public b(String str) {
            wh.p.g(str, "adFormat");
            this.a = str;
        }

        public final IronSourceError a(h.d dVar) {
            wh.p.g(dVar, "loadParams");
            if (dVar.e() == null) {
                return new IronSourceError(IronSourceError.ERROR_DO_RV_LOAD_MISSING_ACTIVITY, this.a + " was initialized and loaded without Activity");
            }
            if (dVar.c() == null) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing instance Id");
            }
            String strB = dVar.b();
            if ((strB == null || strB.length() == 0) && dVar.d()) {
                return new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Missing adm");
            }
            return null;
        }
    }

    IronSourceError a();
}
