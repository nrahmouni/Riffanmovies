package com.safedk.android.utils;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class LinkedHashSetWithItemLimit<T> extends LinkedHashSet<T> {
    private static final String a = "LinkedHashSetWithItemLimit";
    private long b;

    public LinkedHashSetWithItemLimit(long maxSize) {
        this.b = maxSize;
        Logger.d(a, "LinkedHashSetWithItemLimit created. maxSize = " + maxSize);
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T item) {
        Logger.d(a, "LinkedHashSetWithItemLimit add started. item = " + item);
        if (size() >= this.b) {
            a();
        }
        return super.add(item);
    }

    private void a() {
        if (size() > 0) {
            Object next = iterator().next();
            remove(next);
            Logger.d(a, "LinkedHashSetWithItemLimit removeFirst . item = " + next);
        }
    }
}
