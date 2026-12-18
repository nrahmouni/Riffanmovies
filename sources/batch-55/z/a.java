package z;

import android.content.Context;
import em.g;
import org.fourthline.cling.support.model.StorageMedium;
import org.fourthline.cling.support.model.TransportAction;
import org.fourthline.cling.support.model.TransportState;
import org.fourthline.cling.support.model.TransportStatus;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AVTransportController.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a implements f {
    public static final C0002a j = new C0002a(null);
    public static final TransportAction[] k;
    public static final TransportAction[] l;
    public static final TransportAction[] m;
    public final Context a;
    public y.a b;
    public em.d c;
    public em.c d;
    public final v.b e;
    public final g f;
    public final em.b g;
    public String h;
    public String i;

    /* JADX INFO: renamed from: z.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AVTransportController.kt */
    public static final class C0002a {
        public C0002a() {
        }

        public /* synthetic */ C0002a(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: AVTransportController.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransportState.values().length];
            try {
                iArr[TransportState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransportState.PAUSED_PLAYBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        TransportAction transportAction = TransportAction.Play;
        k = new TransportAction[]{transportAction};
        TransportAction transportAction2 = TransportAction.Stop;
        TransportAction transportAction3 = TransportAction.Seek;
        l = new TransportAction[]{transportAction2, TransportAction.Pause, transportAction3};
        m = new TransportAction[]{transportAction, transportAction3, transportAction2};
    }

    public a(Context context) {
        p.g(context, "applicationContext");
        this.a = context;
        this.c = new em.d();
        this.d = new em.c();
        this.e = v.b.b.a("AVTransportController");
        this.f = new g();
        this.g = new em.b(new StorageMedium[]{StorageMedium.UNKNOWN});
    }

    @Override // z.f
    public em.c a() {
        return this.d;
    }

    @Override // z.f
    public em.f b() {
        y.a aVar = this.b;
        return aVar != null ? new em.f(aVar.getState().toTransportState(), TransportStatus.OK, "1") : new em.f();
    }

    @Override // z.f
    public g c() {
        return this.f;
    }

    @Override // z.f
    public em.d e() {
        y.a aVar = this.b;
        if (aVar == null) {
            return new em.d();
        }
        long j2 = 1000;
        String strI = il.f.i(aVar.getDuration() / j2);
        String strI2 = il.f.i(aVar.getCurrentPosition() / j2);
        return new em.d(0L, strI, this.h, strI2, strI2);
    }

    @Override // z.f
    public em.b f() {
        return this.g;
    }

    public final void g(y.a aVar) {
        if (aVar != null) {
            this.d = new em.c(this.h, this.i);
            this.c = new em.d(0L, this.i, this.h);
        } else {
            y.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.stop();
            }
            this.d = new em.c();
            this.c = new em.d();
        }
        this.b = aVar;
    }

    @Override // z.f
    public TransportAction[] d() {
        int i;
        TransportState transportStateB = b().b();
        if (transportStateB == null) {
            i = -1;
        } else {
            i = b.$EnumSwitchMapping$0[transportStateB.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                return k;
            }
            return m;
        }
        return l;
    }
}
