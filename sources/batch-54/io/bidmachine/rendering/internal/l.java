package io.bidmachine.rendering.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.CalendarContract;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import io.bidmachine.iab.mraid.MraidCalendarEvent;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Executable;
import io.bidmachine.util.Utils;
import io.bidmachine.util.appintents.IntentUtils;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l {
    public static final a b = new a(null);
    private final ExecutorService a;

    public l() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        wh.p.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.a = executorServiceNewSingleThreadExecutor;
    }

    private final Intent a(MraidCalendarEvent mraidCalendarEvent) {
        int i;
        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("title", mraidCalendarEvent.getDescription()).putExtra("beginTime", mraidCalendarEvent.getStart().getTime());
        wh.p.f(intentPutExtra, "Intent(Intent.ACTION_INS…CalendarEvent.start.time)");
        Date end = mraidCalendarEvent.getEnd();
        if (end != null) {
            intentPutExtra.putExtra("endTime", end.getTime());
        }
        String summary = mraidCalendarEvent.getSummary();
        if (summary != null) {
            intentPutExtra.putExtra("description", summary);
        }
        String location = mraidCalendarEvent.getLocation();
        if (location != null) {
            intentPutExtra.putExtra("eventLocation", location);
        }
        String status = mraidCalendarEvent.getStatus();
        int i2 = 2;
        if (status != null) {
            if (wh.p.b(status, "confirmed")) {
                i = 1;
            } else {
                i = wh.p.b(status, "cancelled") ? 2 : 0;
            }
            intentPutExtra.putExtra("eventStatus", i);
        }
        String transparency = mraidCalendarEvent.getTransparency();
        if (transparency != null) {
            if (wh.p.b(transparency, "transparent")) {
                i2 = 1;
            } else if (wh.p.b(transparency, "opaque")) {
                i2 = 0;
            }
            intentPutExtra.putExtra("availability", i2);
        }
        String recurrence = mraidCalendarEvent.getRecurrence();
        if (recurrence != null) {
            intentPutExtra.putExtra("rrule", recurrence);
        }
        return intentPutExtra;
    }

    private final void b(Context context, Uri uri, Executable executable) {
        this.a.execute(new sf.c(this, context.getApplicationContext(), uri, executable));
    }

    private final void c(Context context, Uri uri, Executable executable) {
        IntentUtils.findEndpointAndOpenUrl(context, uri.toString(), executable);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, "io.bidmachine");
        p0.startActivity(p2);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    private final Intent a(Intent intent) {
        Intent flags = Intent.createChooser(intent, "").setFlags(268435456);
        wh.p.f(flags, "createChooser(intent, \"\"…t.FLAG_ACTIVITY_NEW_TASK)");
        return flags;
    }

    private final void b(Context context, MraidCalendarEvent mraidCalendarEvent, Executable executable) {
        a(context, a(a(mraidCalendarEvent)), executable);
    }

    public final void a(Context context, Uri uri, Executable executable) {
        Boolean boolValueOf;
        wh.p.g(context, "context");
        if (uri == null) {
            o.a("IntentLauncher", "launch - Uri is null", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
        } else {
            if (Utils.isHttpUri(uri)) {
                b(context, uri, executable);
                return;
            }
            if (uri.getScheme() != null) {
                boolValueOf = Boolean.valueOf(IntentUtils.openUrl(context, uri.toString()));
            } else {
                o.a("IntentLauncher", "launch - Invalid uri: %s", uri);
                boolValueOf = Boolean.FALSE;
            }
            UiUtils.onUiThreadWithArgSafely(boolValueOf, executable);
        }
    }

    public final void a(Context context, MraidCalendarEvent mraidCalendarEvent, Executable executable) {
        wh.p.g(context, "context");
        wh.p.g(mraidCalendarEvent, "mraidCalendarEvent");
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "applicationContext");
        b(applicationContext, mraidCalendarEvent, executable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(l lVar, Context context, Uri uri, Executable executable) {
        wh.p.g(lVar, "this$0");
        wh.p.g(uri, "$uri");
        wh.p.f(context, "applicationContext");
        lVar.c(context, uri, executable);
    }

    private final void a(Context context, Intent intent, Executable executable) {
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            UiUtils.onUiThreadWithArgSafely(Boolean.TRUE, executable);
        } catch (Exception e) {
            o.b(e);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
        }
    }
}
