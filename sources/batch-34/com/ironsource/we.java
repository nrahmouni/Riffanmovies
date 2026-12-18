package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public enum we {
    SendEvent(0),
    NativeController(1);

    public static final a b = new a(null);
    private final int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001d */
        /* JADX WARN: Code duplicated, block: B:17:? */
        public final we a(int i) {
            for (we weVar : we.values()) {
                if (weVar.b() == i) {
                    if (weVar == null) {
                        return we.SendEvent;
                    }
                    return weVar;
                }
            }
            weVar = null;
            if (weVar == null) {
                return we.SendEvent;
            }
            return weVar;
        }
    }

    we(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
