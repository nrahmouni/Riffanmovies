package ul;

import java.util.Arrays;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: DLNACaps.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class g {
    public final String[] a;

    public static g b(String str) throws InvalidValueException {
        if (str == null || str.length() == 0) {
            return new g(new String[0]);
        }
        String[] strArrSplit = str.split(",");
        String[] strArr = new String[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            strArr[i] = strArrSplit[i].trim();
        }
        return new g(strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Arrays.equals(this.a, ((g) obj).a);
    }

    public String[] a() {
        return this.a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public g(String[] strArr) {
        this.a = strArr;
    }

    public String toString() {
        return il.f.g(a());
    }
}
