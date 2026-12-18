package kotlinx.serialization.internal;

import jh.b0;
import kotlin.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import ti.f;
import ti.g;
import ti.h;
import ti.i;
import vh.a;
import vi.j1;
import wh.p;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {
    public final h m;
    public final ih.h n;

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.getKind() == h.b.a && p.b(h(), fVar.h()) && p.b(j1.a(this), j1.a(fVar));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumDescriptor(final String str, final int i) {
        super(str, null, i, 2, null);
        p.g(str, "name");
        this.m = h.b.a;
        this.n = b.b(new a<f[]>() { // from class: kotlinx.serialization.internal.EnumDescriptor$elementDescriptors$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final f[] invoke() {
                int i2 = i;
                f[] fVarArr = new f[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    fVarArr[i3] = SerialDescriptorsKt.d(str + '.' + this.f(i3), i.d.a, new f[0], null, 8, null);
                }
                return fVarArr;
            }
        });
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public h getKind() {
        return this.m;
    }

    public final f[] q() {
        return (f[]) this.n.getValue();
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public f d(int i) {
        return q()[i];
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public int hashCode() {
        int iHashCode;
        int iHashCode2 = h().hashCode();
        int i = 1;
        for (String str : g.b(this)) {
            int i2 = i * 31;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            i = i2 + iHashCode;
        }
        return (iHashCode2 * 31) + i;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public String toString() {
        return b0.f0(g.b(this), ", ", h() + '(', ")", 0, null, null, 56, null);
    }
}
