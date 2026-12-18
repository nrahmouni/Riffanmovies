package com.kc.openset.constant;

import com.jiagu.sdk.OSETSDKProtected;
import com.qihoo.SdkProtected.OSETSDK.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@a
public enum LogUploadType {
    INIT_TRACK,
    REQUEST_TRACK,
    REQUEST_SUCCESS_TRACK,
    REQUEST_RESULT_TRACK,
    IMP_TRACK,
    CLICK_TRACK,
    CLOSE_TRACK,
    USER_TRACK,
    ERROR_TRACK,
    REQUEST_ALL_TRACK,
    SKIP_TRACK,
    REWARD_TRACK,
    APPLICATION_LIST_TRACK,
    REWARD_LIFECYCLE_TRACK,
    IMP_USER_TRACK,
    KS_VIDEO_CONTENT_OPEN,
    TAP_TAP_REPORT_TRACK,
    TT_VIDEO_CONTENT_OPEN,
    BID_RESULT_TRACK;

    static {
        OSETSDKProtected.interface11(283);
    }

    public static native LogUploadType valueOf(String str);

    public static native LogUploadType[] values();
}
