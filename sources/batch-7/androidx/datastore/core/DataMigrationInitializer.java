package androidx.datastore.core;

import ih.d;
import ih.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref;
import mh.c;
import nh.a;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DataMigrationInitializer<T> {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x006f */
        /* JADX WARN: Code duplicated, block: B:37:0x009a */
        /* JADX WARN: Code duplicated, block: B:39:0x009d */
        /* JADX WARN: Code duplicated, block: B:43:0x0081 */
        /* JADX WARN: Code duplicated, block: B:45:? */
        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v13 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        public final <T> Object runMigrations(List<? extends DataMigration<T>> list, InitializerApi<T> initializerApi, c<? super s> cVar) throws Throwable {
            DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
            Throwable th;
            l lVar;
            List list2;
            if (cVar instanceof DataMigrationInitializer$Companion$runMigrations$1) {
                dataMigrationInitializer$Companion$runMigrations$1 = (DataMigrationInitializer$Companion$runMigrations$1) cVar;
                int i = dataMigrationInitializer$Companion$runMigrations$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dataMigrationInitializer$Companion$runMigrations$1.label = i - Integer.MIN_VALUE;
                } else {
                    dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(this, cVar);
                }
            } else {
                dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(this, cVar);
            }
            Object obj = dataMigrationInitializer$Companion$runMigrations$1.result;
            Object objF = a.f();
            int i2 = dataMigrationInitializer$Companion$runMigrations$1.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.L$0;
                        kotlin.c.b(obj);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List<? extends DataMigration<T>>) ((Iterator) dataMigrationInitializer$Companion$runMigrations$1.L$1);
                        boolean z = (InitializerApi<T>) ((Ref.ObjectRef) dataMigrationInitializer$Companion$runMigrations$1.L$0);
                        kotlin.c.b(obj);
                        initializerApi = z;
                    }
                    while (((Iterator) list).hasNext()) {
                        lVar = (l) ((Iterator) list).next();
                        dataMigrationInitializer$Companion$runMigrations$1.L$0 = (Object) initializerApi;
                        dataMigrationInitializer$Companion$runMigrations$1.L$1 = list;
                        dataMigrationInitializer$Companion$runMigrations$1.label = 2;
                        if (lVar.invoke(dataMigrationInitializer$Companion$runMigrations$1) == objF) {
                            return objF;
                        }
                    }
                    th = (Throwable) ((Ref.ObjectRef) initializerApi).element;
                    if (th == null) {
                        return s.a;
                    }
                    throw th;
                }
                kotlin.c.b(obj);
                ArrayList arrayList = new ArrayList();
                DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(list, arrayList, null);
                dataMigrationInitializer$Companion$runMigrations$1.L$0 = arrayList;
                dataMigrationInitializer$Companion$runMigrations$1.label = 1;
                if (initializerApi.updateData(dataMigrationInitializer$Companion$runMigrations$2, dataMigrationInitializer$Companion$runMigrations$1) == objF) {
                    return objF;
                }
                list2 = arrayList;
                boolean z2 = (InitializerApi<T>) new Ref.ObjectRef();
                list = (List<? extends DataMigration<T>>) list2.iterator();
                initializerApi = z2;
            } catch (Throwable th2) {
                Object obj2 = initializerApi.element;
                if (obj2 == null) {
                    initializerApi.element = th2;
                    initializerApi = initializerApi;
                } else {
                    p.d(obj2);
                    d.a((Throwable) initializerApi.element, th2);
                    initializerApi = initializerApi;
                }
            }
            while (((Iterator) list).hasNext()) {
                lVar = (l) ((Iterator) list).next();
                dataMigrationInitializer$Companion$runMigrations$1.L$0 = (Object) initializerApi;
                dataMigrationInitializer$Companion$runMigrations$1.L$1 = list;
                dataMigrationInitializer$Companion$runMigrations$1.label = 2;
                if (lVar.invoke(dataMigrationInitializer$Companion$runMigrations$1) == objF) {
                    return objF;
                }
            }
            th = (Throwable) ((Ref.ObjectRef) initializerApi).element;
            if (th == null) {
                return s.a;
            }
            throw th;
        }

        public final <T> vh.p<InitializerApi<T>, c<? super s>, Object> getInitializer(List<? extends DataMigration<T>> list) {
            p.g(list, "migrations");
            return new DataMigrationInitializer$Companion$getInitializer$1(list, null);
        }
    }
}
