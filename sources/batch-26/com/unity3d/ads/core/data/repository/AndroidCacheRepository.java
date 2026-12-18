package com.unity3d.ads.core.data.repository;

import android.content.Context;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import fi.b0;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hi.i0;
import hi.j0;
import hi.z1;
import ih.s;
import java.io.File;
import java.util.Iterator;
import ki.b;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import org.json.JSONArray;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: AndroidCacheRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AndroidCacheRepository implements CacheRepository {
    private final File cacheDir;
    private final CleanupDirectory cleanupDirectory;
    private final Context context;
    private final CreateFile createFile;
    private final DownloadPriorityQueue downloadPriorityQueue;
    private final GetCacheDirectory getCacheDirectory;
    private final CacheDataSource localCacheDataSource;
    private final CacheDataSource remoteCacheDataSource;
    private final i0 scope;
    private final SessionRepository sessionRepository;
    private final File webviewCacheDir;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidCacheRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository", f = "AndroidCacheRepository.kt", l = {100}, m = "doesFileExist")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheRepository.this.doesFileExist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidCacheRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2", f = "AndroidCacheRepository.kt", l = {70, 77, 89}, m = "invokeSuspend")
    public static final class C00172 extends SuspendLambda implements p<i0, c<? super CacheResult>, Object> {
        public final /* synthetic */ File $cacheDirectory;
        public final /* synthetic */ int $priority;
        public final /* synthetic */ String $url;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00172(String str, File file, int i, c<? super C00172> cVar) {
            super(2, cVar);
            this.$url = str;
            this.$cacheDirectory = file;
            this.$priority = i;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidCacheRepository.this.new C00172(this.$url, this.$cacheDirectory, this.$priority, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super CacheResult> cVar) {
            return ((C00172) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidCacheRepository.kt */
        @d(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1", f = "AndroidCacheRepository.kt", l = {79, 85}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements l<c<? super s>, Object> {
            public final /* synthetic */ File $cacheDirectory;
            public final /* synthetic */ h<CacheResult> $fileResult;
            public final /* synthetic */ String $filename;
            public final /* synthetic */ int $priority;
            public final /* synthetic */ String $url;
            public int label;
            public final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i, h<CacheResult> hVar, c<? super AnonymousClass1> cVar) {
                super(1, cVar);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$priority = i;
                this.$fileResult = hVar;
            }

            public final c<s> create(c<?> cVar) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$priority, this.$fileResult, cVar);
            }

            public final Object invoke(c<? super s> cVar) {
                return ((AnonymousClass1) create(cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object value;
                CacheResult cacheResult;
                h<CacheResult> hVar;
                Object value2;
                Object objF = a.f();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        kotlin.c.b(obj);
                    }
                    cacheResult = (CacheResult) obj;
                    hVar = this.$fileResult;
                    do {
                        value2 = hVar.getValue();
                    } while (!hVar.a(value2, cacheResult));
                    return s.a;
                }
                kotlin.c.b(obj);
                CacheDataSource cacheDataSource = this.this$0.localCacheDataSource;
                File file = this.$cacheDirectory;
                String str = this.$filename;
                String str2 = this.$url;
                Integer numC = oh.a.c(this.$priority);
                this.label = 1;
                obj = cacheDataSource.getFile(file, str, str2, numC, this);
                if (obj == objF) {
                    return objF;
                }
                CacheResult cacheResult2 = (CacheResult) obj;
                if (!(cacheResult2 instanceof CacheResult.Success)) {
                    CacheDataSource cacheDataSource2 = this.this$0.remoteCacheDataSource;
                    File file2 = this.$cacheDirectory;
                    String str3 = this.$filename;
                    String str4 = this.$url;
                    Integer numC2 = oh.a.c(this.$priority);
                    this.label = 2;
                    obj = cacheDataSource2.getFile(file2, str3, str4, numC2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    cacheResult = (CacheResult) obj;
                    hVar = this.$fileResult;
                    do {
                        value2 = hVar.getValue();
                    } while (!hVar.a(value2, cacheResult));
                    return s.a;
                }
                h<CacheResult> hVar2 = this.$fileResult;
                do {
                    value = hVar2.getValue();
                } while (!hVar2.a(value, cacheResult2));
                return s.a;
            }
        }

        /* JADX WARN: Code duplicated, block: B:24:0x009f */
        /* JADX WARN: Code duplicated, block: B:26:? */
        public final Object invokeSuspend(Object obj) {
            Object file;
            String str;
            h hVarA;
            Object objR;
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    String str2 = (String) this.L$0;
                    kotlin.c.b(obj);
                    str = str2;
                    file = obj;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj);
                        return obj;
                    }
                    hVarA = (h) this.L$0;
                    kotlin.c.b(obj);
                }
                b bVarQ = ki.d.q(hVarA);
                this.L$0 = null;
                this.label = 3;
                objR = ki.d.r(bVarQ, this);
                if (objR == objF) {
                    return objF;
                }
                return objR;
            }
            kotlin.c.b(obj);
            String filename = AndroidCacheRepository.this.getFilename(this.$url);
            CacheDataSource cacheDataSource = AndroidCacheRepository.this.localCacheDataSource;
            File file2 = this.$cacheDirectory;
            String str3 = this.$url;
            Integer numC = oh.a.c(this.$priority);
            this.L$0 = filename;
            this.label = 1;
            file = cacheDataSource.getFile(file2, filename, str3, numC, this);
            if (file == objF) {
                return objF;
            }
            str = filename;
            CacheResult cacheResult = (CacheResult) file;
            if (cacheResult instanceof CacheResult.Success) {
                return cacheResult;
            }
            hVarA = r.a(null);
            DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
            int i2 = this.$priority;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, str, this.$url, i2, hVarA, null);
            this.L$0 = hVarA;
            this.label = 2;
            if (downloadPriorityQueue.invoke(i2, anonymousClass1, this) == objF) {
                return objF;
            }
            b bVarQ2 = ki.d.q(hVarA);
            this.L$0 = null;
            this.label = 3;
            objR = ki.d.r(bVarQ2, this);
            if (objR == objF) {
                return objF;
            }
            return objR;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidCacheRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2", f = "AndroidCacheRepository.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidCacheRepository.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                int i = 0;
                if (!AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
                    File[] fileArrListFiles = AndroidCacheRepository.this.cacheDir.listFiles();
                    if (fileArrListFiles == null) {
                        return null;
                    }
                    int length = fileArrListFiles.length;
                    while (i < length) {
                        fileArrListFiles[i].delete();
                        i++;
                    }
                    return s.a;
                }
                NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration();
                AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.cacheDir, cachedAssetsConfiguration.getMaxCachedAssetSizeMb(), cachedAssetsConfiguration.getMaxCachedAssetAgeMs());
                if (!AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedWebviewFilesConfiguration()) {
                    File[] fileArrListFiles2 = AndroidCacheRepository.this.webviewCacheDir.listFiles();
                    if (fileArrListFiles2 == null) {
                        return null;
                    }
                    int length2 = fileArrListFiles2.length;
                    while (i < length2) {
                        fileArrListFiles2[i].delete();
                        i++;
                    }
                    return s.a;
                }
                NativeConfigurationOuterClass.CachedAssetsConfiguration cachedWebviewFilesConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedWebviewFilesConfiguration();
                AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.webviewCacheDir, cachedWebviewFilesConfiguration.getMaxCachedAssetSizeMb(), cachedWebviewFilesConfiguration.getMaxCachedAssetAgeMs());
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidCacheRepository.kt */
    @d(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2", f = "AndroidCacheRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00162 extends SuspendLambda implements p<i0, c<? super Long>, Object> {
        public int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidCacheRepository.kt */
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<File, Boolean> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, File.class, "isFile", "isFile()Z", 0);
            }

            public final Boolean invoke(File file) {
                wh.p.g(file, "p0");
                return Boolean.valueOf(file.isFile());
            }
        }

        public C00162(c<? super C00162> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidCacheRepository.this.new C00162(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super Long> cVar) {
            return ((C00162) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                long length = 0;
                Iterator it = SequencesKt___SequencesKt.p(th.h.q(AndroidCacheRepository.this.cacheDir, null, 1, null), AnonymousClass1.INSTANCE).iterator();
                while (it.hasNext()) {
                    length += ((File) it.next()).length();
                }
                return oh.a.d(length);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public AndroidCacheRepository(CoroutineDispatcher coroutineDispatcher, GetCacheDirectory getCacheDirectory, CacheDataSource cacheDataSource, CacheDataSource cacheDataSource2, Context context, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, DownloadPriorityQueue downloadPriorityQueue, CreateFile createFile) {
        wh.p.g(coroutineDispatcher, "ioDispatcher");
        wh.p.g(getCacheDirectory, "getCacheDirectory");
        wh.p.g(cacheDataSource, "localCacheDataSource");
        wh.p.g(cacheDataSource2, "remoteCacheDataSource");
        wh.p.g(context, "context");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(cleanupDirectory, "cleanupDirectory");
        wh.p.g(downloadPriorityQueue, "downloadPriorityQueue");
        wh.p.g(createFile, "createFile");
        this.getCacheDirectory = getCacheDirectory;
        this.localCacheDataSource = cacheDataSource;
        this.remoteCacheDataSource = cacheDataSource2;
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.downloadPriorityQueue = downloadPriorityQueue;
        this.createFile = createFile;
        this.scope = j0.h(j0.h(j0.a(coroutineDispatcher), new kotlinx.coroutines.b("CacheRepository")), z1.a);
        this.cacheDir = initCacheDir("UnityAdsCache");
        this.webviewCacheDir = initCacheDir("webview_cache");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, JSONArray jSONArray, int i, c<? super CacheResult> cVar) {
        return hi.h.g(this.scope.getCoroutineContext(), new C00172(str, file, i, null), cVar);
    }

    private final File initCacheDir(String str) {
        GetCacheDirectory getCacheDirectory = this.getCacheDirectory;
        File cacheDir = this.context.getCacheDir();
        wh.p.f(cacheDir, "context.cacheDir");
        File fileInvoke = getCacheDirectory.invoke(cacheDir, str);
        fileInvoke.mkdirs();
        return fileInvoke;
    }

    public Object clearCache(c<? super s> cVar) {
        return hi.h.g(this.scope.getCoroutineContext(), new AnonymousClass2(null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object doesFileExist(String str, c<? super Boolean> cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objRetrieveFile = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(objRetrieveFile);
            anonymousClass1.label = 1;
            objRetrieveFile = retrieveFile(str, anonymousClass1);
            if (objRetrieveFile == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(objRetrieveFile);
        }
        return oh.a.a(objRetrieveFile instanceof CacheResult.Success);
    }

    public Object getCacheSize(c<? super Long> cVar) {
        return hi.h.g(this.scope.getCoroutineContext(), new C00162(null), cVar);
    }

    public Object getFile(String str, JSONArray jSONArray, int i, c<? super CacheResult> cVar) {
        return getFileInternal(this.cacheDir, str, jSONArray, i, cVar);
    }

    public final String getFilename(String str) {
        wh.p.g(str, VideoLookHistoryEntry.URL);
        return StringExtensionsKt.getSHA256Hash(str) + '.' + b0.W0(str, '.', null, 2, null);
    }

    public Object getWebviewFile(String str, String str2, c<? super CacheResult> cVar) {
        File fileInvoke = this.createFile.invoke(this.webviewCacheDir, str2);
        fileInvoke.mkdirs();
        return getFileInternal(fileInvoke, str, null, 0, cVar);
    }

    public boolean removeFile(CachedFile cachedFile) {
        wh.p.g(cachedFile, "cachedFile");
        File file = cachedFile.getFile();
        if (file != null) {
            if (!file.exists()) {
                file = null;
            }
            if (file != null) {
                return file.delete();
            }
        }
        return false;
    }

    public Object retrieveFile(String str, c<? super CacheResult> cVar) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, this.cacheDir, str, null, null, cVar, 12, null);
    }
}
