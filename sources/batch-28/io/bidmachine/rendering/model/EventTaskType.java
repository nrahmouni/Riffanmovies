package io.bidmachine.rendering.model;

import io.bidmachine.util.KeyHolder;
import io.bidmachine.util.UtilsKt;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum EventTaskType implements KeyHolder {
    Track("track"),
    Open("open"),
    NotifyOpen("notify_open"),
    Skip("skip"),
    Close("close"),
    Mute("mute"),
    UnMute("unmute"),
    Repeat("repeat"),
    Show("show"),
    Hide("hide"),
    Progress("progress"),
    Schedule("schedule"),
    Start("start"),
    LockVisibility("lock_visibility"),
    UnlockVisibility("unlock_visibility"),
    SimulateClick("simulate_click"),
    OpenPrivacySheet("open_privacy_sheet"),
    ToggleStateGroups("toggle_state_groups");

    public static final Companion Companion = new Companion(null);
    private final String a;

    EventTaskType(String str) {
        this.a = str;
    }

    public static final EventTaskType get(String str) {
        return Companion.get(str);
    }

    public String getKey() {
        return this.a;
    }

    public static final class Companion {
        private Companion() {
        }

        public final EventTaskType get(String str) {
            return (EventTaskType) UtilsKt.find(EventTaskType.values(), str);
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }
}
