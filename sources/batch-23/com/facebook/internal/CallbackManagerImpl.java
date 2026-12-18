package com.facebook.internal;

import android.content.Intent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CallbackManagerImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CallbackManagerImpl implements o1.h {
    public static final b b = new b(null);
    public static final Map<Integer, a> c = new HashMap();
    public final Map<Integer, a> a = new HashMap();

    /* JADX INFO: compiled from: CallbackManagerImpl.kt */
    public enum RequestCodeOffset {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8),
        GamingFriendFinder(9),
        GamingGroupIntegration(10),
        Referral(11),
        GamingContextCreate(12),
        GamingContextSwitch(13),
        GamingContextChoose(14),
        TournamentShareDialog(15),
        TournamentJoinDialog(16);

        private final int offset;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static RequestCodeOffset[] valuesCustom() {
            RequestCodeOffset[] requestCodeOffsetArrValuesCustom = values();
            return (RequestCodeOffset[]) Arrays.copyOf(requestCodeOffsetArrValuesCustom, requestCodeOffsetArrValuesCustom.length);
        }

        RequestCodeOffset(int i) {
            this.offset = i;
        }

        public final int toRequestCode() {
            return o1.t.q() + this.offset;
        }
    }

    /* JADX INFO: compiled from: CallbackManagerImpl.kt */
    public interface a {
        boolean a(int i, Intent intent);
    }

    /* JADX INFO: compiled from: CallbackManagerImpl.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }

        public final synchronized a b(int i) {
            return (a) CallbackManagerImpl.c.get(Integer.valueOf(i));
        }

        public final boolean c(int i, int i2, Intent intent) {
            a aVarB = b(i);
            if (aVarB == null) {
                return false;
            }
            return aVarB.a(i2, intent);
        }
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        a aVar = this.a.get(Integer.valueOf(i));
        return aVar == null ? b.c(i, i2, intent) : aVar.a(i2, intent);
    }
}
