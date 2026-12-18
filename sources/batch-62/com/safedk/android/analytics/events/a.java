package com.safedk.android.analytics.events;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements Comparator<MaxEvent> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(MaxEvent maxEvent, MaxEvent maxEvent2) {
        if (maxEvent.c() > maxEvent2.c()) {
            return 1;
        }
        if (maxEvent.c() < maxEvent2.c()) {
            return -1;
        }
        return 0;
    }
}
