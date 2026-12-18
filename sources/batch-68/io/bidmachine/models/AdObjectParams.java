package io.bidmachine.models;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Utils;
import io.bidmachine.core.VisibilityParams;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.unified.AdObjectMediationParams;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.utils.ProtoUtils;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class AdObjectParams {

    @NonNull
    private final VisibilityParams visibilityParams = new VisibilityParams();

    @NonNull
    private final Map<TrackEventType, List<String>> trackUrls = new EnumMap(TrackEventType.class);

    @NonNull
    private final AdObjectMediationParams unifiedMediationParams = new AdObjectMediationParams();

    public abstract boolean isValid();

    @CallSuper
    public void prepareExtensions(@NonNull AdExtension adExtension) {
        this.visibilityParams.setTimeThresholdSec(Utils.getOrDefault(adExtension.getViewabilityTimeThreshold(), AdExtension.getDefaultInstance().getViewabilityTimeThreshold(), 1L));
        this.visibilityParams.setPixelThreshold(Utils.getOrDefault(adExtension.getViewabilityPixelThreshold(), AdExtension.getDefaultInstance().getViewabilityPixelThreshold(), 1.0f));
        this.visibilityParams.setIgnoreWindowFocus(adExtension.getViewabilityIgnoreWindowFocus());
        this.visibilityParams.setIgnoreOverlap(adExtension.getViewabilityIgnoreOverlap());
        prepareEvents(adExtension.getEventList());
        getData().put("viewability_time_threshold_sec", Integer.valueOf(adExtension.getViewabilityTimeThreshold()));
        getData().put("viewability_pixel_threshold", Float.valueOf(adExtension.getViewabilityPixelThreshold()));
        getData().put("viewability_ignore_window_focus", Boolean.valueOf(adExtension.getViewabilityIgnoreWindowFocus()));
        getData().put("viewability_ignore_overlap", Boolean.valueOf(adExtension.getViewabilityIgnoreOverlap()));
        getData().put("useNativeClose", Boolean.valueOf(adExtension.getUseNativeClose()));
        getData().put("cacheControl", adExtension.getCreativeLoadingMethod());
        getData().put("placeholderTimeoutSec", Float.valueOf(adExtension.getPlaceholderTimeout()));
        getData().put("skipOffset", Integer.valueOf(adExtension.getSkipoffset()));
        getData().put("companionSkipOffset", Integer.valueOf(adExtension.getCompanionSkipoffset()));
        getData().put("r1", Boolean.valueOf(adExtension.getR1()));
        getData().put("r2", Boolean.valueOf(adExtension.getR2()));
        getData().put("store_url", adExtension.getStoreUrl());
        getData().put("progress_duration", Integer.valueOf(adExtension.getProgressDuration()));
        AdExtension.ControlAsset closeButton = adExtension.getCloseButton();
        if (closeButton != null && closeButton != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("close_button_control_asset", closeButton);
        }
        AdExtension.ControlAsset countdown = adExtension.getCountdown();
        if (countdown != null && countdown != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("countdown_control_asset", countdown);
        }
        AdExtension.ControlAsset progress = adExtension.getProgress();
        if (progress != null && progress != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("progress_control_asset", progress);
        }
        Rendering renderingConfiguration = adExtension.getRenderingConfiguration();
        if (renderingConfiguration == null || renderingConfiguration == Rendering.getDefaultInstance()) {
            return;
        }
        getData().put("rendering_configuration", renderingConfiguration);
    }

    public void addEvent(@NonNull TrackEventType trackEventType, @Nullable String str) {
        ProtoUtils.addEvent(this.trackUrls, trackEventType, str);
    }

    @NonNull
    public Map<String, Object> getData() {
        return this.unifiedMediationParams.getParams();
    }

    @NonNull
    public UnifiedMediationParams getMediationParams() {
        return this.unifiedMediationParams;
    }

    @Nullable
    public List<String> getTrackUrls(@NonNull TrackEventType trackEventType) {
        return this.trackUrls.get(trackEventType);
    }

    @NonNull
    public VisibilityParams getVisibilityParams() {
        return this.visibilityParams;
    }

    public void prepareEvents(@Nullable List<Ad.Event> list) {
        ProtoUtils.prepareEvents(this.trackUrls, list);
    }

    public AdObjectParams(@NonNull Ad ad) {
        AdExtension adExtensionFindFirstAdExtension = ProtoUtils.findFirstAdExtension(ad);
        if (adExtensionFindFirstAdExtension != null) {
            prepareExtensions(adExtensionFindFirstAdExtension);
        }
        prepareExtensions((Map<String, Value>) ad.getExt().getFieldsMap());
    }

    @CallSuper
    public void prepareExtensions(@NonNull Map<String, Value> map) {
        Value value = map.get("omsdk_enabled");
        if (value != null) {
            getData().put("omsdk_enabled", Boolean.valueOf(value.getBoolValue()));
        }
    }
}
