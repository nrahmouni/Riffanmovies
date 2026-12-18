package io.bidmachine.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.ProtocolMessageEnum;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public enum ActionType implements ProtocolMessageEnum {
    ACTION_TYPE_INVALID(0),
    ACTION_TYPE_AD_LOADING(ACTION_TYPE_AD_LOADING_VALUE),
    ACTION_TYPE_SHOWING(ACTION_TYPE_SHOWING_VALUE),
    ACTION_TYPE_VIEWING(ACTION_TYPE_VIEWING_VALUE),
    ACTION_TYPE_CLICKING(ACTION_TYPE_CLICKING_VALUE),
    ACTION_TYPE_CLOSING(ACTION_TYPE_CLOSING_VALUE),
    ACTION_TYPE_AD_DESTROYING(ACTION_TYPE_AD_DESTROYING_VALUE),
    ACTION_TYPE_SESSION_INITIALIZING(ACTION_TYPE_SESSION_INITIALIZING_VALUE),
    ACTION_TYPE_REQUEST_LOADING(ACTION_TYPE_REQUEST_LOADING_VALUE),
    ACTION_TYPE_REQUEST_CANCELING(ACTION_TYPE_REQUEST_CANCELING_VALUE),
    ACTION_TYPE_HB_INITIALIZING(ACTION_TYPE_HB_INITIALIZING_VALUE),
    ACTION_TYPE_HB_PREPARING(ACTION_TYPE_HB_PREPARING_VALUE),
    UNRECOGNIZED(-1);

    public static final int ACTION_TYPE_AD_DESTROYING_VALUE = 505;
    public static final int ACTION_TYPE_AD_LOADING_VALUE = 500;
    public static final int ACTION_TYPE_CLICKING_VALUE = 503;
    public static final int ACTION_TYPE_CLOSING_VALUE = 504;
    public static final int ACTION_TYPE_HB_INITIALIZING_VALUE = 701;
    public static final int ACTION_TYPE_HB_PREPARING_VALUE = 702;
    public static final int ACTION_TYPE_INVALID_VALUE = 0;
    public static final int ACTION_TYPE_REQUEST_CANCELING_VALUE = 508;
    public static final int ACTION_TYPE_REQUEST_LOADING_VALUE = 507;
    public static final int ACTION_TYPE_SESSION_INITIALIZING_VALUE = 506;
    public static final int ACTION_TYPE_SHOWING_VALUE = 501;
    public static final int ACTION_TYPE_VIEWING_VALUE = 502;
    private final int value;
    private static final Internal.EnumLiteMap<ActionType> internalValueMap = new Internal.EnumLiteMap<ActionType>() { // from class: io.bidmachine.protobuf.ActionType.1
        public ActionType findValueByNumber(int i) {
            return ActionType.forNumber(i);
        }
    };
    private static final ActionType[] VALUES = values();

    public static ActionType forNumber(int i) {
        if (i == 0) {
            return ACTION_TYPE_INVALID;
        }
        if (i == 701) {
            return ACTION_TYPE_HB_INITIALIZING;
        }
        if (i == 702) {
            return ACTION_TYPE_HB_PREPARING;
        }
        switch (i) {
            case ACTION_TYPE_AD_LOADING_VALUE:
                return ACTION_TYPE_AD_LOADING;
            case ACTION_TYPE_SHOWING_VALUE:
                return ACTION_TYPE_SHOWING;
            case ACTION_TYPE_VIEWING_VALUE:
                return ACTION_TYPE_VIEWING;
            case ACTION_TYPE_CLICKING_VALUE:
                return ACTION_TYPE_CLICKING;
            case ACTION_TYPE_CLOSING_VALUE:
                return ACTION_TYPE_CLOSING;
            case ACTION_TYPE_AD_DESTROYING_VALUE:
                return ACTION_TYPE_AD_DESTROYING;
            case ACTION_TYPE_SESSION_INITIALIZING_VALUE:
                return ACTION_TYPE_SESSION_INITIALIZING;
            case ACTION_TYPE_REQUEST_LOADING_VALUE:
                return ACTION_TYPE_REQUEST_LOADING;
            case ACTION_TYPE_REQUEST_CANCELING_VALUE:
                return ACTION_TYPE_REQUEST_CANCELING;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<ActionType> internalGetValueMap() {
        return internalValueMap;
    }

    @Deprecated
    public static ActionType valueOf(int i) {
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

    ActionType(int i) {
        this.value = i;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return (Descriptors.EnumDescriptor) ExtensionsProto.getDescriptor().getEnumTypes().get(2);
    }

    public static ActionType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
