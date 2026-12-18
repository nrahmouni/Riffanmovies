package yi;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.modules.SerializersModuleCollector;
import ri.g;
import vh.l;
import vi.i1;
import wh.p;
import wh.s;
import wh.w;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends c {
    public final Map<di.c<?>, a> a;
    public final Map<di.c<?>, Map<di.c<?>, ri.b<?>>> b;
    public final Map<di.c<?>, l<?, g<?>>> c;
    public final Map<di.c<?>, Map<String, ri.b<?>>> d;
    public final Map<di.c<?>, l<String, ri.a<?>>> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Map<di.c<?>, ? extends a> map, Map<di.c<?>, ? extends Map<di.c<?>, ? extends ri.b<?>>> map2, Map<di.c<?>, ? extends l<?, ? extends g<?>>> map3, Map<di.c<?>, ? extends Map<String, ? extends ri.b<?>>> map4, Map<di.c<?>, ? extends l<? super String, ? extends ri.a<?>>> map5) {
        super(null);
        p.g(map, "class2ContextualFactory");
        p.g(map2, "polyBase2Serializers");
        p.g(map3, "polyBase2DefaultSerializerProvider");
        p.g(map4, "polyBase2NamedSerializers");
        p.g(map5, "polyBase2DefaultDeserializerProvider");
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
    }

    @Override // yi.c
    public void a(SerializersModuleCollector serializersModuleCollector) {
        p.g(serializersModuleCollector, "collector");
        for (Map.Entry<di.c<?>, a> entry : this.a.entrySet()) {
            di.c<?> key = entry.getKey();
            a value = entry.getValue();
            if (value instanceof a.C0003a) {
                p.e(key, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                ri.b<?> bVarB = ((a.C0003a) value).b();
                p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                serializersModuleCollector.d(key, bVarB);
            } else if (value instanceof a.b) {
                serializersModuleCollector.c(key, ((a.b) value).b());
            }
        }
        for (Map.Entry<di.c<?>, Map<di.c<?>, ri.b<?>>> entry2 : this.b.entrySet()) {
            di.c<?> key2 = entry2.getKey();
            for (Map.Entry<di.c<?>, ri.b<?>> entry3 : entry2.getValue().entrySet()) {
                di.c<?> key3 = entry3.getKey();
                ri.b<?> value2 = entry3.getValue();
                p.e(key2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                p.e(key3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                p.e(value2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                serializersModuleCollector.a(key2, key3, value2);
            }
        }
        for (Map.Entry<di.c<?>, l<?, g<?>>> entry4 : this.c.entrySet()) {
            di.c<?> key4 = entry4.getKey();
            l<?, g<?>> value3 = entry4.getValue();
            p.e(key4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            p.e(value3, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            serializersModuleCollector.b(key4, (l) w.d(value3, 1));
        }
        for (Map.Entry<di.c<?>, l<String, ri.a<?>>> entry5 : this.e.entrySet()) {
            di.c<?> key5 = entry5.getKey();
            l<String, ri.a<?>> value4 = entry5.getValue();
            p.e(key5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            p.e(value4, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            serializersModuleCollector.e(key5, (l) w.d(value4, 1));
        }
    }

    @Override // yi.c
    public <T> ri.b<T> b(di.c<T> cVar, List<? extends ri.b<?>> list) {
        p.g(cVar, "kClass");
        p.g(list, "typeArgumentsSerializers");
        a aVar = this.a.get(cVar);
        ri.b<?> bVarA = aVar != null ? aVar.a(list) : null;
        if (bVarA instanceof ri.b) {
            return (ri.b<T>) bVarA;
        }
        return null;
    }

    @Override // yi.c
    public <T> ri.a<? extends T> d(di.c<? super T> cVar, String str) {
        p.g(cVar, "baseClass");
        Map<String, ri.b<?>> map = this.d.get(cVar);
        ri.b<?> bVar = map != null ? map.get(str) : null;
        if (!(bVar instanceof ri.b)) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        l<String, ri.a<?>> lVar = this.e.get(cVar);
        l<String, ri.a<?>> lVar2 = w.i(lVar, 1) ? lVar : null;
        if (lVar2 != null) {
            return (ri.a) lVar2.invoke(str);
        }
        return null;
    }

    @Override // yi.c
    public <T> g<T> e(di.c<? super T> cVar, T t) {
        p.g(cVar, "baseClass");
        p.g(t, "value");
        if (!i1.i(t, cVar)) {
            return null;
        }
        Map<di.c<?>, ri.b<?>> map = this.b.get(cVar);
        ri.b<?> bVar = map != null ? map.get(s.b(t.getClass())) : null;
        if (!(bVar instanceof g)) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        l<?, g<?>> lVar = this.c.get(cVar);
        l<?, g<?>> lVar2 = w.i(lVar, 1) ? lVar : null;
        if (lVar2 != null) {
            return (g) lVar2.invoke(t);
        }
        return null;
    }
}
