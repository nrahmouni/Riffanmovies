package com.vungle.ads.internal.task;

import wh.p;

/* JADX INFO: compiled from: JobRunnerThreadPriorityHelper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class JobRunnerThreadPriorityHelper implements ThreadPriorityHelper {
    public int makeAndroidThreadPriority(JobInfo jobInfo) {
        p.g(jobInfo, "jobInfo");
        return Math.min(19, Math.abs(Math.min(0, jobInfo.getPriority() - 2)) + 10);
    }
}
