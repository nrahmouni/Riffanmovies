package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;

/* JADX INFO: compiled from: ConfigPropGetter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e {
    private static final e b = new e() { // from class: com.apm.insight.runtime.e.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Header f127a = null;

        @Override // com.apm.insight.runtime.e
        @Nullable
        public final Object b(String str) {
            if (this.f127a == null) {
                this.f127a = Header.b(com.apm.insight.e.g());
            }
            return this.f127a.f().opt(str);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f126a;

    public e() {
        this(b);
    }

    private e(e eVar) {
        this.f126a = eVar;
    }

    @Nullable
    public Object a(String str) {
        e eVar = this.f126a;
        if (eVar != null) {
            return eVar.a(str);
        }
        return null;
    }

    @Nullable
    public Object b(String str) {
        e eVar = this.f126a;
        if (eVar != null) {
            return eVar.b(str);
        }
        return null;
    }
}
