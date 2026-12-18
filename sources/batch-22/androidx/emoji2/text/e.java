package androidx.emoji2.text;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ FontRequestEmojiCompatConfig.FontRequestMetadataLoader a;

    public /* synthetic */ e(FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader) {
        this.a = fontRequestMetadataLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.loadInternal();
    }
}
