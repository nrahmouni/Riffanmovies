package io.bidmachine;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.DeviceType;
import com.explorestack.protobuf.adcom.OS;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.Device;
import io.bidmachine.utils.BluetoothUtils;
import io.bidmachine.utils.DeviceUtils;
import io.bidmachine.utils.ProtoUtils;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: DeviceParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class x3 {

    @NonNull
    private final y2 deviceConnectionParams;

    public void build(@NonNull Context context, @NonNull RequestTokenPayload.Builder builder, @NonNull DataRestrictions dataRestrictions) {
        Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, dataRestrictions);
        Objects.requireNonNull(builder);
        Utils.ifNotNull(builderCreateDeviceBuilder, new a3(builder));
    }

    public x3(@NonNull y2 y2Var) {
        this.deviceConnectionParams = y2Var;
    }

    @Nullable
    private Device.Builder createDeviceBuilder(@NonNull Context context, @NonNull DataRestrictions dataRestrictions) {
        try {
            Device.Builder builderNewBuilder = Device.newBuilder();
            fillDeviceBuilder(context, builderNewBuilder, dataRestrictions);
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private com.explorestack.protobuf.adcom.Context.Device.Builder createDeviceContextBuilder(@NonNull Context context, @NonNull TargetingParams targetingParams, @NonNull TargetingParams targetingParams2, @NonNull DataRestrictions dataRestrictions, @Nullable ConnectionType connectionType) {
        try {
            com.explorestack.protobuf.adcom.Context.Device.Builder builderNewBuilder = com.explorestack.protobuf.adcom.Context.Device.newBuilder();
            fillDeviceContextBuilder(context, builderNewBuilder, targetingParams, targetingParams2, dataRestrictions, connectionType);
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void fillDeviceBuilder(@NonNull Context context, @NonNull final Device.Builder builder, @NonNull DataRestrictions dataRestrictions) {
        j2 j2Var = j2.get();
        String ifv = j2Var.getIFV();
        Objects.requireNonNull(builder);
        Utils.ifNotEmpty(ifv, new l3(builder));
        builder.setBmIfv(j2Var.obtainBMIFV(context));
        Set inputLanguageSet = DeviceUtils.getInputLanguageSet(context);
        if (!inputLanguageSet.isEmpty()) {
            builder.addAllInputlanguage(inputLanguageSet);
        }
        Utils.ifNotNull(DeviceUtils.isCharging(context), new Executable() { // from class: io.bidmachine.v3
            public final void execute(Object obj) {
                builder.setCharging(((Boolean) obj).booleanValue());
            }
        });
        Utils.ifNotNull(BluetoothUtils.isHeadsetConnected(context), new Executable() { // from class: io.bidmachine.w3
            public final void execute(Object obj) {
                builder.setHeadset(((Boolean) obj).booleanValue());
            }
        });
        Double batteryLevel = DeviceUtils.getBatteryLevel(context);
        if (batteryLevel != null) {
            builder.setBatterylevel(batteryLevel.floatValue());
        }
        Utils.ifNotNull(DeviceUtils.isBatterySaverEnabled(context), new b3(builder));
        builder.setDarkmode(DeviceUtils.isDarkModeEnabled(context));
        Utils.ifNotNull(DeviceUtils.isAirplaneModeOn(context), new c3(builder));
        Utils.ifNotNull(DeviceUtils.isDoNotDisturbOn(context), new d3(builder));
        if (dataRestrictions.canSendDeviceInfo()) {
            Utils.ifNotEmpty(DeviceUtils.getDeviceName(context), new e3(builder));
            this.deviceConnectionParams.build(context, builder, DeviceUtils.getConnectionType(context));
        }
        Double screenBrightnessRatio = DeviceUtils.getScreenBrightnessRatio(context);
        if (screenBrightnessRatio != null) {
            builder.setScreenbright(screenBrightnessRatio.floatValue());
        }
        builder.setLastbootup(SystemClock.elapsedRealtime());
        Set connectedHeadsets = BluetoothUtils.getConnectedHeadsets(context);
        if (connectedHeadsets != null && !connectedHeadsets.isEmpty()) {
            Utils.ifNotNull((String) connectedHeadsets.iterator().next(), new f3(builder));
        }
        builder.setApilevel(Build.VERSION.SDK_INT);
        builder.setTime(TimeManager.currentTimeMillis());
        Utils.ifNotEmpty(TimeManager.getTimezoneId(), new g3(builder));
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(context);
        Long availableDiskSpaceInMB = deviceInfoObtain.getAvailableDiskSpaceInMB();
        if (availableDiskSpaceInMB != null) {
            builder.setDiskspace(availableDiskSpaceInMB.intValue());
        }
        Long totalDiskSpaceInMB = deviceInfoObtain.getTotalDiskSpaceInMB();
        if (totalDiskSpaceInMB != null) {
            builder.setTotaldisk(totalDiskSpaceInMB.intValue());
        }
        builder.setJailbreak(deviceInfoObtain.isDeviceRooted());
        Utils.ifNotNull(deviceInfoObtain.getAudio().isRingMuted(context), new h3(builder));
        Float volumeLevel = deviceInfoObtain.getAudio().getVolumeLevel(context);
        if (volumeLevel != null) {
            builder.setAudioContext(com.explorestack.protobuf.adcom.Context.Device.AudioContext.newBuilder().setVolumelevel(volumeLevel.floatValue()).build());
        }
        deviceInfoObtain.updateHwInfo(context);
        Utils.ifNotNull(deviceInfoObtain.getRam().getTotalMemBytes(), new p3(builder));
        Utils.ifNotNull(deviceInfoObtain.getRam().getFreeMemBytes(), new q3(builder));
        Utils.ifNotEmpty(deviceInfoObtain.getCpu().getName(), new r3(builder));
        Utils.ifNotEmpty(deviceInfoObtain.getCpu().getVendor(), new Executable() { // from class: io.bidmachine.s3
            public final void execute(Object obj) {
                builder.setCpuvendor((String) obj);
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getGpu().getName(), new Executable() { // from class: io.bidmachine.t3
            public final void execute(Object obj) {
                builder.setGpuname((String) obj);
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getGpu().getVendor(), new Executable() { // from class: io.bidmachine.u3
            public final void execute(Object obj) {
                builder.setGpuvendor((String) obj);
            }
        });
    }

    private void fillDeviceContextBuilder(@NonNull Context context, @NonNull com.explorestack.protobuf.adcom.Context.Device.Builder builder, @NonNull TargetingParams targetingParams, @NonNull TargetingParams targetingParams2, @NonNull DataRestrictions dataRestrictions, @Nullable ConnectionType connectionType) {
        DeviceType deviceType;
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(context);
        if (deviceInfoObtain.isTablet) {
            deviceType = DeviceType.DEVICE_TYPE_TABLET;
        } else {
            deviceType = DeviceType.DEVICE_TYPE_PHONE_DEVICE;
        }
        builder.setType(deviceType);
        builder.setOs(OS.OS_ANDROID);
        builder.setOsv(DeviceUtils.getOsVersion());
        builder.setPxratio(deviceInfoObtain.screenDensity);
        builder.setPpi(deviceInfoObtain.screenDpi);
        Point screenSize = Utils.getScreenSize(context);
        builder.setW(screenSize.x);
        builder.setH(screenSize.y);
        builder.setIfa(AdvertisingDataManager.getAdvertisingId(context, !dataRestrictions.canSendIfa()));
        builder.setLmt(AdvertisingDataManager.isLimitAdTrackingEnabled());
        if (dataRestrictions.canSendDeviceInfo()) {
            if (connectionType == null) {
                connectionType = DeviceUtils.getConnectionType(context);
            }
            builder.setContype(connectionType);
            builder.setMake(DeviceUtils.getManufacturer());
            Utils.ifNotEmpty(UserAgentManager.getUserAgent(context), new i3(builder));
            Utils.ifNotNull(deviceInfoObtain.model, new j3(builder));
            Utils.ifNotNull(deviceInfoObtain.getHWV(), new k3(builder));
            Utils.ifNotEmpty(Locale.getDefault().getLanguage(), new m3(builder));
            Utils.ifNotEmpty(deviceInfoObtain.phoneMCCMNC, new n3(builder));
            Utils.ifNotEmpty(deviceInfoObtain.phoneCarrier, new o3(builder));
            this.deviceConnectionParams.build(context, builder, connectionType);
        }
        if (dataRestrictions.canSendGeoPosition()) {
            builder.setGeo(ProtoUtils.createGeoBuilderWithLocation(context, targetingParams.getDeviceLocation(), targetingParams2.getDeviceLocation(), true));
        }
    }

    public void build(@NonNull Context context, @NonNull com.explorestack.protobuf.adcom.Context.Builder builder, @NonNull TargetingParams targetingParams, @NonNull TargetingParams targetingParams2, @NonNull DataRestrictions dataRestrictions, @Nullable ConnectionType connectionType) {
        com.explorestack.protobuf.adcom.Context.Device.Builder builderCreateDeviceContextBuilder = createDeviceContextBuilder(context, targetingParams, targetingParams2, dataRestrictions, connectionType);
        if (builderCreateDeviceContextBuilder != null) {
            Device.Builder builderCreateDeviceBuilder = createDeviceBuilder(context, dataRestrictions);
            if (builderCreateDeviceBuilder != null) {
                builderCreateDeviceContextBuilder.addExtProto(Any.pack(builderCreateDeviceBuilder.build()));
            }
            builder.setDevice(builderCreateDeviceContextBuilder);
        }
    }
}
