package kotlinx.serialization;

import java.util.List;
import jh.r;
import wh.p;

/* JADX INFO: compiled from: SerializationExceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MissingFieldException extends SerializationException {
    private final List<String> missingFields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingFieldException(List<String> list, String str, Throwable th2) {
        super(str, th2);
        p.g(list, "missingFields");
        this.missingFields = list;
    }

    public final List<String> getMissingFields() {
        return this.missingFields;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MissingFieldException(List<String> list, String str) {
        String str2;
        p.g(list, "missingFields");
        p.g(str, "serialName");
        if (list.size() == 1) {
            str2 = "Field '" + list.get(0) + "' is required for type with serial name '" + str + "', but it was missing";
        } else {
            str2 = "Fields " + list + " are required for type with serial name '" + str + "', but they were missing";
        }
        this(list, str2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MissingFieldException(String str, String str2) {
        this(r.b(str), "Field '" + str + "' is required for type with serial name '" + str2 + "', but it was missing", null);
        p.g(str, "missingField");
        p.g(str2, "serialName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MissingFieldException(String str) {
        this(r.b(str), "Field '" + str + "' is required, but it was missing", null);
        p.g(str, "missingField");
    }
}
