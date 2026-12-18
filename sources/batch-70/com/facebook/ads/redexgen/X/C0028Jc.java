package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0028Jc extends AbstractRunnableC0351Vt {
    public static String[] A02 = {"LRx", "usnMdIZ0FvkqiUZevNTWLktoEg5pLAC7", "DXfpDntuFVUaB3iAC9xpEYaXMcysh68b", "KPagnGwIHNxRQqHn90bhIF", "OiThbZ96vqk0YqBrWrlbCPGqj", "zO4ylzajSSdkzzLOGvXbKRrkPLlgkkF6", "2QDKj7W9IPpyibsxcOZVzQQBEZY6mcrJ", "j8cJ2BFMipeHC45SmF0VkU4zcd"};
    public final /* synthetic */ JU A00;
    public final /* synthetic */ boolean A01;

    public C0028Jc(JU ju, boolean z) {
        this.A00 = ju;
        this.A01 = z;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e */
    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        boolean z;
        Xm xmA0C = this.A00.A0N.A0C();
        if (xmA0C != null) {
            if (this.A01) {
                z = false;
            } else {
                boolean zA0B = xmA0C.A0B();
                if (A02[4].length() != 25) {
                    throw new RuntimeException();
                }
                A02[4] = "GjOMFYo3T7nhomgErVvGRCVPy";
                if (zA0B) {
                    z = false;
                } else {
                    z = true;
                }
            }
            xmA0C.setPageDetailsVisible(z);
            xmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }
}
