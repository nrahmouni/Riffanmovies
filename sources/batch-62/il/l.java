package il;

import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: VariableValue.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class l {
    public static final Logger c = Logger.getLogger(l.class.getName());
    public final Datatype a;
    public final Object b;

    public void c(String str) {
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 13 && ((iCodePointAt < 32 || iCodePointAt > 55295) && ((iCodePointAt < 57344 || iCodePointAt > 65533) && (iCodePointAt < 65536 || iCodePointAt > 1114111)))) {
                c.warning("Found invalid XML char code: " + iCodePointAt);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public Datatype a() {
        return this.a;
    }

    public Object b() {
        return this.b;
    }

    public l(Datatype datatype, Object obj) throws InvalidValueException {
        this.a = datatype;
        this.b = obj instanceof String ? datatype.c((String) obj) : obj;
        if (f.a) {
            return;
        }
        if (a().f(b())) {
            c(toString());
            return;
        }
        throw new InvalidValueException("Invalid value for " + a() + ": " + b());
    }

    public String toString() {
        return a().e(b());
    }
}
