package com.android.cast.dlna.dmr;

import org.fourthline.cling.support.model.TransportState;

/* JADX INFO: compiled from: RenderControl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum RenderState {
    IDLE,
    PREPARING,
    PLAYING,
    PAUSED,
    STOPPED,
    ERROR;

    public static final /* synthetic */ ph.a b = kotlin.enums.a.a(a());

    /* JADX INFO: compiled from: RenderControl.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RenderState.values().length];
            try {
                iArr[RenderState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderState.PREPARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RenderState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RenderState.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RenderState.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static ph.a getEntries() {
        return b;
    }

    public final TransportState toTransportState() {
        int i = a.$EnumSwitchMapping$0[ordinal()];
        if (i == 1 || i == 2) {
            return TransportState.PLAYING;
        }
        if (i != 3) {
            return (i == 4 || i == 5) ? TransportState.STOPPED : TransportState.NO_MEDIA_PRESENT;
        }
        return TransportState.PAUSED_PLAYBACK;
    }
}
