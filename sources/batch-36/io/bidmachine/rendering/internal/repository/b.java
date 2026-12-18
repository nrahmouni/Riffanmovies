package io.bidmachine.rendering.internal.repository;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import hi.i0;
import ih.s;
import io.bidmachine.rendering.model.Base64MediaSource;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.UrlMediaSource;
import io.bidmachine.rendering.utils.FileUtils;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.util.ImageUtils;
import io.bidmachine.util.Utils;
import io.bidmachine.util.UtilsKt;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b implements io.bidmachine.rendering.internal.repository.a {
    private final i0 a;
    private final io.bidmachine.rendering.internal.h b;
    private final Context c;

    public static final class a extends NetworkRequest.FileOutputStreamProcessor {
        private final BitmapFactory.Options c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, File file, BitmapFactory.Options options) {
            super(context, file);
            p.g(context, "context");
            p.g(file, "file");
            p.g(options, "options");
            this.c = options;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Bitmap transform(File file) {
            p.g(file, "file");
            return ImageUtils.decodeFileToBitmapSafely(file, this.c);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0008b implements NetworkRequest.Listener {
        private final io.bidmachine.rendering.internal.repository.a.InterfaceC0007a a;
        private final i0 b;
        private final io.bidmachine.rendering.internal.h c;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.b$b$a */
        public static final class a extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ Error c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Error error, mh.c cVar) {
                super(2, cVar);
                this.c = error;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((a) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return AbstractC0008b.this.new a(this.c, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                AbstractC0008b.this.a.onError(this.c);
                return s.a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.b$b$b, reason: collision with other inner class name */
        public static final class C0009b extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ Object c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0009b(Object obj, mh.c cVar) {
                super(2, cVar);
                this.c = obj;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((C0009b) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return AbstractC0008b.this.new C0009b(this.c, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                AbstractC0008b.this.a.onSuccess(this.c);
                return s.a;
            }
        }

        public AbstractC0008b(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, i0 i0Var, io.bidmachine.rendering.internal.h hVar) {
            p.g(interfaceC0007a, "resultCallback");
            p.g(i0Var, "coroutineScope");
            p.g(hVar, "coroutineDispatchers");
            this.a = interfaceC0007a;
            this.b = i0Var;
            this.c = hVar;
        }

        public abstract Error a();

        public void onError(Error error) {
            p.g(error, "error");
            hi.h.d(this.b, this.c.d(), null, new a(error, null), 2, null);
        }

        public void onSuccess(Object obj) {
            if (obj != null) {
                hi.h.d(this.b, this.c.d(), null, new C0009b(obj, null), 2, null);
            } else {
                onError(a());
            }
        }
    }

    public static final class c extends NetworkRequest.FileOutputStreamProcessor {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, File file) {
            super(context, file);
            p.g(context, "context");
            p.g(file, "file");
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Uri transform(File file) {
            p.g(file, "file");
            if (FileUtils.isEmpty(file)) {
                return null;
            }
            return FileUtils.toUri(file);
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaSource.DeliveryType.values().length];
            try {
                iArr[MediaSource.DeliveryType.PRELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaSource.DeliveryType.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class e extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a b;
        public final /* synthetic */ Error c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Error error, mh.c cVar) {
            super(2, cVar);
            this.b = interfaceC0007a;
            this.c = error;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((e) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return new e(this.b, this.c, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            this.b.onError(this.c);
            return s.a;
        }
    }

    public static final class f extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Object obj, mh.c cVar) {
            super(2, cVar);
            this.b = interfaceC0007a;
            this.c = obj;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((f) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return new f(this.b, this.c, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            this.b.onSuccess(this.c);
            return s.a;
        }
    }

    public static final class g extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.c = mediaSource;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((g) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return b.this.new g(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                b bVar = b.this;
                MediaSource mediaSource = this.c;
                io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                this.a = 1;
                if (bVar.a(mediaSource, interfaceC0007a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class h extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource b;
        public final /* synthetic */ b c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MediaSource mediaSource, b bVar, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.b = mediaSource;
            this.c = bVar;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((h) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return new h(this.b, this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                BitmapFactory.Options optionsCreateDefaultBitmapFactoryOptions = ImageUtils.createDefaultBitmapFactoryOptions();
                optionsCreateDefaultBitmapFactoryOptions.inJustDecodeBounds = false;
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                    this.a = 1;
                    if (this.c.a((UrlMediaSource) mediaSource, optionsCreateDefaultBitmapFactoryOptions, interfaceC0007a, this) == objF) {
                        return objF;
                    }
                } else if (mediaSource instanceof Base64MediaSource) {
                    io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a2 = this.d;
                    this.a = 2;
                    if (this.c.a((Base64MediaSource) mediaSource, optionsCreateDefaultBitmapFactoryOptions, interfaceC0007a2, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class i extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.c = mediaSource;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((i) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return b.this.new i(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                b bVar = b.this;
                MediaSource mediaSource = this.c;
                io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                this.a = 1;
                if (bVar.b(mediaSource, interfaceC0007a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class j extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource b;
        public final /* synthetic */ b c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MediaSource mediaSource, b bVar, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.b = mediaSource;
            this.c = bVar;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((j) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return new j(this.b, this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    this.c.a(((UrlMediaSource) mediaSource).getUrl(), new NetworkRequest.StringProcessor(), this.d, new Error("Uri is null"));
                } else if (mediaSource instanceof Base64MediaSource) {
                    String strDecodeBase64ToString$default = Utils.decodeBase64ToString$default(((Base64MediaSource) mediaSource).getBase64(), 0, 2, null);
                    if (strDecodeBase64ToString$default != null) {
                        b bVar = this.c;
                        io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                        this.a = 1;
                        if (bVar.a(interfaceC0007a, strDecodeBase64ToString$default, this) == objF) {
                            return objF;
                        }
                    } else {
                        b bVar2 = this.c;
                        io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a2 = this.d;
                        Error error = new Error("Can't decode string from base64");
                        this.a = 2;
                        if (bVar2.a(interfaceC0007a2, error, (mh.c) this) == objF) {
                            return objF;
                        }
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class k extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.c = mediaSource;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((k) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return b.this.new k(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                b bVar = b.this;
                MediaSource mediaSource = this.c;
                io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                this.a = 1;
                if (bVar.c(mediaSource, interfaceC0007a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class l extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ MediaSource b;
        public final /* synthetic */ b c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(MediaSource mediaSource, b bVar, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.b = mediaSource;
            this.c = bVar;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((l) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return new l(this.b, this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                    this.a = 1;
                    if (this.c.a((UrlMediaSource) mediaSource, interfaceC0007a, (mh.c) this) == objF) {
                        return objF;
                    }
                } else {
                    this.d.onError(new Error("Unsupported media source type: " + this.b));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class m extends SuspendLambda implements vh.p {
        public int a;
        public final /* synthetic */ String c;
        public final /* synthetic */ io.bidmachine.rendering.internal.repository.a.InterfaceC0007a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
            super(2, cVar);
            this.c = str;
            this.d = interfaceC0007a;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((m) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return b.this.new m(this.c, this.d, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                Uri uriB = b.this.b(this.c);
                if (uriB != null) {
                    b bVar = b.this;
                    io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a = this.d;
                    this.a = 1;
                    if (bVar.a(interfaceC0007a, uriB, this) == objF) {
                        return objF;
                    }
                } else {
                    b bVar2 = b.this;
                    io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a2 = this.d;
                    Error error = new Error("Can't parse video stream url - " + this.c);
                    this.a = 2;
                    if (bVar2.a(interfaceC0007a2, error, (mh.c) this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public static final class n extends AbstractC0008b {
        public final /* synthetic */ Error d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Error error, i0 i0Var, io.bidmachine.rendering.internal.h hVar) {
            super(interfaceC0007a, i0Var, hVar);
            this.d = error;
        }

        @Override // io.bidmachine.rendering.internal.repository.b.AbstractC0008b
        public Error a() {
            return this.d;
        }
    }

    public b(Context context, i0 i0Var, io.bidmachine.rendering.internal.h hVar) {
        p.g(context, "context");
        p.g(i0Var, "coroutineScope");
        p.g(hVar, "coroutineDispatchers");
        this.a = i0Var;
        this.b = hVar;
        this.c = context.getApplicationContext();
    }

    @Override // io.bidmachine.rendering.internal.repository.a
    public void b(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a) {
        p.g(mediaSource, "mediaSource");
        p.g(interfaceC0007a, "resultCallback");
        hi.h.d(this.a, null, null, new g(mediaSource, interfaceC0007a, null), 3, null);
    }

    @Override // io.bidmachine.rendering.internal.repository.a
    public void c(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a) {
        p.g(mediaSource, "mediaSource");
        p.g(interfaceC0007a, "resultCallback");
        hi.h.d(this.a, null, null, new k(mediaSource, interfaceC0007a, null), 3, null);
    }

    public final Object b(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Object objG = hi.h.g(this.b.c(), new j(mediaSource, this, interfaceC0007a, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    public final Object c(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Object objG = hi.h.g(this.b.c(), new l(mediaSource, this, interfaceC0007a, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Error error, mh.c cVar) {
        Object objG = hi.h.g(this.b.d(), new e(interfaceC0007a, error, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    public final Uri b(String str) {
        p.g(str, "url");
        try {
            return Utils.getValidUri(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Object obj, mh.c cVar) {
        Object objG = hi.h.g(this.b.d(), new f(interfaceC0007a, obj, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    public final Object b(String str, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Object objG = hi.h.g(this.b.c(), new m(str, interfaceC0007a, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    public final NetworkRequest.FileOutputStreamProcessor a(Context context, File file, BitmapFactory.Options options) {
        p.g(context, "context");
        p.g(file, "file");
        p.g(options, "options");
        return new a(context, file, options);
    }

    public final Object a(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Object objG = hi.h.g(this.b.c(), new h(mediaSource, this, interfaceC0007a, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    public final Bitmap a(String str, BitmapFactory.Options options) {
        p.g(str, "base64");
        p.g(options, "options");
        byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(str, 0, 1, null);
        if (bArrDecodeBase64$default != null) {
            return ImageUtils.decodeBytesToBitmapSafely(bArrDecodeBase64$default, options);
        }
        return null;
    }

    public final Object a(Base64MediaSource base64MediaSource, BitmapFactory.Options options, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Bitmap bitmapA = a(base64MediaSource.getBase64(), options);
        if (bitmapA != null) {
            Object objA = a(interfaceC0007a, bitmapA, cVar);
            return objA == nh.a.f() ? objA : s.a;
        }
        Object objA2 = a(interfaceC0007a, new Error("Can't decode image from base64"), cVar);
        return objA2 == nh.a.f() ? objA2 : s.a;
    }

    public final Object a(UrlMediaSource urlMediaSource, BitmapFactory.Options options, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        String url = urlMediaSource.getUrl();
        File fileA = a(url);
        if (fileA == null) {
            Object objA = a(interfaceC0007a, new Error("Can't create file for image by url (" + url + ')'), cVar);
            return objA == nh.a.f() ? objA : s.a;
        }
        Context context = this.c;
        p.f(context, "applicationContext");
        NetworkRequest.FileOutputStreamProcessor fileOutputStreamProcessorA = a(context, fileA, options);
        Bitmap bitmap = (Bitmap) fileOutputStreamProcessorA.transform(fileA);
        if (bitmap != null) {
            Object objA2 = a(interfaceC0007a, bitmap, cVar);
            return objA2 == nh.a.f() ? objA2 : s.a;
        }
        a(url, fileOutputStreamProcessorA, interfaceC0007a, new Error("Failed to load image from url (" + url + ')'));
        return s.a;
    }

    public final File a(String str) {
        p.g(str, "url");
        return FileUtils.getFileByUrl(this.c, str);
    }

    @Override // io.bidmachine.rendering.internal.repository.a
    public void a(MediaSource mediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a) {
        p.g(mediaSource, "mediaSource");
        p.g(interfaceC0007a, "resultCallback");
        hi.h.d(this.a, null, null, new i(mediaSource, interfaceC0007a, null), 3, null);
    }

    public final NetworkRequest.FileOutputStreamProcessor a(Context context, File file) {
        p.g(context, "context");
        p.g(file, "file");
        return new c(context, file);
    }

    public final Object a(String str, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        File fileA = a(str);
        if (fileA == null) {
            Object objA = a(interfaceC0007a, new Error("Can't create file for video by url (" + str + ')'), cVar);
            return objA == nh.a.f() ? objA : s.a;
        }
        Context context = this.c;
        p.f(context, "applicationContext");
        NetworkRequest.FileOutputStreamProcessor fileOutputStreamProcessorA = a(context, fileA);
        Uri uri = (Uri) fileOutputStreamProcessorA.transform(fileA);
        if (uri != null) {
            Object objA2 = a(interfaceC0007a, uri, cVar);
            return objA2 == nh.a.f() ? objA2 : s.a;
        }
        a(str, fileOutputStreamProcessorA, interfaceC0007a, new Error("Uri is null"));
        return s.a;
    }

    public final Object a(UrlMediaSource urlMediaSource, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, mh.c cVar) {
        Object objB;
        String url = urlMediaSource.getUrl();
        int i2 = d.a[urlMediaSource.getDeliveryType().ordinal()];
        if (i2 != 1) {
            return (i2 == 2 && (objB = b(url, interfaceC0007a, cVar)) == nh.a.f()) ? objB : s.a;
        }
        Object objA = a(url, interfaceC0007a, cVar);
        return objA == nh.a.f() ? objA : s.a;
    }

    public final void a(String str, NetworkRequest.ResponseProcessor responseProcessor, io.bidmachine.rendering.internal.repository.a.InterfaceC0007a interfaceC0007a, Error error) {
        p.g(str, "url");
        p.g(responseProcessor, "processor");
        p.g(interfaceC0007a, "resultCallback");
        p.g(error, "error");
        new NetworkRequest.Builder(str, NetworkRequest.Method.Get).setResponseTransformer(responseProcessor).setListener(new n(interfaceC0007a, error, this.a, this.b)).send();
    }
}
