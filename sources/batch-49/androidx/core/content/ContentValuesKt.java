package androidx.core.content;

import android.content.ContentValues;
import kotlin.Pair;

/* JADX INFO: compiled from: ContentValues.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ContentValuesKt {
    public static final ContentValues contentValuesOf(Pair<String, ? extends Object>... pairArr) {
        wh.p.g(pairArr, "pairs");
        ContentValues contentValues = new ContentValues(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String str = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 == null) {
                contentValues.putNull(str);
            } else if (objComponent2 instanceof String) {
                contentValues.put(str, (String) objComponent2);
            } else if (objComponent2 instanceof Integer) {
                contentValues.put(str, (Integer) objComponent2);
            } else if (objComponent2 instanceof Long) {
                contentValues.put(str, (Long) objComponent2);
            } else if (objComponent2 instanceof Boolean) {
                contentValues.put(str, (Boolean) objComponent2);
            } else if (objComponent2 instanceof Float) {
                contentValues.put(str, (Float) objComponent2);
            } else if (objComponent2 instanceof Double) {
                contentValues.put(str, (Double) objComponent2);
            } else if (objComponent2 instanceof byte[]) {
                contentValues.put(str, (byte[]) objComponent2);
            } else if (objComponent2 instanceof Byte) {
                contentValues.put(str, (Byte) objComponent2);
            } else {
                if (!(objComponent2 instanceof Short)) {
                    throw new IllegalArgumentException("Illegal value type " + objComponent2.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                contentValues.put(str, (Short) objComponent2);
            }
        }
        return contentValues;
    }
}
