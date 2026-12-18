package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.my;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9K, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9K extends my {
    public static String[] A00 = {"xDq4aPrtB4VOa6dWWLPhCvkNe2Vl9lis", "EsfqB3zUW", "UtEiT2kwdPvCqjHQhdRb9TlQndFxkub5", "Wgbe7hD6UIy", "xb", "RmqoPGkQn7vPyUpVU7ZkSehlX2jVBNRl", "20c7QZBscERNsZTH", "LeRFFk0E0DkpEnw35dU8lGRVd8w5nI17"};

    public final AnonymousClass36 A09(AnonymousClass36 anonymousClass36) throws AnonymousClass37 {
        int i = anonymousClass36.A02;
        if (i != 3 && i != 2) {
            if (A00[2].charAt(30) != 'b') {
                throw new RuntimeException();
            }
            A00[3] = "ty1ASCrQyl5";
            if (i != 268435456 && i != 536870912 && i != 805306368 && i != 4) {
                throw new AnonymousClass37(anonymousClass36);
            }
        }
        if (i != 2) {
            return new AnonymousClass36(anonymousClass36.A03, anonymousClass36.A01, 2);
        }
        return AnonymousClass36.A05;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8 */
    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass38
    public final void AGX(ByteBuffer byteBuffer) {
        int resampledSize;
        int resampledSize2 = byteBuffer.position();
        int size = byteBuffer.limit();
        int limit = size - resampledSize2;
        int position = ((my) this).A05.A02;
        switch (position) {
            case 3:
                limit *= 2;
                break;
            case 4:
            case 805306368:
                limit /= 2;
                break;
            case 268435456:
                break;
            case 536870912:
                int position2 = limit / 3;
                limit = position2 * 2;
                break;
            default:
                throw new IllegalStateException();
        }
        ByteBuffer buffer = A00(limit);
        int position3 = ((my) this).A05.A02;
        switch (position3) {
            case 3:
                while (resampledSize2 < size) {
                    buffer.put((byte) 0);
                    int position4 = byteBuffer.get(resampledSize2);
                    buffer.put((byte) ((position4 & 255) - 128));
                    resampledSize2++;
                }
                resampledSize = byteBuffer.limit();
                if (A00[7].charAt(16) != 53) {
                    throw new RuntimeException();
                }
                A00[5] = "iqTXYqAhTQO7Wpg5y1SXfPoSIsa3UBxa";
                byteBuffer.position(resampledSize);
                buffer.flip();
                return;
            case 4:
                while (resampledSize2 < size) {
                    int position5 = (int) (32767.0f * AbstractC01014a.A00(byteBuffer.getFloat(resampledSize2), -1.0f, 1.0f));
                    int limit2 = (short) position5;
                    int position6 = limit2 & 255;
                    buffer.put((byte) position6);
                    int position7 = limit2 >> 8;
                    buffer.put((byte) (position7 & 255));
                    resampledSize2 += 4;
                }
                resampledSize = byteBuffer.limit();
                if (A00[7].charAt(16) != 53) {
                    throw new RuntimeException();
                }
                A00[5] = "iqTXYqAhTQO7Wpg5y1SXfPoSIsa3UBxa";
                byteBuffer.position(resampledSize);
                buffer.flip();
                return;
            case 268435456:
                while (resampledSize2 < size) {
                    int position8 = resampledSize2 + 1;
                    buffer.put(byteBuffer.get(position8));
                    buffer.put(byteBuffer.get(resampledSize2));
                    resampledSize2 += 2;
                }
                resampledSize = byteBuffer.limit();
                if (A00[7].charAt(16) != 53) {
                    throw new RuntimeException();
                }
                A00[5] = "iqTXYqAhTQO7Wpg5y1SXfPoSIsa3UBxa";
                byteBuffer.position(resampledSize);
                buffer.flip();
                return;
            case 536870912:
                while (resampledSize2 < size) {
                    int position9 = resampledSize2 + 1;
                    buffer.put(byteBuffer.get(position9));
                    int position10 = resampledSize2 + 2;
                    buffer.put(byteBuffer.get(position10));
                    resampledSize2 += 3;
                }
                resampledSize = byteBuffer.limit();
                if (A00[7].charAt(16) != 53) {
                    throw new RuntimeException();
                }
                A00[5] = "iqTXYqAhTQO7Wpg5y1SXfPoSIsa3UBxa";
                byteBuffer.position(resampledSize);
                buffer.flip();
                return;
            case 805306368:
                while (resampledSize2 < size) {
                    int position11 = resampledSize2 + 2;
                    buffer.put(byteBuffer.get(position11));
                    int position12 = resampledSize2 + 3;
                    buffer.put(byteBuffer.get(position12));
                    resampledSize2 += 4;
                }
                resampledSize = byteBuffer.limit();
                if (A00[7].charAt(16) != 53) {
                    throw new RuntimeException();
                }
                A00[5] = "iqTXYqAhTQO7Wpg5y1SXfPoSIsa3UBxa";
                byteBuffer.position(resampledSize);
                buffer.flip();
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
