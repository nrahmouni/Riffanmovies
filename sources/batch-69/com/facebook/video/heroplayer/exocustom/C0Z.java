package com.facebook.video.heroplayer.exocustom;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0Z, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@ElementTypesAreNonnullByDefault
public abstract class C0Z<K, V> extends AbstractC00331i<K, V> implements InterfaceC0251Ah<K, V> {
    public static final long serialVersionUID = 6588350623831699109L;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=4; index=4
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC00331i
    public final Collection<V> A0F(@ParametricNullness K key, Collection<V> collection) {
        return A0H(key, (List) collection, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0Z != com.google.common.collect.AbstractListMultimap<K, V> */
    public C0Z(Map<K, Collection<V>> map) {
        super(map);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0Z != com.google.common.collect.AbstractListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC00331i
    public final <E> Collection<E> A0G(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0Z != com.google.common.collect.AbstractListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.BD
    public Map<K, Collection<V>> A49() {
        return super.A49();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0Z != com.google.common.collect.AbstractListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC00331i
    public boolean AGU(@ParametricNullness K key, @ParametricNullness V value) {
        return super.AGU(key, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0Z != com.google.common.collect.AbstractListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.BD
    public boolean equals(@CheckForNull Object object) {
        return super.equals(object);
    }
}
