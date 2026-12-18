package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.my;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9L, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9L extends my {
    public static final int A00 = Float.floatToIntBits(Float.NaN);

    public static void A00(int i, ByteBuffer byteBuffer) {
        float pcm32BitFloat = (float) (((double) i) * 4.656612875245797E-10d);
        int floatBits = Float.floatToIntBits(pcm32BitFloat);
        if (floatBits == A00) {
            floatBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatBits);
    }

    public final AnonymousClass36 A09(AnonymousClass36 anonymousClass36) throws AnonymousClass37 {
        int i = anonymousClass36.A02;
        if (AbstractC01014a.A14(i)) {
            if (i != 4) {
                return new AnonymousClass36(anonymousClass36.A03, anonymousClass36.A01, 4);
            }
            return AnonymousClass36.A05;
        }
        throw new AnonymousClass37(anonymousClass36);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass38
    public final void AGX(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferA00;
        int i = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int limit = iLimit - i;
        int position = ((my) this).A05.A02;
        switch (position) {
            case 536870912:
                int position2 = limit / 3;
                byteBufferA00 = A00(position2 * 4);
                while (i < iLimit) {
                    int position3 = byteBuffer.get(i);
                    int limit2 = (position3 & 255) << 8;
                    int position4 = i + 1;
                    int limit3 = limit2 | ((byteBuffer.get(position4) & 255) << 16);
                    int position5 = i + 2;
                    A00(limit3 | ((byteBuffer.get(position5) & 255) << 24), byteBufferA00);
                    i += 3;
                }
                break;
            case 805306368:
                byteBufferA00 = A00(limit);
                while (i < iLimit) {
                    int position6 = byteBuffer.get(i);
                    int limit4 = position6 & 255;
                    int position7 = i + 1;
                    int limit5 = limit4 | ((byteBuffer.get(position7) & 255) << 8);
                    int position8 = i + 2;
                    int limit6 = limit5 | ((byteBuffer.get(position8) & 255) << 16);
                    int position9 = i + 3;
                    A00(limit6 | ((byteBuffer.get(position9) & 255) << 24), byteBufferA00);
                    i += 4;
                }
                break;
            default:
                throw new IllegalStateException();
        }
        int position10 = byteBuffer.limit();
        byteBuffer.position(position10);
        byteBufferA00.flip();
    }
}
