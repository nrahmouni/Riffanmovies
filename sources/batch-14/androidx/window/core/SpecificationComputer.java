package androidx.window.core;

import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class SpecificationComputer<T> {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: SpecificationComputer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static /* synthetic */ SpecificationComputer startSpecification$default(Companion companion, Object obj, String str, VerificationMode verificationMode, Logger logger, int i, Object obj2) {
            if ((i & 2) != 0) {
                verificationMode = BuildConfig.INSTANCE.getVerificationMode();
            }
            if ((i & 4) != 0) {
                logger = AndroidLogger.INSTANCE;
            }
            return companion.startSpecification(obj, str, verificationMode, logger);
        }

        public final <T> SpecificationComputer<T> startSpecification(T t, String str, VerificationMode verificationMode, Logger logger) {
            p.g(t, "<this>");
            p.g(str, "tag");
            p.g(verificationMode, "verificationMode");
            p.g(logger, "logger");
            return new ValidSpecification(t, str, verificationMode, logger);
        }
    }

    /* JADX INFO: compiled from: SpecificationComputer.kt */
    public enum VerificationMode {
        STRICT,
        LOG,
        QUIET
    }

    public abstract T compute();

    public abstract SpecificationComputer<T> require(String str, l<? super T, Boolean> lVar);

    public final String createMessage(Object obj, String str) {
        p.g(obj, "value");
        p.g(str, "message");
        return str + " value: " + obj;
    }
}
