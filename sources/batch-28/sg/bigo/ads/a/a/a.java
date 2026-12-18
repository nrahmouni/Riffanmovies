package sg.bigo.ads.a.a;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements d {
    public CustomTabsClient a;
    public CustomTabsServiceConnection b;
    public InterfaceC0014a c;
    public CustomTabsCallback d;
    private CustomTabsSession e;

    /* JADX INFO: renamed from: sg.bigo.ads.a.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0014a {
        void c();

        void d();
    }

    public interface b {
        void a(Context context, sg.bigo.ads.a.a.b.a aVar);

        void a(sg.bigo.ads.a.a.b.a aVar);
    }

    public final CustomTabsSession a() {
        CustomTabsSession customTabsSessionNewSession;
        CustomTabsClient customTabsClient = this.a;
        if (customTabsClient != null) {
            customTabsSessionNewSession = this.e == null ? customTabsClient.newSession(new CustomTabsCallback() { // from class: sg.bigo.ads.a.a.a.1
                public final void extraCallback(String str, Bundle bundle) {
                    super.extraCallback(str, bundle);
                }

                public final void onMessageChannelReady(Bundle bundle) {
                    super.onMessageChannelReady(bundle);
                }

                public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
                    super.onNavigationEvent(i, bundle);
                    CustomTabsCallback customTabsCallback = a.this.d;
                    if (customTabsCallback != null) {
                        customTabsCallback.onNavigationEvent(i, bundle);
                    }
                }

                public final void onPostMessage(String str, Bundle bundle) {
                    super.onPostMessage(str, bundle);
                }

                public final void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
                    super.onRelationshipValidationResult(i, uri, z, bundle);
                }
            }) : null;
            return this.e;
        }
        this.e = customTabsSessionNewSession;
        return this.e;
    }

    public final void a(CustomTabsClient customTabsClient) {
        this.a = customTabsClient;
        customTabsClient.warmup(0L);
        InterfaceC0014a interfaceC0014a = this.c;
        if (interfaceC0014a != null) {
            interfaceC0014a.c();
        }
    }

    public final void b() {
        this.a = null;
        this.e = null;
        InterfaceC0014a interfaceC0014a = this.c;
        if (interfaceC0014a != null) {
            interfaceC0014a.d();
        }
    }
}
