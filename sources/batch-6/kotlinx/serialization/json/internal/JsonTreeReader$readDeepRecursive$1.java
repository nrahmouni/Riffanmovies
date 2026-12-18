package kotlinx.serialization.json.internal;

import ih.b;
import ih.s;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.q;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {112}, m = "invokeSuspend")
public final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements q<b<s, kotlinx.serialization.json.b>, s, c<? super kotlinx.serialization.json.b>, Object> {
    private /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ JsonTreeReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeReader$readDeepRecursive$1(JsonTreeReader jsonTreeReader, c<? super JsonTreeReader$readDeepRecursive$1> cVar) {
        super(3, cVar);
        this.this$0 = jsonTreeReader;
    }

    public final Object invoke(b<s, kotlinx.serialization.json.b> bVar, s sVar, c<? super kotlinx.serialization.json.b> cVar) {
        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this.this$0, cVar);
        jsonTreeReader$readDeepRecursive$1.L$0 = bVar;
        return jsonTreeReader$readDeepRecursive$1.invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            b bVar = (b) this.L$0;
            byte bE = this.this$0.a.E();
            if (bE == 1) {
                return this.this$0.j(true);
            }
            if (bE == 0) {
                return this.this$0.j(false);
            }
            if (bE == 6) {
                JsonTreeReader jsonTreeReader = this.this$0;
                this.label = 1;
                obj = jsonTreeReader.h(bVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (bE == 8) {
                    return this.this$0.f();
                }
                xi.a.y(this.this$0.a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        return (kotlinx.serialization.json.b) obj;
    }
}
