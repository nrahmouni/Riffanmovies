package o3;

import java.lang.reflect.Constructor;
import x3.g0;
import x3.y;

/* JADX INFO: compiled from: DefaultExtractorsFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e implements k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Constructor<? extends g> f32j;
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h = 1;
    public int i;

    static {
        Constructor<? extends g> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(g.class).getConstructor(new Class[0]);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f32j = constructor;
    }

    public synchronized e a(int i) {
        this.e = i;
        return this;
    }

    @Override // o3.k
    public synchronized g[] createExtractors() {
        g[] gVarArr;
        gVarArr = new g[14];
        gVarArr[0] = new s3.e(this.d);
        int i = 1;
        gVarArr[1] = new u3.f(this.f);
        gVarArr[2] = new u3.i(this.e);
        gVarArr[3] = new t3.e(this.g | (this.a ? 1 : 0));
        gVarArr[4] = new x3.h(this.b | (this.a ? 1 : 0));
        gVarArr[5] = new x3.b();
        gVarArr[6] = new g0(this.h, this.i);
        gVarArr[7] = new r3.b();
        gVarArr[8] = new v3.d();
        gVarArr[9] = new y();
        gVarArr[10] = new y3.b();
        int i2 = this.c;
        if (!this.a) {
            i = 0;
        }
        gVarArr[11] = new p3.b(i | i2);
        gVarArr[12] = new x3.e();
        Constructor<? extends g> constructor = f32j;
        if (constructor != null) {
            try {
                gVarArr[13] = constructor.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        } else {
            gVarArr[13] = new q3.d();
        }
        return gVarArr;
    }
}
