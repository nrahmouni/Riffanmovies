package nk;

/* JADX INFO: compiled from: Authentication.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface d {
    public static final d a8 = new a();
    public static final d b8 = new b();
    public static final d c8 = new c();
    public static final d d8 = new C0005d();
    public static final d e8 = new e();

    /* JADX INFO: compiled from: Authentication.java */
    public static class a implements d {
        public String toString() {
            return "UNAUTHENTICATED";
        }
    }

    /* JADX INFO: compiled from: Authentication.java */
    public static class b implements d {
        public String toString() {
            return "NOT CHECKED";
        }
    }

    /* JADX INFO: compiled from: Authentication.java */
    public static class c implements g {
        public String toString() {
            return "CHALLENGE";
        }
    }

    /* JADX INFO: renamed from: nk.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Authentication.java */
    public static class C0005d implements g {
        public String toString() {
            return "FAILURE";
        }
    }

    /* JADX INFO: compiled from: Authentication.java */
    public static class e implements g {
        public String toString() {
            return "SEND_SUCCESS";
        }
    }

    /* JADX INFO: compiled from: Authentication.java */
    public interface f extends d {
        d j(gh.p pVar);
    }

    /* JADX INFO: compiled from: Authentication.java */
    public interface g extends d {
    }

    /* JADX INFO: compiled from: Authentication.java */
    public interface h extends d {
        String getAuthMethod();

        v getUserIdentity();
    }

    /* JADX INFO: compiled from: Authentication.java */
    public interface i extends d {
        hh.a b();

        hh.c k();
    }
}
