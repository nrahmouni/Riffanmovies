package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.mP;
import com.facebook.ads.redexgen.X.nz;
import com.facebook.ads.redexgen.X.ou;
import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC0259Ap<K, V> extends mP implements Map<K, V> {
    /* JADX INFO: renamed from: A05 */
    public abstract Map<K, V> A03();

    public abstract boolean containsValue(@CheckForNull Object value);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public final int A04() {
        return ou.A00(entrySet());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public final boolean A06(@CheckForNull Object value) {
        return nz.A0A(this, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public final boolean A07(@CheckForNull Object object) {
        return nz.A0B(this, object);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public void clear() {
        A03().clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public boolean containsKey(@CheckForNull Object key) {
        return A03().containsKey(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public Set<Map.Entry<K, V>> entrySet() {
        return A03().entrySet();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @CheckForNull
    public V get(@CheckForNull Object key) {
        return A03().get(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public boolean isEmpty() {
        return A03().isEmpty();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public Set<K> keySet() {
        return A03().keySet();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    @CheckForNull
    public V put(@ParametricNullness K key, @ParametricNullness V value) {
        return A03().put(key, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        A03().putAll(map);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    @CheckForNull
    public V remove(@CheckForNull Object key) {
        return A03().remove(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    public int size() {
        return A03().size();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ap != com.google.common.collect.ForwardingMap<K, V> */
    @Override // java.util.Map
    public Collection<V> values() {
        return A03().values();
    }
}
