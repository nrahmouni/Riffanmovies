package com.facebook.appevents;

import android.content.Context;
import android.util.Log;
import com.facebook.internal.j0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: compiled from: AppEventDiskStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final d a = new d();
    public static final String b = d.class.getName();

    /* JADX INFO: compiled from: AppEventDiskStore.kt */
    public static final class a extends ObjectInputStream {
        public static final C0005a a = new C0005a(null);

        /* JADX INFO: renamed from: com.facebook.appevents.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppEventDiskStore.kt */
        public static final class C0005a {
            public C0005a() {
            }

            public /* synthetic */ C0005a(wh.i iVar) {
                this();
            }
        }

        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass classDescriptor = super.readClassDescriptor();
            if (wh.p.b(classDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                classDescriptor = ObjectStreamClass.lookup(AccessTokenAppIdPair.SerializationProxyV1.class);
            } else if (wh.p.b(classDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                classDescriptor = ObjectStreamClass.lookup(AppEvent.SerializationProxyV2.class);
            }
            wh.p.f(classDescriptor, "resultClassDescriptor");
            return classDescriptor;
        }
    }

    public static final synchronized PersistedEvents a() {
        PersistedEvents persistedEvents;
        Throwable th;
        Exception e;
        a aVar;
        Exception e2;
        String str;
        String str2;
        w1.g.b();
        Context contextL = o1.t.l();
        persistedEvents = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = contextL.openFileInput("AppEventsLogger.persistedevents");
                wh.p.f(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                aVar = new a(new BufferedInputStream(fileInputStreamOpenFileInput));
                try {
                    Object object = aVar.readObject();
                    if (object == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                    }
                    PersistedEvents persistedEvents2 = (PersistedEvents) object;
                    j0.j(aVar);
                    try {
                        contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e3) {
                        Log.w(b, "Got unexpected exception when removing events file: ", e3);
                    }
                    persistedEvents = persistedEvents2;
                    if (persistedEvents == null) {
                        persistedEvents = new PersistedEvents();
                    }
                } catch (FileNotFoundException unused) {
                    j0.j(aVar);
                    try {
                        contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e4) {
                        e2 = e4;
                        str = b;
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e2);
                    }
                } catch (Exception e5) {
                    e = e5;
                    Log.w(b, "Got unexpected exception while reading events: ", e);
                    j0.j(aVar);
                    try {
                        contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e6) {
                        e2 = e6;
                        str = b;
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                j0.j(null);
                try {
                    contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e7) {
                    Log.w(b, "Got unexpected exception when removing events file: ", e7);
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            aVar = null;
        } catch (Exception e8) {
            e = e8;
            aVar = null;
        } catch (Throwable th3) {
            th = th3;
            j0.j(null);
            try {
                contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            } catch (Exception e9) {
                Log.w(b, "Got unexpected exception when removing events file: ", e9);
            }
            throw th;
        }
        return persistedEvents;
    }

    public static final void b(PersistedEvents persistedEvents) {
        Throwable th;
        Context contextL = o1.t.l();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextL.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(persistedEvents);
                j0.j(objectOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream = objectOutputStream2;
                try {
                    Log.w(b, "Got unexpected exception while persisting events: ", th);
                    try {
                        contextL.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                } finally {
                    j0.j(objectOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
