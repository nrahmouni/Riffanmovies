package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: compiled from: CacheConfig.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public final int a;
    public final c b;
    private final b c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheConfig.java */
    public static final class C0001a {
        private int a;
        private b b = b.a;
        private c c;

        public final C0001a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0001a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0001a c0001a, byte b) {
        this(c0001a);
    }

    private a(C0001a c0001a) {
        this.a = c0001a.a;
        this.c = c0001a.b;
        this.b = c0001a.c;
    }

    public final b a() {
        return this.c;
    }
}
