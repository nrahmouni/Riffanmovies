package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.ParsableByteArray;
import io.bidmachine.media3.common.util.UnstableApi;
import io.bidmachine.media3.container.NalUnitUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@UnstableApi
public final class AvcConfig {
    public final int bitdepthChroma;
    public final int bitdepthLuma;

    @Nullable
    public final String codecs;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    public final int height;
    public final List<byte[]> initializationData;
    public final int maxNumReorderFrames;
    public final int nalUnitLengthFieldLength;
    public final float pixelWidthHeightRatio;
    public final int width;

    public static AvcConfig parse(ParsableByteArray parsableByteArray) throws ParserException {
        float f;
        String strBuildAvcCodecString;
        int i;
        int i2;
        int i3;
        int i5;
        int i6;
        int i7;
        int i10;
        try {
            parsableByteArray.skipBytes(4);
            int unsignedByte = (parsableByteArray.readUnsignedByte() & 3) + 1;
            if (unsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int unsignedByte2 = parsableByteArray.readUnsignedByte() & 31;
            for (int i11 = 0; i11 < unsignedByte2; i11++) {
                arrayList.add(buildNalUnitForChild(parsableByteArray));
            }
            int unsignedByte3 = parsableByteArray.readUnsignedByte();
            for (int i12 = 0; i12 < unsignedByte3; i12++) {
                arrayList.add(buildNalUnitForChild(parsableByteArray));
            }
            int i13 = -1;
            if (unsignedByte2 > 0) {
                NalUnitUtil.SpsData spsNalUnit = NalUnitUtil.parseSpsNalUnit((byte[]) arrayList.get(0), unsignedByte, ((byte[]) arrayList.get(0)).length);
                int i14 = spsNalUnit.width;
                int i15 = spsNalUnit.height;
                int i16 = spsNalUnit.bitDepthLumaMinus8 + 8;
                int i17 = spsNalUnit.bitDepthChromaMinus8 + 8;
                int i18 = spsNalUnit.colorSpace;
                int i19 = spsNalUnit.colorRange;
                int i20 = spsNalUnit.colorTransfer;
                int i21 = spsNalUnit.maxNumReorderFrames;
                float f2 = spsNalUnit.pixelWidthHeightRatio;
                strBuildAvcCodecString = CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.profileIdc, spsNalUnit.constraintsFlagsAndReservedZero2Bits, spsNalUnit.levelIdc);
                i10 = i20;
                i = i21;
                f = f2;
                i5 = i17;
                i6 = i18;
                i7 = i19;
                i2 = i14;
                i13 = i15;
                i3 = i16;
            } else {
                f = 1.0f;
                strBuildAvcCodecString = null;
                i = 16;
                i2 = -1;
                i3 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i10 = -1;
            }
            return new AvcConfig(arrayList, unsignedByte, i2, i13, i3, i5, i6, i7, i10, i, f, strBuildAvcCodecString);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }

    private AvcConfig(List<byte[]> list, int i, int i2, int i3, int i5, int i6, int i7, int i10, int i11, int i12, float f, @Nullable String str) {
        this.initializationData = list;
        this.nalUnitLengthFieldLength = i;
        this.width = i2;
        this.height = i3;
        this.bitdepthLuma = i5;
        this.bitdepthChroma = i6;
        this.colorSpace = i7;
        this.colorRange = i10;
        this.colorTransfer = i11;
        this.maxNumReorderFrames = i12;
        this.pixelWidthHeightRatio = f;
        this.codecs = str;
    }

    private static byte[] buildNalUnitForChild(ParsableByteArray parsableByteArray) {
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(unsignedShort);
        return CodecSpecificDataUtil.buildNalUnit(parsableByteArray.getData(), position, unsignedShort);
    }
}
