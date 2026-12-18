package com.bytedance.adsdk.MY;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class bWL<K, V> {
    private int Bc;
    private int Cc;
    private int EO;
    private final LinkedHashMap<K, V> IlO;
    private int MY;
    private int lEW;
    private int tV;
    private int vCE;

    public final V IlO(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.IlO.get(k);
            if (v != null) {
                this.Bc++;
                return v;
            }
            this.lEW++;
            V vMY = MY(k);
            if (vMY == null) {
                return null;
            }
            synchronized (this) {
                this.Cc++;
                vPut = this.IlO.put(k, vMY);
                if (vPut != null) {
                    this.IlO.put(k, vPut);
                } else {
                    this.MY += EO(k, vMY);
                }
            }
            if (vPut != null) {
                return vPut;
            }
            IlO(this.EO);
            return vMY;
        }
    }

    public int MY(K k, V v) {
        return 1;
    }

    public V MY(K k) {
        return null;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.Bc;
        i2 = this.lEW + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.EO), Integer.valueOf(this.Bc), Integer.valueOf(this.lEW), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public bWL(int i) {
        if (i > 0) {
            this.EO = i;
            this.IlO = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int EO(K k, V v) {
        int iMY = MY(k, v);
        if (iMY >= 0) {
            return iMY;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    public final V IlO(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            synchronized (this) {
                this.tV++;
                this.MY += EO(k, v);
                vPut = this.IlO.put(k, v);
                if (vPut != null) {
                    this.MY -= EO(k, vPut);
                }
            }
            IlO(this.EO);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public void IlO(int i) {
        while (true) {
            synchronized (this) {
                if (this.MY < 0 || (this.IlO.isEmpty() && this.MY != 0)) {
                    break;
                }
                if (this.MY > i && !this.IlO.isEmpty()) {
                    Map.Entry<K, V> next = this.IlO.entrySet().iterator().next();
                    K key = next.getKey();
                    V value = next.getValue();
                    this.IlO.remove(key);
                    this.MY -= EO(key, value);
                    this.vCE++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }
}
