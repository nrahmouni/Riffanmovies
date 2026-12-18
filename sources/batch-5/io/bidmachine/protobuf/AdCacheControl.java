package io.bidmachine.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.ProtocolMessageEnum;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum AdCacheControl implements ProtocolMessageEnum {
    AD_CACHE_CONTROL_DISABLED(0),
    AD_CACHE_CONTROL_ENABLED(1),
    UNRECOGNIZED(-1);

    public static final int AD_CACHE_CONTROL_DISABLED_VALUE = 0;
    public static final int AD_CACHE_CONTROL_ENABLED_VALUE = 1;
    private final int value;
    private static final Internal.EnumLiteMap<AdCacheControl> internalValueMap = new Internal.EnumLiteMap<AdCacheControl>() { // from class: io.bidmachine.protobuf.AdCacheControl.1
        public AdCacheControl findValueByNumber(int i) {
            return AdCacheControl.forNumber(i);
        }
    };
    private static final AdCacheControl[] VALUES = values();

    public static AdCacheControl forNumber(int i) {
        if (i == 0) {
            return AD_CACHE_CONTROL_DISABLED;
        }
        if (i != 1) {
            return null;
        }
        return AD_CACHE_CONTROL_ENABLED;
    }

    public static Internal.EnumLiteMap<AdCacheControl> internalGetValueMap() {
        return internalValueMap;
    }

    @Deprecated
    public static AdCacheControl valueOf(int i) {
        return forNumber(i);
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this != UNRECOGNIZED) {
            return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
        }
        throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
    }

    AdCacheControl(int i) {
        this.value = i;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return (Descriptors.EnumDescriptor) ExtensionsProto.getDescriptor().getEnumTypes().get(5);
    }

    public static AdCacheControl valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() == getDescriptor()) {
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }

    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return getDescriptor();
    }
}
