package vi;

import java.util.Arrays;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l0 extends PluginGeneratedSerialDescriptor {
    public final boolean m;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0) {
            ti.f fVar = (ti.f) obj;
            if (wh.p.b(h(), fVar.h())) {
                l0 l0Var = (l0) obj;
                if ((l0Var.isInline() && Arrays.equals(o(), l0Var.o())) && e() == fVar.e()) {
                    int iE = e();
                    int i = 0;
                    while (true) {
                        if (i >= iE) {
                            return true;
                        }
                        if (!wh.p.b(d(i).h(), fVar.d(i).h()) || !wh.p.b(d(i).getKind(), fVar.d(i).getKind())) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(String str, g0<?> g0Var) {
        super(str, g0Var, 1);
        wh.p.g(str, "name");
        wh.p.g(g0Var, "generatedSerializer");
        this.m = true;
    }

    public boolean isInline() {
        return this.m;
    }

    public int hashCode() {
        return super.hashCode() * 31;
    }
}
