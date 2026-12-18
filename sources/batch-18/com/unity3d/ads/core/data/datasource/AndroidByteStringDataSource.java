package com.unity3d.ads.core.data.datasource;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.datastore.ByteStringStoreKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import ih.s;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import nh.a;
import oh.d;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: AndroidByteStringDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AndroidByteStringDataSource implements ByteStringDataSource {
    private final DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidByteStringDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$get$2", f = "AndroidByteStringDataSource.kt", l = {18}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements q<c<? super ByteStringStoreOuterClass.ByteStringStore>, Throwable, mh.c<? super s>, Object> {
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public AnonymousClass2(mh.c<? super AnonymousClass2> cVar) {
            super(3, cVar);
        }

        public final Object invoke(c<? super ByteStringStoreOuterClass.ByteStringStore> cVar, Throwable th, mh.c<? super s> cVar2) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar2);
            anonymousClass2.L$0 = cVar;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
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
                c cVar = (c) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (th instanceof CorruptionException) {
                    ByteStringStoreKt.Dsl.Companion companion = ByteStringStoreKt.Dsl.Companion;
                    ByteStringStoreOuterClass.ByteStringStore.Builder builderNewBuilder = ByteStringStoreOuterClass.ByteStringStore.newBuilder();
                    p.f(builderNewBuilder, "newBuilder()");
                    ByteStringStoreKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    ByteString byteString = ByteString.EMPTY;
                    p.f(byteString, "EMPTY");
                    dsl_create.setData(byteString);
                    ByteStringStoreOuterClass.ByteStringStore byteStringStore_build = dsl_create._build();
                    this.L$0 = null;
                    this.label = 1;
                    if (cVar.emit(byteStringStore_build, this) == objF) {
                        return objF;
                    }
                } else {
                    throw th;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidByteStringDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource$set$2", f = "AndroidByteStringDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00182 extends SuspendLambda implements vh.p<ByteStringStoreOuterClass.ByteStringStore, mh.c<? super ByteStringStoreOuterClass.ByteStringStore>, Object> {
        public final /* synthetic */ ByteString $data;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00182(ByteString byteString, mh.c<? super C00182> cVar) {
            super(2, cVar);
            this.$data = byteString;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            C00182 c00182 = new C00182(this.$data, cVar);
            c00182.L$0 = obj;
            return c00182;
        }

        public final Object invoke(ByteStringStoreOuterClass.ByteStringStore byteStringStore, mh.c<? super ByteStringStoreOuterClass.ByteStringStore> cVar) {
            return ((C00182) create(byteStringStore, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                GeneratedMessageLite generatedMessageLiteBuild = ((ByteStringStoreOuterClass.ByteStringStore.Builder) ((ByteStringStoreOuterClass.ByteStringStore) this.L$0).toBuilder()).setData(this.$data).build();
                p.f(generatedMessageLiteBuild, "currentData.toBuilder()\n…\n                .build()");
                return generatedMessageLiteBuild;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AndroidByteStringDataSource(DataStore<ByteStringStoreOuterClass.ByteStringStore> dataStore) {
        p.g(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    public Object get(mh.c<? super ByteStringStoreOuterClass.ByteStringStore> cVar) {
        return ki.d.r(ki.d.f(this.dataStore.getData(), new AnonymousClass2(null)), cVar);
    }

    public Object set(ByteString byteString, mh.c<? super s> cVar) {
        Object objUpdateData = this.dataStore.updateData(new C00182(byteString, null), cVar);
        return objUpdateData == a.f() ? objUpdateData : s.a;
    }
}
