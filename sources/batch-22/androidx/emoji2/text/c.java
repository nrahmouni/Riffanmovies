package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ EmojiCompatInitializer.BackgroundDefaultLoader a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCompat.MetadataRepoLoaderCallback f7b;
    public final /* synthetic */ ThreadPoolExecutor c;

    public /* synthetic */ c(EmojiCompatInitializer.BackgroundDefaultLoader backgroundDefaultLoader, EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback, ThreadPoolExecutor threadPoolExecutor) {
        this.a = backgroundDefaultLoader;
        this.f7b = metadataRepoLoaderCallback;
        this.c = threadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EmojiCompatInitializer.BackgroundDefaultLoader.a(this.a, this.f7b, this.c);
    }
}
