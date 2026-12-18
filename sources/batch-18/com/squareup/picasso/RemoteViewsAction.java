package com.squareup.picasso;

import android.app.Notification;
import android.app.NotificationManager;
import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
abstract class RemoteViewsAction extends Action<RemoteViewsTarget> {
    public Callback callback;
    public final RemoteViews remoteViews;
    private RemoteViewsTarget target;
    public final int viewId;

    public static class AppWidgetAction extends RemoteViewsAction {
        private final int[] appWidgetIds;

        public AppWidgetAction(Picasso picasso, Request request, RemoteViews remoteViews, int i, int[] iArr, int i2, int i3, String str, Object obj, int i6, Callback callback) {
            super(picasso, request, remoteViews, i, i6, i2, i3, obj, str, callback);
            this.appWidgetIds = iArr;
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        public void update() {
            AppWidgetManager.getInstance(((Action) this).picasso.context).updateAppWidget(this.appWidgetIds, this.remoteViews);
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        /* JADX INFO: renamed from: getTarget */
        public /* bridge */ /* synthetic */ Object mo2getTarget() {
            return super.mo2getTarget();
        }
    }

    public static class NotificationAction extends RemoteViewsAction {
        private final Notification notification;
        private final int notificationId;
        private final String notificationTag;

        public NotificationAction(Picasso picasso, Request request, RemoteViews remoteViews, int i, int i2, Notification notification, String str, int i3, int i6, String str2, Object obj, int i7, Callback callback) {
            super(picasso, request, remoteViews, i, i7, i3, i6, obj, str2, callback);
            this.notificationId = i2;
            this.notificationTag = str;
            this.notification = notification;
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        public void update() {
            ((NotificationManager) Utils.getService(((Action) this).picasso.context, "notification")).notify(this.notificationTag, this.notificationId, this.notification);
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        /* JADX INFO: renamed from: getTarget */
        public /* bridge */ /* synthetic */ Object mo2getTarget() {
            return super.mo2getTarget();
        }
    }

    public static class RemoteViewsTarget {
        public final RemoteViews remoteViews;
        public final int viewId;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RemoteViewsTarget remoteViewsTarget = (RemoteViewsTarget) obj;
            return this.viewId == remoteViewsTarget.viewId && this.remoteViews.equals(remoteViewsTarget.remoteViews);
        }

        public int hashCode() {
            return (this.remoteViews.hashCode() * 31) + this.viewId;
        }

        public RemoteViewsTarget(RemoteViews remoteViews, int i) {
            this.remoteViews = remoteViews;
            this.viewId = i;
        }
    }

    public RemoteViewsAction(Picasso picasso, Request request, RemoteViews remoteViews, int i, int i2, int i3, int i6, Object obj, String str, Callback callback) {
        super(picasso, null, request, i3, i6, i2, null, str, obj, false);
        this.remoteViews = remoteViews;
        this.viewId = i;
        this.callback = callback;
    }

    public abstract void update();

    public void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        this.remoteViews.setImageViewBitmap(this.viewId, bitmap);
        update();
        Callback callback = this.callback;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    public void error(Exception exc) {
        int i = ((Action) this).errorResId;
        if (i != 0) {
            setImageResource(i);
        }
        Callback callback = this.callback;
        if (callback != null) {
            callback.onError(exc);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: getTarget, reason: from bridge method before code generation */
    public RemoteViewsTarget mo2getTarget() {
        if (this.target == null) {
            this.target = new RemoteViewsTarget(this.remoteViews, this.viewId);
        }
        return this.target;
    }

    public void setImageResource(int i) {
        this.remoteViews.setImageViewResource(this.viewId, i);
        update();
    }

    public void cancel() {
        super.cancel();
        if (this.callback != null) {
            this.callback = null;
        }
    }
}
