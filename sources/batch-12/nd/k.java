package nd;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.TrackEventType;
import io.bidmachine.displays.mapper.LabelDataMapper;
import io.bidmachine.displays.mapper.PositionDataMapper;
import io.bidmachine.displays.mapper.PrivacySheetDataMapper;
import io.bidmachine.util.Executable;
import io.bidmachine.util.Utils;

/* JADX INFO: compiled from: NativeAdObjectParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends a {

    @NonNull
    private final LabelDataMapper labelDataMapper;

    @NonNull
    private final PositionDataMapper positionDataMapper;

    @NonNull
    private final PrivacySheetDataMapper privacySheetDataMapper;

    @Override // nd.h
    public boolean isValid() {
        return true;
    }

    public k(@NonNull Ad ad) {
        super(ad);
        PositionDataMapper positionDataMapper = new PositionDataMapper();
        this.positionDataMapper = positionDataMapper;
        LabelDataMapper labelDataMapper = new LabelDataMapper(positionDataMapper);
        this.labelDataMapper = labelDataMapper;
        this.privacySheetDataMapper = new PrivacySheetDataMapper(labelDataMapper);
        Ad.Display.Native r6 = ad.getDisplay().getNative();
        Ad.Display.Native.LinkAsset link = r6.getLink();
        if (link != null && link != Ad.Display.Native.LinkAsset.getDefaultInstance()) {
            getData().put("clickUrl", link.getUrl());
            for (int i = 0; i < link.getTrkrCount(); i++) {
                addEvent(TrackEventType.Click, link.getTrkr(i));
            }
        }
        for (Ad.Display.Native.Asset asset : r6.getAssetList()) {
            int id = asset.getId();
            if (id != 4) {
                if (id != 7) {
                    if (id != 8) {
                        if (id != 101) {
                            if (id != 102) {
                                if (id != 123) {
                                    if (id != 124) {
                                        if (id != 127) {
                                            if (id == 128) {
                                                getData().put("imageUrl", asset.getImage().getUrl());
                                            }
                                        } else {
                                            getData().put("description", asset.getData().getValue());
                                        }
                                    } else {
                                        getData().put("iconUrl", asset.getImage().getUrl());
                                    }
                                } else {
                                    getData().put("title", asset.getTitle().getText());
                                }
                            } else {
                                Utils.ifNotNull(this.privacySheetDataMapper.map(asset), new Executable() { // from class: nd.j
                                    public final void execute(Object obj) {
                                        this.a.lambda$new$1((PrivacySheetData) obj);
                                    }
                                });
                            }
                        } else {
                            Utils.ifNotNull(this.labelDataMapper.map(asset.getLabel()), new Executable() { // from class: nd.i
                                public final void execute(Object obj) {
                                    this.a.lambda$new$0((LabelData) obj);
                                }
                            });
                        }
                    } else {
                        getData().put("cta", asset.getData().getValue());
                    }
                } else {
                    try {
                        getData().put("rating", Float.valueOf(asset.getData().getValue()));
                    } catch (NumberFormatException unused) {
                    }
                }
            } else {
                Ad.Display.Native.Asset.VideoAsset defaultInstance = Ad.Display.Native.Asset.VideoAsset.getDefaultInstance();
                if (!asset.getVideo().getCurl().equals(defaultInstance.getCurl())) {
                    getData().put("videoUrl", asset.getVideo().getCurl());
                }
                if (!asset.getVideo().getAdm().equals(defaultInstance.getAdm())) {
                    getData().put("videoAdm", asset.getVideo().getAdm());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(LabelData labelData) {
        getData().put("adLabel", labelData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(PrivacySheetData privacySheetData) {
        getData().put("privacySheet", privacySheetData);
    }
}
