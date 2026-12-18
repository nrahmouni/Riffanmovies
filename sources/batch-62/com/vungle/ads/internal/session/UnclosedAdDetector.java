package com.vungle.ads.internal.session;

import android.content.Context;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.FutureResult;
import com.vungle.ads.internal.model.UnclosedAd;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import di.o;
import ih.s;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import ri.h;
import wh.i;
import wh.p;
import wi.l;

/* JADX INFO: compiled from: UnclosedAdDetector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UnclosedAdDetector {
    private static final String FILENAME = "unclosed_ad";
    private final Context context;
    private final Executors executors;
    private File file;
    private final PathProvider pathProvider;
    private boolean ready;
    private final String sessionId;
    private final CopyOnWriteArrayList<UnclosedAd> unclosedAdList;
    public static final Companion Companion = new Companion(null);
    private static final wi.a json = l.b(null, new vh.l<wi.c, s>() { // from class: com.vungle.ads.internal.session.UnclosedAdDetector$Companion$json$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((wi.c) obj);
            return s.a;
        }

        public final void invoke(wi.c cVar) {
            p.g(cVar, "$this$Json");
            cVar.f(true);
            cVar.d(true);
            cVar.e(false);
            cVar.c(true);
        }
    }, 1, null);

    /* JADX INFO: compiled from: UnclosedAdDetector.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public UnclosedAdDetector(Context context, String str, Executors executors, PathProvider pathProvider) {
        Object obj;
        boolean z;
        p.g(context, "context");
        p.g(str, "sessionId");
        p.g(executors, "executors");
        p.g(pathProvider, "pathProvider");
        this.context = context;
        this.sessionId = str;
        this.executors = executors;
        this.pathProvider = pathProvider;
        this.file = pathProvider.getUnclosedAdFile(FILENAME);
        this.unclosedAdList = new CopyOnWriteArrayList<>();
        if (this.file.exists()) {
            z = true;
        } else {
            try {
                Result.a aVar = Result.Companion;
                obj = Result.constructor-impl(Boolean.valueOf(this.file.createNewFile()));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                Logger.Companion.e("UnclosedAdDetector", "Fail to create unclosed ad file: " + th2.getMessage());
            }
            z = Result.isSuccess-impl(obj);
        }
        this.ready = z;
    }

    private final /* synthetic */ <T> T decodeJson(String str) {
        wi.a aVar = json;
        yi.c cVarA = aVar.a();
        p.m(6, "T");
        ri.b bVarB = h.b(cVarA, null);
        p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return (T) aVar.b(bVarB, str);
    }

    private final List<UnclosedAd> readUnclosedAdFromFile() {
        return !this.ready ? jh.s.h() : (List) new FutureResult(this.executors.getIoExecutor().submit(new c(this))).get(1000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: readUnclosedAdFromFile$lambda-4, reason: not valid java name */
    public static final List m15readUnclosedAdFromFile$lambda4(UnclosedAdDetector unclosedAdDetector) {
        p.g(unclosedAdDetector, "this$0");
        try {
            String string = FileUtility.INSTANCE.readString(unclosedAdDetector.file);
            if (string == null || string.length() == 0) {
                return new ArrayList();
            }
            wi.a aVar = json;
            ri.b bVarB = h.b(aVar.a(), wh.s.l(List.class, o.c.a(wh.s.k(UnclosedAd.class))));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return (List) aVar.b(bVarB, string);
        } catch (Exception e3) {
            Logger.Companion.e("UnclosedAdDetector", "Fail to read unclosed ad file " + e3.getMessage());
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: retrieveUnclosedAd$lambda-3, reason: not valid java name */
    public static final void m16retrieveUnclosedAd$lambda3(UnclosedAdDetector unclosedAdDetector) {
        p.g(unclosedAdDetector, "this$0");
        try {
            FileUtility.deleteAndLogIfFailed(unclosedAdDetector.file);
        } catch (Exception e3) {
            Logger.Companion.e("UnclosedAdDetector", "Fail to delete file " + e3.getMessage());
        }
    }

    private final void writeUnclosedAdToFile(List<UnclosedAd> list) {
        if (this.ready) {
            try {
                wi.a aVar = json;
                ri.b bVarB = h.b(aVar.a(), wh.s.l(List.class, o.c.a(wh.s.k(UnclosedAd.class))));
                p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                this.executors.getIoExecutor().execute(new b(this, aVar.c(bVarB, list)));
            } catch (Throwable th) {
                Logger.Companion.e("UnclosedAdDetector", "Fail to write unclosed ad file " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: writeUnclosedAdToFile$lambda-5, reason: not valid java name */
    public static final void m17writeUnclosedAdToFile$lambda5(UnclosedAdDetector unclosedAdDetector, String str) {
        p.g(unclosedAdDetector, "this$0");
        p.g(str, "$jsonContent");
        FileUtility.INSTANCE.writeString(unclosedAdDetector.file, str);
    }

    public final void addUnclosedAd(UnclosedAd unclosedAd) {
        p.g(unclosedAd, "ad");
        if (this.ready) {
            unclosedAd.setSessionId(this.sessionId);
            this.unclosedAdList.add(unclosedAd);
            writeUnclosedAdToFile(this.unclosedAdList);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final Executors getExecutors() {
        return this.executors;
    }

    public final PathProvider getPathProvider() {
        return this.pathProvider;
    }

    public final void removeUnclosedAd(UnclosedAd unclosedAd) {
        p.g(unclosedAd, "ad");
        if (this.ready && this.unclosedAdList.contains(unclosedAd)) {
            this.unclosedAdList.remove(unclosedAd);
            writeUnclosedAdToFile(this.unclosedAdList);
        }
    }

    public final List<UnclosedAd> retrieveUnclosedAd() {
        ArrayList arrayList = new ArrayList();
        if (!this.ready) {
            return arrayList;
        }
        List<UnclosedAd> unclosedAdFromFile = readUnclosedAdFromFile();
        if (unclosedAdFromFile != null) {
            arrayList.addAll(unclosedAdFromFile);
        }
        this.executors.getIoExecutor().execute(new a(this));
        return arrayList;
    }
}
