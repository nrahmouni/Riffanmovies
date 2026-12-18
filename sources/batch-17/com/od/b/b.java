package com.od.b;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.bean.OSETLogUploadBean;
import com.kc.openset.constant.LogUploadType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {

    @com.qihoo.SdkProtected.OSETSDK.a
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            OSETSDKProtected.interface11(341);
            int[] iArr = new int[LogUploadType.values().length];
            a = iArr;
            try {
                iArr[LogUploadType.INIT_TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogUploadType.REQUEST_TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LogUploadType.REQUEST_RESULT_TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LogUploadType.REQUEST_SUCCESS_TRACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LogUploadType.IMP_TRACK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[LogUploadType.CLICK_TRACK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[LogUploadType.CLOSE_TRACK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[LogUploadType.USER_TRACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[LogUploadType.ERROR_TRACK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[LogUploadType.REQUEST_ALL_TRACK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[LogUploadType.SKIP_TRACK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[LogUploadType.REWARD_TRACK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[LogUploadType.REWARD_LIFECYCLE_TRACK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[LogUploadType.IMP_USER_TRACK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[LogUploadType.BID_RESULT_TRACK.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[LogUploadType.APPLICATION_LIST_TRACK.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[LogUploadType.TT_VIDEO_CONTENT_OPEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[LogUploadType.KS_VIDEO_CONTENT_OPEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static {
        OSETSDKProtected.interface11(342);
    }

    public static native void a(OSETLogUploadBean oSETLogUploadBean);

    private static native void b(OSETLogUploadBean oSETLogUploadBean);
}
