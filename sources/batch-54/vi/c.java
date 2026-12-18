package vi;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final Void a(di.c<?> cVar, di.c<?> cVar2) {
        wh.p.g(cVar, "subClass");
        wh.p.g(cVar2, "baseClass");
        String strF = cVar.f();
        if (strF == null) {
            strF = String.valueOf(cVar);
        }
        b(strF, cVar2);
        throw new KotlinNothingValueException();
    }

    public static final Void b(String str, di.c<?> cVar) {
        String str2;
        wh.p.g(cVar, "baseClass");
        String str3 = "in the scope of '" + cVar.f() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default polymorphic serializers were registered " + str3;
        } else {
            str2 = "Class '" + str + "' is not registered for polymorphic serialization " + str3 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        }
        throw new SerializationException(str2);
    }
}
