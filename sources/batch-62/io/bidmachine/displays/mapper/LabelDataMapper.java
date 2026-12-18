package io.bidmachine.displays.mapper;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.NativeAssetPosition;
import fi.c;
import io.bidmachine.LabelData;
import io.bidmachine.PositionData;
import io.bidmachine.media3.datasource.DataSchemeDataSource;
import io.bidmachine.util.UtilsKt;
import wh.p;

/* JADX INFO: compiled from: LabelDataMapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class LabelDataMapper {
    private final PositionDataMapper positionDataMapper;

    public LabelDataMapper(PositionDataMapper positionDataMapper) {
        p.g(positionDataMapper, "positionDataMapper");
        this.positionDataMapper = positionDataMapper;
    }

    public final LabelData map(Ad.Display.Native.Asset.LabelAsset labelAsset) {
        p.g(labelAsset, DataSchemeDataSource.SCHEME_DATA);
        try {
            PositionDataMapper positionDataMapper = this.positionDataMapper;
            NativeAssetPosition pos = labelAsset.getPos();
            p.f(pos, "data.pos");
            PositionData map = positionDataMapper.map(pos);
            if (map == null) {
                return null;
            }
            String content = labelAsset.getContent();
            p.f(content, "data.content");
            byte[] bytes = content.getBytes(c.b);
            p.f(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(bytes, 0, 1, null);
            if (bArrDecodeBase64$default == null) {
                return null;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecodeBase64$default, 0, bArrDecodeBase64$default.length);
            float w = labelAsset.getW();
            float h = labelAsset.getH();
            p.f(bitmapDecodeByteArray, "image");
            return new LabelData(w, h, bitmapDecodeByteArray, map);
        } catch (Throwable unused) {
            return null;
        }
    }
}
