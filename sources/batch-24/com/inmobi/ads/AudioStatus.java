package com.inmobi.ads;

import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum AudioStatus {
    PLAYING,
    PAUSED,
    COMPLETED;

    private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public /* bridge */ /* synthetic */ Object from(Object obj) {
            return from(((Number) obj).intValue());
        }

        private Companion() {
        }

        public AudioStatus from(int i) {
            if (i != 0) {
                return i != 1 ? AudioStatus.COMPLETED : AudioStatus.PAUSED;
            }
            return AudioStatus.PLAYING;
        }

        public Integer to(AudioStatus audioStatus) {
            p.g(audioStatus, "item");
            return Integer.valueOf(audioStatus.ordinal());
        }
    }

    public static AudioStatus from(int i) {
        return Companion.from(i);
    }

    public static ph.a<AudioStatus> getEntries() {
        return $ENTRIES;
    }

    public static int to(AudioStatus audioStatus) {
        return Companion.to(audioStatus).intValue();
    }
}
