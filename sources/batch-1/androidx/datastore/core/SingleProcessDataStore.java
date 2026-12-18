package androidx.datastore.core;

import androidx.annotation.GuardedBy;
import androidx.core.app.NotificationCompat;
import androidx.datastore.core.handlers.NoOpCorruptionHandler;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.u0;
import hi.w;
import hi.y;
import ih.s;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import jh.b0;
import ki.b;
import ki.h;
import ki.r;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;
import mh.c;
import vh.a;
import vh.l;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: SingleProcessDataStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SingleProcessDataStore<T> implements DataStore<T> {
    public static final Companion Companion = new Companion(null);

    @GuardedBy("activeFilesLock")
    private static final Set<String> activeFiles = new LinkedHashSet();
    private static final Object activeFilesLock = new Object();
    private final String SCRATCH_SUFFIX;
    private final SimpleActor<Message<T>> actor;
    private final CorruptionHandler<T> corruptionHandler;
    private final b<T> data;
    private final h<State<T>> downstreamFlow;
    private final ih.h file$delegate;
    private List<? extends p<? super InitializerApi<T>, ? super c<? super s>, ? extends Object>> initTasks;
    private final a<File> produceFile;
    private final i0 scope;
    private final Serializer<T> serializer;

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    public static abstract class Message<T> {

        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        public static final class Read<T> extends Message<T> {
            private final State<T> lastState;

            public Read(State<T> state) {
                super(null);
                this.lastState = state;
            }

            @Override // androidx.datastore.core.SingleProcessDataStore.Message
            public State<T> getLastState() {
                return this.lastState;
            }
        }

        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        public static final class Update<T> extends Message<T> {
            private final w<T> ack;
            private final d callerContext;
            private final State<T> lastState;
            private final p<T, c<? super T>, Object> transform;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Update(p<? super T, ? super c<? super T>, ? extends Object> pVar, w<T> wVar, State<T> state, d dVar) {
                super(null);
                wh.p.g(pVar, "transform");
                wh.p.g(wVar, "ack");
                wh.p.g(dVar, "callerContext");
                this.transform = pVar;
                this.ack = wVar;
                this.lastState = state;
                this.callerContext = dVar;
            }

            public final w<T> getAck() {
                return this.ack;
            }

            public final d getCallerContext() {
                return this.callerContext;
            }

            @Override // androidx.datastore.core.SingleProcessDataStore.Message
            public State<T> getLastState() {
                return this.lastState;
            }

            public final p<T, c<? super T>, Object> getTransform() {
                return this.transform;
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(i iVar) {
            this();
        }

        public abstract State<T> getLastState();
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    public static final class UncloseableOutputStream extends OutputStream {
        private final FileOutputStream fileOutputStream;

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.fileOutputStream.write(i);
        }

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            wh.p.g(fileOutputStream, "fileOutputStream");
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        public final FileOutputStream getFileOutputStream() {
            return this.fileOutputStream;
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            wh.p.g(bArr, "b");
            this.fileOutputStream.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            wh.p.g(bArr, "bytes");
            this.fileOutputStream.write(bArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$handleUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {276, 281, 284}, m = "handleUpdate")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SingleProcessDataStore<T> singleProcessDataStore, c<? super AnonymousClass1> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.handleUpdate(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$readAndInit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {322, 348, 505}, m = "readAndInit")
    public static final class C00251 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00251(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00251> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readAndInit(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {302}, m = "readAndInitOrPropagateAndThrowFailure")
    public static final class C00261 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00261(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00261> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readAndInitOrPropagateAndThrowFailure(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$readAndInitOrPropagateFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {311}, m = "readAndInitOrPropagateFailure")
    public static final class C00271 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00271(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00271> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readAndInitOrPropagateFailure(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$readData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {381}, m = "readData")
    public static final class C00281 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00281(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00281> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readData(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$readDataOrHandleCorruption$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {359, 362, 365}, m = "readDataOrHandleCorruption")
    public static final class C00291 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00291(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00291> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.readDataOrHandleCorruption(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SingleProcessDataStore$transformAndWrite$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @oh.d(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {402, 410}, m = "transformAndWrite")
    public static final class C00301 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SingleProcessDataStore<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00301(SingleProcessDataStore<T> singleProcessDataStore, c<? super C00301> cVar) {
            super(cVar);
            this.this$0 = singleProcessDataStore;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.transformAndWrite(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SingleProcessDataStore(a<? extends File> aVar, Serializer<T> serializer, List<? extends p<? super InitializerApi<T>, ? super c<? super s>, ? extends Object>> list, CorruptionHandler<T> corruptionHandler, i0 i0Var) {
        wh.p.g(aVar, "produceFile");
        wh.p.g(serializer, "serializer");
        wh.p.g(list, "initTasksList");
        wh.p.g(corruptionHandler, "corruptionHandler");
        wh.p.g(i0Var, "scope");
        this.produceFile = aVar;
        this.serializer = serializer;
        this.corruptionHandler = corruptionHandler;
        this.scope = i0Var;
        this.data = ki.d.t(new SingleProcessDataStore$data$1(this, null));
        this.SCRATCH_SUFFIX = ".tmp";
        this.file$delegate = kotlin.b.b(new a<File>(this) { // from class: androidx.datastore.core.SingleProcessDataStore$file$2
            public final /* synthetic */ SingleProcessDataStore<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final File m23invoke() {
                File file = (File) ((SingleProcessDataStore) this.this$0).produceFile.invoke();
                String absolutePath = file.getAbsolutePath();
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.Companion;
                synchronized (companion.getActiveFilesLock$datastore_core()) {
                    if (!(!companion.getActiveFiles$datastore_core().contains(absolutePath))) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    Set<String> activeFiles$datastore_core = companion.getActiveFiles$datastore_core();
                    wh.p.f(absolutePath, "it");
                    activeFiles$datastore_core.add(absolutePath);
                }
                return file;
            }
        });
        this.downstreamFlow = r.a(UnInitialized.INSTANCE);
        this.initTasks = b0.B0(list);
        this.actor = new SimpleActor<>(i0Var, new l<Throwable, s>(this) { // from class: androidx.datastore.core.SingleProcessDataStore$actor$1
            public final /* synthetic */ SingleProcessDataStore<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    ((SingleProcessDataStore) this.this$0).downstreamFlow.setValue(new Final(th));
                }
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.Companion;
                Object activeFilesLock$datastore_core = companion.getActiveFilesLock$datastore_core();
                SingleProcessDataStore<T> singleProcessDataStore = this.this$0;
                synchronized (activeFilesLock$datastore_core) {
                    companion.getActiveFiles$datastore_core().remove(singleProcessDataStore.getFile().getAbsolutePath());
                    s sVar = s.a;
                }
            }
        }, new p<Message<T>, Throwable, s>() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((SingleProcessDataStore.Message) obj, (Throwable) obj2);
                return s.a;
            }

            public final void invoke(SingleProcessDataStore.Message<T> message, Throwable th) {
                wh.p.g(message, NotificationCompat.CATEGORY_MESSAGE);
                if (message instanceof SingleProcessDataStore.Message.Update) {
                    w<T> ack = ((SingleProcessDataStore.Message.Update) message).getAck();
                    if (th == null) {
                        th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                    }
                    ack.i(th);
                }
            }
        }, new SingleProcessDataStore$actor$3(this, null));
    }

    private static /* synthetic */ void getDownstreamFlow$annotations() {
    }

    public Object updateData(p<? super T, ? super c<? super T>, ? extends Object> pVar, c<? super T> cVar) {
        w wVarB = y.b(null, 1, null);
        this.actor.offer(new Message.Update(pVar, wVarB, (State) this.downstreamFlow.getValue(), cVar.getContext()));
        return wVarB.q(cVar);
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Set<String> getActiveFiles$datastore_core() {
            return SingleProcessDataStore.activeFiles;
        }

        public final Object getActiveFilesLock$datastore_core() {
            return SingleProcessDataStore.activeFilesLock;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getFile() {
        return (File) this.file$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleRead(Message.Read<T> read, c<? super s> cVar) {
        State<T> state = (State) this.downstreamFlow.getValue();
        if (!(state instanceof Data)) {
            if (state instanceof ReadException) {
                if (state == read.getLastState()) {
                    Object andInitOrPropagateFailure = readAndInitOrPropagateFailure(cVar);
                    return andInitOrPropagateFailure == nh.a.f() ? andInitOrPropagateFailure : s.a;
                }
            } else {
                if (wh.p.b(state, UnInitialized.INSTANCE)) {
                    Object andInitOrPropagateFailure2 = readAndInitOrPropagateFailure(cVar);
                    return andInitOrPropagateFailure2 == nh.a.f() ? andInitOrPropagateFailure2 : s.a;
                }
                if (state instanceof Final) {
                    throw new IllegalStateException("Can't read in final state.".toString());
                }
            }
        }
        return s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.datastore.core.SingleProcessDataStore, androidx.datastore.core.SingleProcessDataStore<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update, androidx.datastore.core.SingleProcessDataStore$Message$Update<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [hi.w] */
    public final Object handleUpdate(Message.Update<T> update, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        Object obj;
        ?? r9;
        w ack;
        ?? r2;
        Object objTransformAndWrite;
        ?? r10;
        w wVar;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, cVar);
        }
        Object obj2 = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        boolean z = true;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        wVar = (w) anonymousClass1.L$0;
                    } else if (i2 == 2) {
                        w wVar2 = (w) anonymousClass1.L$2;
                        SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) anonymousClass1.L$1;
                        Message.Update update2 = (Message.Update) anonymousClass1.L$0;
                        kotlin.c.b(obj2);
                        ack = wVar2;
                        r2 = singleProcessDataStore;
                        r10 = (Message.Update<T>) update2;
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wVar = (Message.Update<T>) ((w) anonymousClass1.L$0);
                    }
                    kotlin.c.b(obj2);
                    update = wVar;
                    obj = Result.constructor-impl(obj2);
                    r9 = update;
                    y.c(r9, obj);
                    return s.a;
                }
                kotlin.c.b(obj2);
                ack = update.getAck();
                Result.a aVar = Result.Companion;
                State state = (State) this.downstreamFlow.getValue();
                if (state instanceof Data) {
                    p transform = update.getTransform();
                    d callerContext = update.getCallerContext();
                    anonymousClass1.L$0 = ack;
                    anonymousClass1.label = 1;
                    objTransformAndWrite = transformAndWrite(transform, callerContext, anonymousClass1);
                    if (objTransformAndWrite == objF) {
                        return objF;
                    }
                } else {
                    if (!(state instanceof ReadException)) {
                        z = state instanceof UnInitialized;
                    }
                    if (!z) {
                        if (state instanceof Final) {
                            throw ((Final) state).getFinalException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (state != update.getLastState()) {
                        throw ((ReadException) state).getReadException();
                    }
                    anonymousClass1.L$0 = update;
                    anonymousClass1.L$1 = this;
                    anonymousClass1.L$2 = ack;
                    anonymousClass1.label = 2;
                    if (readAndInitOrPropagateAndThrowFailure(anonymousClass1) == objF) {
                        return objF;
                    }
                    r2 = this;
                    r10 = update;
                }
                w wVar3 = ack;
                obj2 = objTransformAndWrite;
                update = wVar3;
                obj = Result.constructor-impl(obj2);
                r9 = update;
                y.c(r9, obj);
                return s.a;
                p transform2 = r10.getTransform();
                d callerContext2 = r10.getCallerContext();
                anonymousClass1.L$0 = ack;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objTransformAndWrite = r2.transformAndWrite(transform2, callerContext2, anonymousClass1);
                if (objTransformAndWrite == objF) {
                    return objF;
                }
                w wVar4 = ack;
                obj2 = objTransformAndWrite;
                update = wVar4;
                obj = Result.constructor-impl(obj2);
                r9 = update;
            } catch (Throwable th2) {
                th = th2;
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
                r9 = update;
            }
        } catch (Throwable th3) {
            th = th3;
            update = obj2;
            Result.a aVar3 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
            r9 = update;
        }
        y.c(r9, obj);
        return s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00de */
    /* JADX WARN: Code duplicated, block: B:42:0x0114 */
    /* JADX WARN: Code duplicated, block: B:43:0x0115 */
    /* JADX WARN: Code duplicated, block: B:47:0x0126 */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:60:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.datastore.core.SingleProcessDataStore, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.datastore.core.SingleProcessDataStore, androidx.datastore.core.SingleProcessDataStore<T>, java.lang.Object] */
    public final Object readAndInit(c<? super s> cVar) throws CorruptionException, FileNotFoundException {
        C00251 c00251;
        qi.a aVarB;
        Ref.ObjectRef objectRef;
        ?? r10;
        Ref.ObjectRef objectRef2;
        ?? r12;
        Ref.ObjectRef objectRef3;
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1;
        Iterator<T> it;
        qi.a aVar;
        Ref.BooleanRef booleanRef;
        qi.a aVar2;
        ?? r0;
        Ref.ObjectRef objectRef4;
        Ref.BooleanRef booleanRef2;
        p pVar;
        ?? r1;
        if (cVar instanceof C00251) {
            c00251 = (C00251) cVar;
            int i = c00251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00251.label = i - Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(this, cVar);
            }
        } else {
            c00251 = new C00251(this, cVar);
        }
        Object dataOrHandleCorruption = c00251.result;
        Object objF = nh.a.f();
        int i2 = c00251.label;
        if (i2 != 0) {
            if (i2 == 1) {
                objectRef = (Ref.ObjectRef) c00251.L$3;
                objectRef2 = (Ref.ObjectRef) c00251.L$2;
                aVarB = (qi.a) c00251.L$1;
                SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) c00251.L$0;
                kotlin.c.b(dataOrHandleCorruption);
                r10 = singleProcessDataStore;
            } else if (i2 == 2) {
                it = (Iterator) c00251.L$5;
                singleProcessDataStore$readAndInit$api$1 = (SingleProcessDataStore$readAndInit$api$1) c00251.L$4;
                booleanRef = (Ref.BooleanRef) c00251.L$3;
                objectRef3 = (Ref.ObjectRef) c00251.L$2;
                aVar = (qi.a) c00251.L$1;
                SingleProcessDataStore singleProcessDataStore2 = (SingleProcessDataStore) c00251.L$0;
                kotlin.c.b(dataOrHandleCorruption);
                r12 = singleProcessDataStore2;
                while (it.hasNext()) {
                    pVar = (p) it.next();
                    c00251.L$0 = r12;
                    c00251.L$1 = aVar;
                    c00251.L$2 = objectRef3;
                    c00251.L$3 = booleanRef;
                    c00251.L$4 = singleProcessDataStore$readAndInit$api$1;
                    c00251.L$5 = it;
                    c00251.label = 2;
                    if (pVar.invoke(singleProcessDataStore$readAndInit$api$1, c00251) == objF) {
                        return objF;
                    }
                }
                objectRef2 = objectRef3;
                aVar2 = aVar;
                r0 = r12;
                r0.initTasks = null;
                c00251.L$0 = r0;
                c00251.L$1 = objectRef2;
                c00251.L$2 = booleanRef;
                c00251.L$3 = aVar2;
                c00251.L$4 = null;
                c00251.L$5 = null;
                c00251.label = 3;
                if (aVar2.a(null, c00251) == objF) {
                    return objF;
                }
                objectRef4 = objectRef2;
                booleanRef2 = booleanRef;
                r1 = r0;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (qi.a) c00251.L$3;
                booleanRef2 = (Ref.BooleanRef) c00251.L$2;
                objectRef4 = (Ref.ObjectRef) c00251.L$1;
                SingleProcessDataStore singleProcessDataStore3 = (SingleProcessDataStore) c00251.L$0;
                kotlin.c.b(dataOrHandleCorruption);
                r1 = singleProcessDataStore3;
            }
            try {
                booleanRef2.element = true;
                s sVar = s.a;
                aVar2.b(null);
                h<State<T>> hVar = r1.downstreamFlow;
                Object obj = objectRef4.element;
                hVar.setValue(new Data(obj, obj != null ? obj.hashCode() : 0));
                return s.a;
            } catch (Throwable th) {
                aVar2.b(null);
                throw th;
            }
        }
        kotlin.c.b(dataOrHandleCorruption);
        if (!(wh.p.b(this.downstreamFlow.getValue(), UnInitialized.INSTANCE) || (this.downstreamFlow.getValue() instanceof ReadException))) {
            throw new IllegalStateException("Check failed.".toString());
        }
        aVarB = qi.b.b(false, 1, null);
        objectRef = new Ref.ObjectRef();
        c00251.L$0 = this;
        c00251.L$1 = aVarB;
        c00251.L$2 = objectRef;
        c00251.L$3 = objectRef;
        c00251.label = 1;
        dataOrHandleCorruption = readDataOrHandleCorruption(c00251);
        if (dataOrHandleCorruption == objF) {
            return objF;
        }
        r10 = this;
        objectRef2 = objectRef;
        objectRef.element = dataOrHandleCorruption;
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$2 = new SingleProcessDataStore$readAndInit$api$1(aVarB, booleanRef3, objectRef2, r10);
        List<? extends p<? super InitializerApi<T>, ? super c<? super s>, ? extends Object>> list = r10.initTasks;
        if (list == null) {
            aVar2 = aVarB;
            booleanRef = booleanRef3;
            r0 = r10;
        } else {
            r12 = r10;
            objectRef3 = objectRef2;
            singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$api$2;
            it = list.iterator();
            aVar = aVarB;
            booleanRef = booleanRef3;
            while (it.hasNext()) {
                pVar = (p) it.next();
                c00251.L$0 = r12;
                c00251.L$1 = aVar;
                c00251.L$2 = objectRef3;
                c00251.L$3 = booleanRef;
                c00251.L$4 = singleProcessDataStore$readAndInit$api$1;
                c00251.L$5 = it;
                c00251.label = 2;
                if (pVar.invoke(singleProcessDataStore$readAndInit$api$1, c00251) == objF) {
                    return objF;
                }
            }
            objectRef2 = objectRef3;
            aVar2 = aVar;
            r0 = r12;
        }
        r0.initTasks = null;
        c00251.L$0 = r0;
        c00251.L$1 = objectRef2;
        c00251.L$2 = booleanRef;
        c00251.L$3 = aVar2;
        c00251.L$4 = null;
        c00251.L$5 = null;
        c00251.label = 3;
        if (aVar2.a(null, c00251) == objF) {
            return objF;
        }
        objectRef4 = objectRef2;
        booleanRef2 = booleanRef;
        r1 = r0;
        try {
            booleanRef2.element = true;
            s sVar2 = s.a;
            aVar2.b(null);
            h<State<T>> hVar2 = r1.downstreamFlow;
            Object obj2 = objectRef4.element;
            hVar2.setValue(new Data(obj2, obj2 != null ? obj2.hashCode() : 0));
            return s.a;
        } catch (Throwable th2) {
            aVar2.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object readAndInitOrPropagateAndThrowFailure(c<? super s> cVar) throws Throwable {
        C00261 c00261;
        Throwable th;
        SingleProcessDataStore singleProcessDataStore;
        if (cVar instanceof C00261) {
            c00261 = (C00261) cVar;
            int i = c00261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00261.label = i - Integer.MIN_VALUE;
            } else {
                c00261 = new C00261(this, cVar);
            }
        } else {
            c00261 = new C00261(this, cVar);
        }
        Object obj = c00261.result;
        Object objF = nh.a.f();
        int i2 = c00261.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) c00261.L$0;
            try {
                kotlin.c.b(obj);
                return s.a;
            } catch (Throwable th2) {
                th = th2;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                throw th;
            }
        }
        kotlin.c.b(obj);
        try {
            c00261.L$0 = this;
            c00261.label = 1;
            if (readAndInit(c00261) == objF) {
                return objF;
            }
            return s.a;
        } catch (Throwable th3) {
            th = th3;
            singleProcessDataStore = this;
            singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object readAndInitOrPropagateFailure(c<? super s> cVar) {
        C00271 c00271;
        Throwable th;
        SingleProcessDataStore singleProcessDataStore;
        if (cVar instanceof C00271) {
            c00271 = (C00271) cVar;
            int i = c00271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00271.label = i - Integer.MIN_VALUE;
            } else {
                c00271 = new C00271(this, cVar);
            }
        } else {
            c00271 = new C00271(this, cVar);
        }
        Object obj = c00271.result;
        Object objF = nh.a.f();
        int i2 = c00271.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            try {
                c00271.L$0 = this;
                c00271.label = 1;
                if (readAndInit(c00271) == objF) {
                    return objF;
                }
            } catch (Throwable th2) {
                th = th2;
                singleProcessDataStore = this;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) c00271.L$0;
            try {
                kotlin.c.b(obj);
            } catch (Throwable th3) {
                th = th3;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        }
        return s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readData$1, mh.c] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.datastore.core.Serializer, androidx.datastore.core.Serializer<T>] */
    public final Object readData(c<? super T> cVar) throws FileNotFoundException {
        ?? c00281;
        FileNotFoundException e;
        ?? fileInputStream;
        Throwable th;
        Throwable th2;
        ?? r2;
        if (cVar instanceof C00281) {
            C00281 c00282 = (C00281) cVar;
            int i = c00282.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00282.label = i - Integer.MIN_VALUE;
                c00281 = c00282;
            } else {
                c00281 = new C00281(this, cVar);
            }
        } else {
            c00281 = new C00281(this, cVar);
        }
        Object obj = c00281.result;
        Object objF = nh.a.f();
        int i2 = c00281.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = (Throwable) c00281.L$2;
                fileInputStream = (Closeable) c00281.L$1;
                c00281 = (SingleProcessDataStore) c00281.L$0;
                try {
                    kotlin.c.b(obj);
                    r2 = fileInputStream;
                    th.b.a(r2, th2);
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        th.b.a(fileInputStream, th);
                        throw th4;
                    }
                }
            }
            kotlin.c.b(obj);
            try {
                fileInputStream = new FileInputStream(getFile());
                try {
                    Serializer<T> serializer = this.serializer;
                    c00281.L$0 = this;
                    c00281.L$1 = fileInputStream;
                    c00281.L$2 = null;
                    c00281.label = 1;
                    Object from = serializer.readFrom(fileInputStream, c00281);
                    if (from == objF) {
                        return objF;
                    }
                    th2 = null;
                    obj = from;
                    r2 = fileInputStream;
                    th.b.a(r2, th2);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    c00281 = this;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        th.b.a(fileInputStream, th);
                        throw th6;
                    }
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                c00281 = this;
                if (c00281.getFile().exists()) {
                    throw e;
                }
                return c00281.serializer.getDefaultValue();
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.core.SingleProcessDataStore, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.SingleProcessDataStore, androidx.datastore.core.SingleProcessDataStore<T>, java.lang.Object] */
    public final Object readDataOrHandleCorruption(c<? super T> cVar) throws CorruptionException, FileNotFoundException {
        C00291 c00291;
        CorruptionException e;
        ?? r2;
        Object objHandleCorruption;
        CorruptionException corruptionException;
        ?? r4;
        IOException e2;
        CorruptionException corruptionException2;
        if (cVar instanceof C00291) {
            c00291 = (C00291) cVar;
            int i = c00291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00291.label = i - Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(this, cVar);
            }
        } else {
            c00291 = new C00291(this, cVar);
        }
        Object data = c00291.result;
        Object objF = nh.a.f();
        int i2 = c00291.label;
        if (i2 == 0) {
            kotlin.c.b(data);
            try {
                c00291.L$0 = this;
                c00291.label = 1;
                data = readData(c00291);
                if (data == objF) {
                    return objF;
                }
                return data;
            } catch (CorruptionException e3) {
                e = e3;
                r2 = this;
                CorruptionHandler<T> corruptionHandler = r2.corruptionHandler;
                c00291.L$0 = r2;
                c00291.L$1 = e;
                c00291.label = 2;
                objHandleCorruption = corruptionHandler.handleCorruption(e, c00291);
                if (objHandleCorruption == objF) {
                    return objF;
                }
                ?? r6 = r2;
                corruptionException = e;
                data = objHandleCorruption;
                r4 = r6;
                try {
                    c00291.L$0 = corruptionException;
                    c00291.L$1 = data;
                    c00291.label = 3;
                    if (r4.writeData$datastore_core(data, c00291) == objF) {
                        return objF;
                    }
                    return data;
                } catch (IOException e4) {
                    e2 = e4;
                    corruptionException2 = corruptionException;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    corruptionException = (CorruptionException) c00291.L$1;
                    SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) c00291.L$0;
                    kotlin.c.b(data);
                    r4 = singleProcessDataStore;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj = c00291.L$1;
                    corruptionException2 = (CorruptionException) c00291.L$0;
                    try {
                        kotlin.c.b(data);
                        return obj;
                    } catch (IOException e5) {
                        e2 = e5;
                    }
                }
                ih.d.a(corruptionException2, e2);
                throw corruptionException2;
            }
            r2 = (SingleProcessDataStore) c00291.L$0;
            try {
                kotlin.c.b(data);
                return data;
            } catch (CorruptionException e6) {
                e = e6;
                CorruptionHandler<T> corruptionHandler2 = r2.corruptionHandler;
                c00291.L$0 = r2;
                c00291.L$1 = e;
                c00291.label = 2;
                objHandleCorruption = corruptionHandler2.handleCorruption(e, c00291);
                if (objHandleCorruption == objF) {
                    return objF;
                }
                ?? r7 = r2;
                corruptionException = e;
                data = objHandleCorruption;
                r4 = r7;
                try {
                    c00291.L$0 = corruptionException;
                    c00291.L$1 = data;
                    c00291.label = 3;
                    if (r4.writeData$datastore_core(data, c00291) == objF) {
                        return objF;
                    }
                    return data;
                } catch (IOException e7) {
                    e2 = e7;
                    corruptionException2 = corruptionException;
                }
            }
        }
        try {
            c00291.L$0 = corruptionException;
            c00291.L$1 = data;
            c00291.label = 3;
            if (r4.writeData$datastore_core(data, c00291) == objF) {
                return objF;
            }
            return data;
        } catch (IOException e8) {
            e2 = e8;
            corruptionException2 = corruptionException;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object transformAndWrite(p<? super T, ? super c<? super T>, ? extends Object> pVar, d dVar, c<? super T> cVar) {
        C00301 c00301;
        Data data;
        Object obj;
        SingleProcessDataStore singleProcessDataStore;
        SingleProcessDataStore singleProcessDataStore2;
        int iHashCode;
        if (cVar instanceof C00301) {
            c00301 = (C00301) cVar;
            int i = c00301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00301.label = i - Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(this, cVar);
            }
        } else {
            c00301 = new C00301(this, cVar);
        }
        Object obj2 = c00301.result;
        Object objF = nh.a.f();
        int i2 = c00301.label;
        if (i2 != 0) {
            if (i2 == 1) {
                obj = c00301.L$2;
                data = (Data) c00301.L$1;
                SingleProcessDataStore singleProcessDataStore3 = (SingleProcessDataStore) c00301.L$0;
                kotlin.c.b(obj2);
                singleProcessDataStore = singleProcessDataStore3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c00301.L$1;
                SingleProcessDataStore singleProcessDataStore4 = (SingleProcessDataStore) c00301.L$0;
                kotlin.c.b(obj2);
                singleProcessDataStore2 = singleProcessDataStore4;
            }
            h<State<T>> hVar = singleProcessDataStore2.downstreamFlow;
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            hVar.setValue(new Data(obj, iHashCode));
            return obj;
        }
        kotlin.c.b(obj2);
        Data data2 = (Data) this.downstreamFlow.getValue();
        data2.checkHashCode();
        Object value = data2.getValue();
        SingleProcessDataStore$transformAndWrite$newData$1 singleProcessDataStore$transformAndWrite$newData$1 = new SingleProcessDataStore$transformAndWrite$newData$1(pVar, value, null);
        c00301.L$0 = this;
        c00301.L$1 = data2;
        c00301.L$2 = value;
        c00301.label = 1;
        Object objG = hi.h.g(dVar, singleProcessDataStore$transformAndWrite$newData$1, c00301);
        if (objG == objF) {
            return objF;
        }
        data = data2;
        obj2 = objG;
        obj = value;
        singleProcessDataStore = this;
        data.checkHashCode();
        if (!wh.p.b(obj, obj2)) {
            c00301.L$0 = singleProcessDataStore;
            c00301.L$1 = obj2;
            c00301.L$2 = null;
            c00301.label = 2;
            if (singleProcessDataStore.writeData$datastore_core(obj2, c00301) == objF) {
                return objF;
            }
            obj = obj2;
            singleProcessDataStore2 = singleProcessDataStore;
            h<State<T>> hVar2 = singleProcessDataStore2.downstreamFlow;
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            hVar2.setValue(new Data(obj, iHashCode));
        }
        return obj;
    }

    public b<T> getData() {
        return this.data;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.StringBuilder] */
    public final Object writeData$datastore_core(T t, c<? super s> cVar) throws IOException {
        SingleProcessDataStore$writeData$1 singleProcessDataStore$writeData$1;
        Throwable th;
        IOException e;
        ?? file;
        SingleProcessDataStore<T> singleProcessDataStore;
        ?? r8;
        Throwable th2;
        if (cVar instanceof SingleProcessDataStore$writeData$1) {
            singleProcessDataStore$writeData$1 = (SingleProcessDataStore$writeData$1) cVar;
            int i = singleProcessDataStore$writeData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$writeData$1.label = i - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, cVar);
            }
        } else {
            singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, cVar);
        }
        Object obj = singleProcessDataStore$writeData$1.result;
        Object objF = nh.a.f();
        ?? fileOutputStream = singleProcessDataStore$writeData$1.label;
        ?? r3 = 1;
        r3 = 1;
        try {
            try {
                if (fileOutputStream == 0) {
                    kotlin.c.b(obj);
                    createParentDirectories(getFile());
                    file = new File(wh.p.p(getFile().getAbsolutePath(), this.SCRATCH_SUFFIX));
                    try {
                        fileOutputStream = new FileOutputStream((File) file);
                        try {
                            Serializer<T> serializer = this.serializer;
                            UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream);
                            singleProcessDataStore$writeData$1.L$0 = this;
                            singleProcessDataStore$writeData$1.L$1 = file;
                            singleProcessDataStore$writeData$1.L$2 = fileOutputStream;
                            singleProcessDataStore$writeData$1.L$3 = null;
                            singleProcessDataStore$writeData$1.L$4 = fileOutputStream;
                            singleProcessDataStore$writeData$1.label = 1;
                            if (serializer.writeTo(t, uncloseableOutputStream, singleProcessDataStore$writeData$1) == objF) {
                                return objF;
                            }
                            singleProcessDataStore = this;
                            r3 = file;
                            r8 = fileOutputStream;
                            th2 = null;
                            fileOutputStream = fileOutputStream;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = file;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th.b.a(fileOutputStream, th);
                                throw th4;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                } else {
                    if (fileOutputStream != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    FileOutputStream fileOutputStream2 = (FileOutputStream) singleProcessDataStore$writeData$1.L$4;
                    th2 = (Throwable) singleProcessDataStore$writeData$1.L$3;
                    Closeable closeable = (Closeable) singleProcessDataStore$writeData$1.L$2;
                    File file2 = (File) singleProcessDataStore$writeData$1.L$1;
                    singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$writeData$1.L$0;
                    kotlin.c.b(obj);
                    fileOutputStream = closeable;
                    r3 = file2;
                    r8 = fileOutputStream2;
                }
                r8.getFD().sync();
                s sVar = s.a;
                th.b.a(fileOutputStream, th2);
                if (r3.renameTo(singleProcessDataStore.getFile())) {
                    return s.a;
                }
                throw new IOException("Unable to rename " + r3 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
            } catch (IOException e3) {
                e = e3;
                file = r3;
                if (file.exists()) {
                    file.delete();
                }
                throw e;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private final void createParentDirectories(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
            } else {
                throw new IOException(wh.p.p("Unable to create parent directories of ", file));
            }
        }
    }

    public /* synthetic */ SingleProcessDataStore(a aVar, Serializer serializer, List list, CorruptionHandler corruptionHandler, i0 i0Var, int i, i iVar) {
        this(aVar, serializer, (i & 4) != 0 ? jh.s.h() : list, (i & 8) != 0 ? new NoOpCorruptionHandler() : corruptionHandler, (i & 16) != 0 ? j0.a(u0.b().plus(i2.b(null, 1, null))) : i0Var);
    }
}
