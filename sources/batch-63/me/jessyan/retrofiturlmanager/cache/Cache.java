package me.jessyan.retrofiturlmanager.cache;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface Cache<K, V> {
    void clear();

    boolean containsKey(K k2);

    V get(K k2);

    int getMaxSize();

    Set<K> keySet();

    V put(K k2, V v2);

    V remove(K k2);

    int size();
}
