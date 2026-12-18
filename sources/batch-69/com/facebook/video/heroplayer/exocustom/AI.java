package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.os;
import com.facebook.ads.redexgen.X.pg;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AI<E> extends os<E> {
    public final /* synthetic */ Set A00;
    public final /* synthetic */ Set A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AI(final Set val$set1, final Set val$set2) {
        super(null);
        this.A00 = val$set1;
        this.A01 = val$set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final pg<E> iterator() {
        return new BI<E>() { // from class: com.facebook.ads.redexgen.X.1V
            public final Iterator<? extends E> A00;
            public final Iterator<? extends E> A01;

            {
                this.A00 = this.A02.A00.iterator();
                this.A01 = this.A02.A01.iterator();
            }

            @Override // com.facebook.video.heroplayer.exocustom.BI
            @CheckForNull
            public final E A02() {
                if (this.A00.hasNext()) {
                    return this.A00.next();
                }
                while (this.A01.hasNext()) {
                    E next = this.A01.next();
                    if (!this.A02.A00.contains(next)) {
                        return next;
                    }
                }
                E e = A01();
                return e;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object object) {
        return this.A00.contains(object) || this.A01.contains(object);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.A00.isEmpty() && this.A01.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int size = this.A00.size();
        Iterator<E> it = this.A01.iterator();
        while (it.hasNext()) {
            if (!this.A00.contains(it.next())) {
                size++;
            }
        }
        return size;
    }
}
