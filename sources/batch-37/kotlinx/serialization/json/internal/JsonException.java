package kotlinx.serialization.json.internal;

import kotlinx.serialization.SerializationException;
import wh.p;

/* JADX INFO: compiled from: JsonExceptions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class JsonException extends SerializationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonException(String str) {
        super(str);
        p.g(str, "message");
    }
}
