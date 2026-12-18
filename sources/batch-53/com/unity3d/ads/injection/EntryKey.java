package com.unity3d.ads.injection;

import di.c;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: EntryKey.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class EntryKey {
    private final c<?> instanceClass;
    private final String named;

    public EntryKey(String str, c<?> cVar) {
        p.g(str, "named");
        p.g(cVar, "instanceClass");
        this.named = str;
        this.instanceClass = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntryKey copy$default(EntryKey entryKey, String str, c cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entryKey.named;
        }
        if ((i & 2) != 0) {
            cVar = entryKey.instanceClass;
        }
        return entryKey.copy(str, cVar);
    }

    public final String component1() {
        return this.named;
    }

    public final c<?> component2() {
        return this.instanceClass;
    }

    public final EntryKey copy(String str, c<?> cVar) {
        p.g(str, "named");
        p.g(cVar, "instanceClass");
        return new EntryKey(str, cVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryKey)) {
            return false;
        }
        EntryKey entryKey = (EntryKey) obj;
        return p.b(this.named, entryKey.named) && p.b(this.instanceClass, entryKey.instanceClass);
    }

    public int hashCode() {
        return (this.named.hashCode() * 31) + this.instanceClass.hashCode();
    }

    public String toString() {
        return "EntryKey(named=" + this.named + ", instanceClass=" + this.instanceClass + ')';
    }

    public final c<?> getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public /* synthetic */ EntryKey(String str, c cVar, int i, i iVar) {
        this((i & 1) != 0 ? "" : str, cVar);
    }
}
