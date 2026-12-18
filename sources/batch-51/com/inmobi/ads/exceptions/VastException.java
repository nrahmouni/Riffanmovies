package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Keep
public final class VastException extends Exception {
    private final int mVastErrorCode;
    private short telemetryErrorCode;

    public static /* synthetic */ void getTelemetryErrorCode$annotations() {
    }

    private final void convertVastErrorToTelemetryErrorCode() {
        short s;
        int i = this.mVastErrorCode;
        if (i == 100) {
            s = 59;
        } else if (i == 101) {
            s = 69;
        } else if (i == 201) {
            s = 71;
        } else if (i == 405) {
            s = 66;
        } else if (i == 900) {
            s = 70;
        } else if (i == 600) {
            s = 61;
        } else if (i == 601) {
            s = 23;
        } else if (i == 603) {
            s = 60;
        } else if (i != 604) {
            switch (i) {
                case 300:
                    s = 63;
                    break;
                case 301:
                    s = 72;
                    break;
                case 302:
                    s = 73;
                    break;
                case 303:
                    s = 74;
                    break;
                default:
                    switch (i) {
                        case 400:
                            s = 62;
                            break;
                        case 401:
                            s = 64;
                            break;
                        case 402:
                            s = 65;
                            break;
                        case 403:
                            s = 68;
                            break;
                        default:
                            s = 0;
                            break;
                    }
                    break;
            }
        } else {
            s = 67;
        }
        this.telemetryErrorCode = s;
    }

    public VastException(int i) {
        this.mVastErrorCode = i;
    }

    public final short getTelemetryErrorCode() {
        convertVastErrorToTelemetryErrorCode();
        return this.telemetryErrorCode;
    }
}
