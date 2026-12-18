package org.fourthline.cling.support.shared;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class AbstractMap$SimpleEntry<K, V> implements Map.Entry<K, V>, Serializable {
    private static final long serialVersionUID = -8499721149061103585L;
    private final K key;
    private V value;

    public AbstractMap$SimpleEntry(K k2, V v2) {
        this.key = k2;
        this.value = v2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        K k2 = this.key;
        if (k2 != null ? k2.equals(entry.getKey()) : entry.getKey() == null) {
            V v2 = this.value;
            if (v2 == null) {
                if (entry.getValue() == null) {
                    return true;
                }
            } else if (v2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.key;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        K k2 = this.key;
        int iHashCode = k2 == null ? 0 : k2.hashCode();
        V v2 = this.value;
        return iHashCode ^ (v2 != null ? v2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public V setValue(V v2) {
        V v3 = this.value;
        this.value = v2;
        return v3;
    }

    public String toString() {
        return this.key + "=" + this.value;
    }

    public AbstractMap$SimpleEntry(Map.Entry<? extends K, ? extends V> entry) {
        this.key = entry.getKey();
        this.value = entry.getValue();
    }
}
