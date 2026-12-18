package io.bidmachine.displays.mapper;

import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import wh.p;

/* JADX INFO: compiled from: PrivacySheetDataMapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class PrivacySheetDataMapper {
    private final LabelDataMapper labelDataMapper;

    public PrivacySheetDataMapper(LabelDataMapper labelDataMapper) {
        p.g(labelDataMapper, "labelDataMapper");
        this.labelDataMapper = labelDataMapper;
    }

    public final PrivacySheetData map(Ad.Display.Native.Asset asset) {
        p.g(asset, "data");
        try {
            String value = asset.getData().getValue();
            p.f(value, "data.data.value");
            PrivacySheetParams json = PrivacySheetParamsParser.parseJson(value);
            if (json == null) {
                return null;
            }
            LabelDataMapper labelDataMapper = this.labelDataMapper;
            Ad.Display.Native.Asset.LabelAsset label = asset.getLabel();
            p.f(label, "data.label");
            LabelData map = labelDataMapper.map(label);
            if (map == null) {
                return null;
            }
            return new PrivacySheetData(map, json);
        } catch (Throwable unused) {
            return null;
        }
    }
}
