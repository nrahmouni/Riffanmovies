package com.unity3d.ads.core.data.datasource;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import ih.s;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import nh.a;
import oh.d;
import vh.q;
import wh.p;

/* JADX INFO: compiled from: UniversalRequestDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class UniversalRequestDataSource {
    private final DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> universalRequestStore;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: UniversalRequestDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get$2", f = "UniversalRequestDataSource.kt", l = {16}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements q<c<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Throwable, mh.c<? super s>, Object> {
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        public AnonymousClass2(mh.c<? super AnonymousClass2> cVar) {
            super(3, cVar);
        }

        public final Object invoke(c<? super UniversalRequestStoreOuterClass.UniversalRequestStore> cVar, Throwable th, mh.c<? super s> cVar2) {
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
                    UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
                    p.f(defaultInstance, "getDefaultInstance()");
                    this.L$0 = null;
                    this.label = 1;
                    if (cVar.emit(defaultInstance, this) == objF) {
                        return objF;
                    }
                } else {
                    throw th;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalRequestDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00192 extends SuspendLambda implements vh.p<UniversalRequestStoreOuterClass.UniversalRequestStore, mh.c<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object> {
        public final /* synthetic */ String $key;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00192(String str, mh.c<? super C00192> cVar) {
            super(2, cVar);
            this.$key = str;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            C00192 c00192 = new C00192(this.$key, cVar);
            c00192.L$0 = obj;
            return c00192;
        }

        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, mh.c<? super UniversalRequestStoreOuterClass.UniversalRequestStore> cVar) {
            return ((C00192) create(universalRequestStore, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = (UniversalRequestStoreOuterClass.UniversalRequestStore.Builder) ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
                builder.removeUniversalRequestMap(this.$key);
                GeneratedMessageLite generatedMessageLiteBuild = builder.build();
                p.f(generatedMessageLiteBuild, "dataBuilder.build()");
                return generatedMessageLiteBuild;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UniversalRequestDataSource.kt */
    @d(c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2", f = "UniversalRequestDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00202 extends SuspendLambda implements vh.p<UniversalRequestStoreOuterClass.UniversalRequestStore, mh.c<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object> {
        public final /* synthetic */ ByteString $data;
        public final /* synthetic */ String $key;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00202(String str, ByteString byteString, mh.c<? super C00202> cVar) {
            super(2, cVar);
            this.$key = str;
            this.$data = byteString;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            C00202 c00202 = new C00202(this.$key, this.$data, cVar);
            c00202.L$0 = obj;
            return c00202;
        }

        public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, mh.c<? super UniversalRequestStoreOuterClass.UniversalRequestStore> cVar) {
            return ((C00202) create(universalRequestStore, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = (UniversalRequestStoreOuterClass.UniversalRequestStore.Builder) ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).toBuilder();
                builder.putUniversalRequestMap(this.$key, this.$data);
                GeneratedMessageLite generatedMessageLiteBuild = builder.build();
                p.f(generatedMessageLiteBuild, "dataBuilder.build()");
                return generatedMessageLiteBuild;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public UniversalRequestDataSource(DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> dataStore) {
        p.g(dataStore, "universalRequestStore");
        this.universalRequestStore = dataStore;
    }

    public final Object get(mh.c<? super UniversalRequestStoreOuterClass.UniversalRequestStore> cVar) {
        return ki.d.r(ki.d.f(this.universalRequestStore.getData(), new AnonymousClass2(null)), cVar);
    }

    public final Object remove(String str, mh.c<? super s> cVar) {
        Object objUpdateData = this.universalRequestStore.updateData(new C00192(str, null), cVar);
        return objUpdateData == a.f() ? objUpdateData : s.a;
    }

    public final Object set(String str, ByteString byteString, mh.c<? super s> cVar) {
        Object objUpdateData = this.universalRequestStore.updateData(new C00202(str, byteString, null), cVar);
        return objUpdateData == a.f() ? objUpdateData : s.a;
    }
}
