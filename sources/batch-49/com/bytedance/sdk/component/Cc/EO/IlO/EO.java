package com.bytedance.sdk.component.Cc.EO.IlO;

import android.util.Log;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO<K, V> {
    private int Bc;
    private int Cc;
    private int EO;
    private final LinkedHashMap<K, SoftReference<V>> IlO;
    private int MY;
    private int lEW;
    private int tV;
    private int vCE;

    public final V IlO(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            SoftReference<V> softReference = this.IlO.get(k);
            if (softReference != null) {
                v = softReference.get();
                if (v != null) {
                    this.Bc++;
                    return v;
                }
                this.IlO.remove(k);
            } else {
                v = null;
            }
            this.lEW++;
            V vMY = MY(k);
            if (vMY == null) {
                return null;
            }
            synchronized (this) {
                this.Cc++;
                SoftReference<V> softReferencePut = this.IlO.put(k, new SoftReference<>(vMY));
                if (softReferencePut != null) {
                    v = softReferencePut.get();
                }
                if (v != null) {
                    this.IlO.put(k, softReferencePut);
                } else {
                    this.MY += EO(k, vMY);
                }
            }
            if (v != null) {
                return v;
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
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.EO), Integer.valueOf(this.Bc), Integer.valueOf(this.lEW), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public EO(int i) {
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
        if (k != null && v != null) {
            V v2 = null;
            synchronized (this) {
                this.tV++;
                this.MY += EO(k, v);
                SoftReference<V> softReferencePut = this.IlO.put(k, new SoftReference<>(v));
                if (softReferencePut != null && (v2 = softReferencePut.get()) != null) {
                    this.MY -= EO(k, v2);
                }
            }
            IlO(this.EO);
            return v2;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public void IlO(int i) {
        while (true) {
            synchronized (this) {
                if (this.MY < 0 || (this.IlO.isEmpty() && this.MY != 0)) {
                    break;
                    break;
                }
                if (this.MY <= i) {
                    return;
                }
                Map.Entry<K, SoftReference<V>> next = this.IlO.entrySet().iterator().next();
                if (next == null) {
                    return;
                }
                K key = next.getKey();
                SoftReference<V> value = next.getValue();
                this.IlO.remove(key);
                if (value != null) {
                    this.MY -= EO(key, value.get());
                }
                this.vCE++;
            }
        }
        Log.e("LruCache", "oom maybe occured, clear cache. size= " + this.MY + ", maxSize: " + i);
        this.MY = 0;
        this.IlO.clear();
    }
}
