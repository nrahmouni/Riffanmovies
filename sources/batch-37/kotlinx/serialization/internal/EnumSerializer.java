package kotlinx.serialization.internal;

import ih.h;
import java.lang.Enum;
import java.util.Arrays;
import jh.n;
import kotlinx.serialization.SerializationException;
import ri.b;
import ti.f;
import ui.e;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class EnumSerializer<T extends Enum<T>> implements b<T> {
    public final T[] a;
    public f b;
    public final h c;

    public EnumSerializer(final String str, T[] tArr) {
        p.g(str, "serialName");
        p.g(tArr, "values");
        this.a = tArr;
        this.c = kotlin.b.b(new a<f>(this) { // from class: kotlinx.serialization.internal.EnumSerializer$descriptor$2
            public final /* synthetic */ EnumSerializer<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            public final f invoke() {
                f fVar = this.this$0.b;
                return fVar == null ? this.this$0.c(str) : fVar;
            }
        });
    }

    public final f c(String str) {
        EnumDescriptor enumDescriptor = new EnumDescriptor(str, this.a.length);
        for (T t3 : this.a) {
            PluginGeneratedSerialDescriptor.l(enumDescriptor, t3.name(), false, 2, null);
        }
        return enumDescriptor;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public T deserialize(e eVar) {
        p.g(eVar, "decoder");
        int iE = eVar.E(getDescriptor());
        boolean z = false;
        if (iE >= 0 && iE < this.a.length) {
            z = true;
        }
        if (z) {
            return this.a[iE];
        }
        throw new SerializationException(iE + " is not among valid " + getDescriptor().h() + " enum values, values size is " + this.a.length);
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public void serialize(ui.f fVar, T t3) {
        p.g(fVar, "encoder");
        p.g(t3, "value");
        int iK = n.K(this.a, t3);
        if (iK != -1) {
            fVar.t(getDescriptor(), iK);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t3);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().h());
        sb.append(", must be one of ");
        String string = Arrays.toString(this.a);
        p.f(string, "toString(this)");
        sb.append(string);
        throw new SerializationException(sb.toString());
    }

    public f getDescriptor() {
        return (f) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
    }
}
