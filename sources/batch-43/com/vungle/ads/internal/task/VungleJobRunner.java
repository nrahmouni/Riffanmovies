package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.util.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VungleJobRunner.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class VungleJobRunner implements JobRunner {
    private final JobCreator creator;
    private final Executor executor;
    private long nextCheck;
    private final List<PendingJob> pendingJobs;
    private final Runnable pendingRunnable;
    private final ThreadPriorityHelper threadPriorityHelper;
    public static final Companion Companion = new Companion(null);
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final String TAG = VungleJobRunner.class.getSimpleName();

    /* JADX INFO: compiled from: VungleJobRunner.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: VungleJobRunner.kt */
    public static final class PendingJob {
        private JobInfo info;
        private final long uptimeMillis;

        public final JobInfo getInfo() {
            return this.info;
        }

        public final long getUptimeMillis() {
            return this.uptimeMillis;
        }

        public final void setInfo(JobInfo jobInfo) {
            this.info = jobInfo;
        }

        public PendingJob(long j, JobInfo jobInfo) {
            this.uptimeMillis = j;
            this.info = jobInfo;
        }
    }

    /* JADX INFO: compiled from: VungleJobRunner.kt */
    public static final class PendingRunnable implements Runnable {
        private WeakReference<VungleJobRunner> runner;

        public PendingRunnable(WeakReference<VungleJobRunner> weakReference) {
            p.g(weakReference, "runner");
            this.runner = weakReference;
        }

        public final WeakReference<VungleJobRunner> getRunner() {
            return this.runner;
        }

        @Override // java.lang.Runnable
        public void run() {
            VungleJobRunner vungleJobRunner = this.runner.get();
            if (vungleJobRunner != null) {
                vungleJobRunner.executePendingJobs();
            }
        }

        public final void setRunner(WeakReference<VungleJobRunner> weakReference) {
            p.g(weakReference, "<set-?>");
            this.runner = weakReference;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void executePendingJobs() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jMin = Long.MAX_VALUE;
        for (PendingJob pendingJob : this.pendingJobs) {
            if (jUptimeMillis >= pendingJob.getUptimeMillis()) {
                this.pendingJobs.remove(pendingJob);
                JobInfo info = pendingJob.getInfo();
                if (info != null) {
                    this.executor.execute(new JobRunnable(info, this.creator, this, this.threadPriorityHelper));
                }
            } else {
                jMin = Math.min(jMin, pendingJob.getUptimeMillis());
            }
        }
        if (jMin != Long.MAX_VALUE && jMin != this.nextCheck) {
            Handler handler2 = handler;
            handler2.removeCallbacks(this.pendingRunnable);
            handler2.postAtTime(this.pendingRunnable, TAG, jMin);
        }
        this.nextCheck = jMin;
    }

    public synchronized void cancelPendingJob(String str) {
        p.g(str, "tag");
        ArrayList arrayList = new ArrayList();
        for (PendingJob pendingJob : this.pendingJobs) {
            JobInfo info = pendingJob.getInfo();
            if (p.b(info != null ? info.getJobTag() : null, str)) {
                arrayList.add(pendingJob);
            }
        }
        this.pendingJobs.removeAll(arrayList);
    }

    public synchronized void execute(JobInfo jobInfo) {
        p.g(jobInfo, "jobInfo");
        JobInfo jobInfoCopy = jobInfo.copy();
        if (jobInfoCopy != null) {
            String jobTag = jobInfoCopy.getJobTag();
            long delay = jobInfoCopy.getDelay();
            jobInfoCopy.setDelay(0L);
            if (jobInfoCopy.getUpdateCurrent()) {
                for (PendingJob pendingJob : this.pendingJobs) {
                    JobInfo info = pendingJob.getInfo();
                    if (p.b(info != null ? info.getJobTag() : null, jobTag)) {
                        Logger.Companion companion = Logger.Companion;
                        String str = TAG;
                        p.f(str, "TAG");
                        companion.d(str, "replacing pending job with new " + jobTag);
                        this.pendingJobs.remove(pendingJob);
                    }
                }
            }
            this.pendingJobs.add(new PendingJob(SystemClock.uptimeMillis() + delay, jobInfoCopy));
            executePendingJobs();
        }
    }

    public VungleJobRunner(JobCreator jobCreator, Executor executor, ThreadPriorityHelper threadPriorityHelper) {
        p.g(jobCreator, "creator");
        p.g(executor, "executor");
        this.creator = jobCreator;
        this.executor = executor;
        this.threadPriorityHelper = threadPriorityHelper;
        this.nextCheck = Long.MAX_VALUE;
        this.pendingJobs = new CopyOnWriteArrayList();
        this.pendingRunnable = new PendingRunnable(new WeakReference(this));
    }

    @VisibleForTesting
    public final int getPendingJobSize$vungle_ads_release() {
        return this.pendingJobs.size();
    }
}
