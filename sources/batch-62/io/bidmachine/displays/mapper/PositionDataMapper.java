package io.bidmachine.displays.mapper;

import com.explorestack.protobuf.adcom.NativeAssetPosition;
import io.bidmachine.PositionData;
import io.bidmachine.media3.datasource.DataSchemeDataSource;
import wh.p;

/* JADX INFO: compiled from: PositionDataMapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class PositionDataMapper {

    /* JADX INFO: compiled from: PositionDataMapper.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeAssetPosition.values().length];
            try {
                iArr[NativeAssetPosition.ASSET_POSITION_TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeAssetPosition.ASSET_POSITION_TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeAssetPosition.ASSET_POSITION_BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeAssetPosition.ASSET_POSITION_BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final PositionData map(NativeAssetPosition nativeAssetPosition) {
        PositionData positionData;
        p.g(nativeAssetPosition, DataSchemeDataSource.SCHEME_DATA);
        try {
            int i2 = WhenMappings.$EnumSwitchMapping$0[nativeAssetPosition.ordinal()];
            if (i2 == 1) {
                positionData = PositionData.TopLeft;
            } else if (i2 == 2) {
                positionData = PositionData.TopRight;
            } else if (i2 == 3) {
                positionData = PositionData.BottomLeft;
            } else {
                if (i2 != 4) {
                    return null;
                }
                positionData = PositionData.BottomRight;
            }
            return positionData;
        } catch (Throwable unused) {
            return null;
        }
    }
}
