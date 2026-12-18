package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import androidx.datastore.core.DataMigration;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import ih.s;
import mh.c;
import oh.a;
import wh.p;

/* JADX INFO: compiled from: PreservingByteStringPreferenceMigration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class PreservingByteStringPreferenceMigration implements DataMigration<ByteStringStoreOuterClass.ByteStringStore> {
    private final Context context;
    private final GetByteStringData getByteStringData;
    private final String key;
    private final String name;

    public /* bridge */ /* synthetic */ Object migrate(Object obj, c cVar) {
        return migrate((ByteStringStoreOuterClass.ByteStringStore) obj, (c<? super ByteStringStoreOuterClass.ByteStringStore>) cVar);
    }

    public /* bridge */ /* synthetic */ Object shouldMigrate(Object obj, c cVar) {
        return shouldMigrate((ByteStringStoreOuterClass.ByteStringStore) obj, (c<? super Boolean>) cVar);
    }

    public PreservingByteStringPreferenceMigration(Context context, String str, String str2, GetByteStringData getByteStringData) {
        p.g(context, "context");
        p.g(str, "name");
        p.g(str2, "key");
        p.g(getByteStringData, "getByteStringData");
        this.context = context;
        this.name = str;
        this.key = str2;
        this.getByteStringData = getByteStringData;
    }

    public Object cleanUp(c<? super s> cVar) {
        return s.a;
    }

    public Object migrate(ByteStringStoreOuterClass.ByteStringStore byteStringStore, c<? super ByteStringStoreOuterClass.ByteStringStore> cVar) {
        if (!byteStringStore.getData().isEmpty()) {
            return byteStringStore;
        }
        String string = this.context.getSharedPreferences(this.name, 0).getString(this.key, null);
        if (string == null || string.length() == 0) {
            return byteStringStore;
        }
        GeneratedMessageLite generatedMessageLiteBuild = ByteStringStoreOuterClass.ByteStringStore.newBuilder().setData(this.getByteStringData.invoke(string)).build();
        p.f(generatedMessageLiteBuild, "newBuilder()\n           …                 .build()");
        return generatedMessageLiteBuild;
    }

    public Object shouldMigrate(ByteStringStoreOuterClass.ByteStringStore byteStringStore, c<? super Boolean> cVar) {
        return a.a(byteStringStore.getData().isEmpty());
    }
}
