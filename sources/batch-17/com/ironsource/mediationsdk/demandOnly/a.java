package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.l5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh.b0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface a {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.a$a, reason: collision with other inner class name */
    public static final class C0003a implements a {
        private final List<l5> a;

        public C0003a() {
            this(null, 1, null);
        }

        public C0003a(List<l5> list) {
            wh.p.g(list, "waterfall");
            this.a = list;
        }

        public /* synthetic */ C0003a(List list, int i, wh.i iVar) {
            this((i & 1) != 0 ? new ArrayList() : list);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public l5 a(String str) {
            Object next;
            wh.p.g(str, "instanceName");
            Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (wh.p.b(((l5) next).c(), str)) {
                    return (l5) next;
                }
            }
            next = null;
            return (l5) next;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public List<l5> a() {
            return this.a;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public String b() {
            if (this.a.isEmpty()) {
                return "";
            }
            return '1' + ((l5) b0.W(this.a)).c();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public l5 get(int i) {
            if (i < 0 || i >= this.a.size()) {
                return null;
            }
            return this.a.get(i);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public boolean isEmpty() {
            return this.a.isEmpty();
        }
    }

    l5 a(String str);

    List<l5> a();

    String b();

    l5 get(int i);

    boolean isEmpty();
}
