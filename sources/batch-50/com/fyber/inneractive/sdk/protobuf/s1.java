package com.fyber.inneractive.sdk.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s1 extends AbstractList implements r0, RandomAccess {
    public final r0 a;

    @Override // com.fyber.inneractive.sdk.protobuf.r0
    public final r0 a() {
        return this;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.r0
    public final Object a(int i) {
        return this.a.a(i);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.r0
    public final void a(s sVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.r0
    public final List b() {
        return this.a.b();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new r1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new q1(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    public s1(r0 r0Var) {
        this.a = r0Var;
    }
}
