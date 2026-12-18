package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jA;
import com.facebook.ads.redexgen.X.jM;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0H, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0H<K, V> extends C0Z<K, V> {
    public static final long serialVersionUID = 0;
    public transient jM<? extends List<V>> A00;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jM != com.google.common.base.Supplier<? extends java.util.List<V>> */
    public C0H(Map<K, Collection<V>> map, jM<? extends List<V>> factory) {
        super(map);
        this.A00 = (jM) jA.A04(factory);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.BD
    public final Map<K, Collection<V>> A00() {
        return A0J();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.BD
    public final Set<K> A02() {
        return A0K();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC00331i
    /* JADX INFO: renamed from: A0M, reason: from bridge method before code generation */
    public final List<V> A0D() {
        return (List) this.A00.get();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.A00 = (jM) Objects.requireNonNull(stream.readObject());
        Map<K, Collection<V>> map = (Map) Objects.requireNonNull(stream.readObject());
        A0L(map);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.0H != com.google.common.collect.Multimaps$CustomListMultimap<K, V> */
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.A00);
        stream.writeObject(A0I());
    }
}
