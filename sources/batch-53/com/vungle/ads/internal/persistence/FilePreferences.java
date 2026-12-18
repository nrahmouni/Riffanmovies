package com.vungle.ads.internal.persistence;

import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.util.CollectionsConcurrencyUtil;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kc.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FilePreferences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FilePreferences {
    public static final String FILENAME = "settings_vungle";
    public static final String TPAT_FAILED_FILENAME = "vngFailedTpats";
    private final File file;
    private final Executor ioExecutor;
    private final ConcurrentHashMap<String, Object> values;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<String, FilePreferences> filePreferenceMap = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: FilePreferences.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getFILENAME$annotations() {
        }

        public final synchronized FilePreferences get(Executor executor, PathProvider pathProvider, String str) {
            Object filePreferences;
            Object objPutIfAbsent;
            p.g(executor, "ioExecutor");
            p.g(pathProvider, "pathProvider");
            p.g(str, "filename");
            ConcurrentHashMap concurrentHashMap = FilePreferences.filePreferenceMap;
            filePreferences = concurrentHashMap.get(str);
            if (filePreferences == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (filePreferences = new FilePreferences(executor, pathProvider, str, null)))) != null) {
                filePreferences = objPutIfAbsent;
            }
            p.f(filePreferences, "filePreferenceMap.getOrP…, filename)\n            }");
            return (FilePreferences) filePreferences;
        }

        public static /* synthetic */ FilePreferences get$default(Companion companion, Executor executor, PathProvider pathProvider, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = FilePreferences.FILENAME;
            }
            return companion.get(executor, pathProvider, str);
        }
    }

    private FilePreferences(Executor executor, PathProvider pathProvider, String str) {
        this.ioExecutor = executor;
        File file = new File(pathProvider.getSharedPrefsDir(), str);
        this.file = file;
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.values = concurrentHashMap;
        Object serializable = FileUtility.readSerializable(file);
        if (serializable instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) serializable);
        }
    }

    public /* synthetic */ FilePreferences(Executor executor, PathProvider pathProvider, String str, i iVar) {
        this(executor, pathProvider, str);
    }

    public static final synchronized FilePreferences get(Executor executor, PathProvider pathProvider, String str) {
        return Companion.get(executor, pathProvider, str);
    }

    public final boolean getBoolean(String str, boolean z) {
        p.g(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    public final String getString(String str, String str2) {
        p.g(str, "key");
        p.g(str2, "defaultValue");
        Object obj = this.values.get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    public final FilePreferences put(String str, boolean z) {
        p.g(str, "key");
        this.values.put(str, Boolean.valueOf(z));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: apply$lambda-0, reason: not valid java name */
    public static final void m13apply$lambda0(FilePreferences filePreferences, Serializable serializable) {
        p.g(filePreferences, "this$0");
        p.g(serializable, "$serializable");
        FileUtility.writeSerializable(filePreferences.file, serializable);
    }

    public final void apply() {
        this.ioExecutor.execute(new a(this, new HashMap(this.values)));
    }

    public final int getInt(String str, int i) {
        p.g(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i;
    }

    public final long getLong(String str, long j) {
        p.g(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }

    public final HashSet<String> getStringSet(String str, HashSet<String> hashSet) {
        p.g(str, "key");
        p.g(hashSet, "defaultValue");
        Object obj = this.values.get(str);
        return obj instanceof HashSet ? CollectionsConcurrencyUtil.getNewHashSet((HashSet) obj) : hashSet;
    }

    public final FilePreferences put(String str, String str2) {
        p.g(str, "key");
        p.g(str2, "value");
        this.values.put(str, str2);
        return this;
    }

    public final FilePreferences remove(String str) {
        p.g(str, "key");
        if (this.values.containsKey(str)) {
            this.values.remove(str);
        }
        return this;
    }

    public final Boolean getBoolean(String str) {
        p.g(str, "key");
        Object obj = this.values.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final String getString(String str) {
        p.g(str, "key");
        Object obj = this.values.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final FilePreferences put(String str, int i) {
        p.g(str, "key");
        this.values.put(str, Integer.valueOf(i));
        return this;
    }

    public final FilePreferences put(String str, HashSet<String> hashSet) {
        p.g(str, "key");
        this.values.put(str, CollectionsConcurrencyUtil.getNewHashSet(hashSet));
        return this;
    }

    public final FilePreferences put(String str, long j) {
        p.g(str, "key");
        this.values.put(str, Long.valueOf(j));
        return this;
    }

    public /* synthetic */ FilePreferences(Executor executor, PathProvider pathProvider, String str, int i, i iVar) {
        this(executor, pathProvider, (i & 4) != 0 ? FILENAME : str);
    }
}
