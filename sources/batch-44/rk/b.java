package rk;

import java.security.SecureRandom;
import java.util.Random;
import nk.s;

/* JADX INFO: compiled from: AbstractSessionIdManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b extends uk.a implements s {
    public static final vk.c n = vk.b.a(b.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Random f29j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f30l;
    public long m = 100000L;

    public String F(hh.a aVar, long j2) {
        synchronized (this) {
            try {
                if (aVar != null) {
                    String strN = aVar.n();
                    if (strN != null) {
                        String strC0 = c0(strN);
                        if (M(strC0)) {
                            return strC0;
                        }
                    }
                    String str = (String) aVar.getAttribute("org.eclipse.jetty.server.newSessionId");
                    if (str != null && M(str)) {
                        return str;
                    }
                }
                String str2 = null;
                while (true) {
                    if (str2 != null && str2.length() != 0 && !M(str2)) {
                        aVar.a("org.eclipse.jetty.server.newSessionId", str2);
                        return str2;
                    }
                    long jHashCode = this.k ? ((((long) hashCode()) ^ Runtime.getRuntime().freeMemory()) ^ ((long) this.f29j.nextInt())) ^ (((long) aVar.hashCode()) << 32) : this.f29j.nextLong();
                    if (jHashCode < 0) {
                        jHashCode = -jHashCode;
                    }
                    long j5 = this.m;
                    if (j5 > 0 && jHashCode % j5 == 1) {
                        n.i("Reseeding {}", new Object[]{this});
                        Random random = this.f29j;
                        if (random instanceof SecureRandom) {
                            SecureRandom secureRandom = (SecureRandom) random;
                            secureRandom.setSeed(secureRandom.generateSeed(8));
                        } else {
                            random.setSeed(((random.nextLong() ^ System.currentTimeMillis()) ^ ((long) aVar.hashCode())) ^ Runtime.getRuntime().freeMemory());
                        }
                    }
                    long jHashCode2 = this.k ? (((long) aVar.hashCode()) << 32) ^ ((((long) hashCode()) ^ Runtime.getRuntime().freeMemory()) ^ ((long) this.f29j.nextInt())) : this.f29j.nextLong();
                    if (jHashCode2 < 0) {
                        jHashCode2 = -jHashCode2;
                    }
                    str2 = Long.toString(jHashCode, 36) + Long.toString(jHashCode2, 36);
                    if (this.f30l != null) {
                        str2 = this.f30l + str2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // uk.a
    public void e0() throws Exception {
    }

    public void m0() {
        Random random = this.f29j;
        if (random != null) {
            random.setSeed(((random.nextLong() ^ System.currentTimeMillis()) ^ ((long) hashCode())) ^ Runtime.getRuntime().freeMemory());
            return;
        }
        try {
            this.f29j = new SecureRandom();
        } catch (Exception e) {
            n.c("Could not generate SecureRandom for session-id randomness", e);
            this.f29j = new Random();
            this.k = true;
        }
    }

    @Override // uk.a
    public void d0() throws Exception {
        m0();
    }
}
