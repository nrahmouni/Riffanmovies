package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import vh.a;
import wh.n;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: TaskLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class TaskLoggerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName$okhttp());
        sb.append(' ');
        v vVar = v.a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        p.f(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(Task task, TaskQueue taskQueue, a<? extends T> aVar) {
        long jNanoTime;
        p.g(task, "task");
        p.g(taskQueue, "queue");
        p.g(aVar, "block");
        boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = taskQueue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T t = (T) aVar.invoke();
            n.b(1);
            if (zIsLoggable) {
                String strP = p.p("finished run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
            }
            return t;
        } finally {
            n.b(1);
            if (zIsLoggable) {
                log(task, taskQueue, p.p("failed a run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            n.a(1);
        }
    }

    public static final void taskLog(Task task, TaskQueue taskQueue, a<String> aVar) {
        p.g(task, "task");
        p.g(taskQueue, "queue");
        p.g(aVar, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, (String) aVar.invoke());
        }
    }

    public static final String formatDuration(long j4) {
        String str;
        if (j4 <= -999500000) {
            str = ((j4 - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j4 <= -999500) {
            str = ((j4 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j4 <= 0) {
            str = ((j4 - ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j4 < 999500) {
            str = ((j4 + ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j4 < 999500000) {
            str = ((j4 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j4 + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        v vVar = v.a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        p.f(str2, "format(format, *args)");
        return str2;
    }
}
