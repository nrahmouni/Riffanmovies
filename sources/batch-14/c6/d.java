package c6;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d {
    public final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f35b;

    public final b a(int i) {
        if (i >= this.f35b.size()) {
            List<b> list = this.f35b;
            b bVarI = list.get(list.size() - 1);
            for (int size = this.f35b.size(); size <= i; size++) {
                a aVar = this.a;
                bVarI = bVarI.i(new b(aVar, new int[]{1, aVar.c((size - 1) + aVar.d())}));
                this.f35b.add(bVarI);
            }
        }
        return this.f35b.get(i);
    }

    public void b(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new b(this.a, iArr2).j(i, 1).b(bVarA)[1].e();
        int length2 = i - iArrE.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }

    public d(a aVar) {
        this.a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f35b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }
}
