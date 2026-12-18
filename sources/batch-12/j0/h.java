package j0;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends f {
    public h0.d c;
    public h0.a d;
    public final v0.a e;
    public final q0.b f;
    public h0.c g;
    public m0.a h;
    public final boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f6k;

    @Override // j0.f, j0.a
    public final void destroy() {
        this.d = null;
        h0.d dVar = this.c;
        if (dVar != null) {
            com.digitalturbine.ignite.authenticator.receiver.a aVar = dVar.a;
            if (aVar != null && aVar.b) {
                dVar.b.unregisterReceiver(aVar);
                dVar.a.b = false;
            }
            com.digitalturbine.ignite.authenticator.receiver.a aVar2 = dVar.a;
            if (aVar2 != null) {
                aVar2.a = null;
                dVar.a = null;
            }
            dVar.c = null;
            dVar.b = null;
            dVar.d = null;
            this.c = null;
        }
        m0.a aVar3 = this.h;
        if (aVar3 != null) {
            i0.b bVar = aVar3.b;
            if (bVar != null) {
                bVar.c.clear();
                aVar3.b = null;
            }
            aVar3.c = null;
            aVar3.a = null;
            this.h = null;
        }
        this.b = null;
        this.a.destroy();
    }

    @Override // j0.f, j0.a
    public final void b() {
        Throwable e;
        if (this.g == null) {
            Object[] objArr = {"OneDTAuthenticator"};
            p0.a aVar = p0.b.b.a;
            if (aVar != null) {
                aVar.i("%s : initializing new Ignite authentication session", objArr);
            }
            v0.a aVar2 = this.e;
            aVar2.getClass();
            try {
                aVar2.b.c();
            } catch (IOException e2) {
                e = e2;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (InvalidAlgorithmParameterException e3) {
                e = e3;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (InvalidKeyException e4) {
                e = e4;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (KeyStoreException e5) {
                e = e5;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchProviderException e7) {
                e = e7;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (UnrecoverableEntryException e8) {
                e = e8;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (CertificateException e9) {
                e = e9;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchPaddingException e10) {
                e = e10;
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (Exception e11) {
                l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, s0.a.a(e11, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            }
            String strA = this.e.a();
            this.f.getClass();
            h0.c cVarA = q0.b.a(strA);
            this.g = cVarA;
            if (cVarA.b > TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
                p0.b.a("%s : One DT resolved from cache", new Object[]{"OneDTAuthenticator"});
                h0.c cVar = this.g;
                h0.a aVar3 = this.d;
                if (aVar3 != null) {
                    p0.b.a("%s : setting one dt entity", new Object[]{"IgniteManager"});
                    aVar3.b = cVar;
                }
            } else {
                this.f6k.set(true);
            }
        }
        if (this.f5j && this.c == null) {
            p0.b.b("%s : unable to authenticate: authenticator destroyed", new Object[]{"OneDTAuthenticator"});
            a("Unable to authenticate: authenticator destroyed");
            return;
        }
        if (!this.i && !this.f6k.get()) {
            if (this.f5j) {
                this.c.a();
            }
        } else {
            Object[] objArr2 = {"OneDTAuthenticator"};
            p0.a aVar4 = p0.b.b.a;
            if (aVar4 != null) {
                aVar4.i("%s : will try to authenticate with Ignite if didn't done yet", objArr2);
            }
            this.a.b();
        }
    }

    @Override // j0.f, j0.a
    public final String d() {
        a aVar = this.a;
        if (aVar instanceof f) {
            return aVar.d();
        }
        return null;
    }

    @Override // j0.f, j0.a
    public final void e(ComponentName componentName, IBinder iBinder) {
        n0.a aVar;
        boolean zJ = this.a.j();
        if (!zJ && (aVar = this.b) != null) {
            aVar.onOdtUnsupported();
        }
        if (this.c != null && this.a.j() && this.f5j) {
            this.c.a();
        }
        if (zJ || this.i) {
            super.e(componentName, iBinder);
        }
    }

    @Override // j0.f, j0.a
    public final String i() {
        a aVar = this.a;
        if (aVar instanceof f) {
            return aVar.i();
        }
        return null;
    }

    @Override // j0.f, j0.a
    public final boolean j() {
        return this.a.j();
    }

    public final void m() {
        IIgniteServiceAPI iIgniteServiceAPIK = this.a.k();
        if (iIgniteServiceAPIK == null) {
            p0.b.b("%s : service is unavailable", new Object[]{"OneDTAuthenticator"});
            l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, new Object[]{"error_code", com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_UNAVAILABLE.a()});
            return;
        }
        if (this.h == null) {
            this.h = new m0.a(iIgniteServiceAPIK, this);
        }
        if (TextUtils.isEmpty(this.a.e())) {
            l0.b.b(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, new Object[]{"error_code", com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_INVALID_SESSION.a()});
            p0.b.b("%s : service session is unavailable", new Object[]{"OneDTAuthenticator"});
            return;
        }
        m0.a aVar = this.h;
        String strE = this.a.e();
        aVar.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("clientToken", strE);
            aVar.c.getProperty("onedtid", bundle, new Bundle(), aVar.b);
        } catch (RemoteException e) {
            l0.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, e);
            p0.b.b("%s : request failed : %s", new Object[]{"OneDTPropertyHandler", e.toString()});
        }
    }

    public h(a aVar, boolean z, boolean z2, n0.a aVar2, h0.a aVar3) {
        super(aVar, aVar2);
        this.i = false;
        this.f5j = false;
        this.f6k = new AtomicBoolean(false);
        this.d = aVar3;
        this.i = z;
        this.f = new q0.b();
        this.e = new v0.a(aVar.g());
        this.f5j = z2;
        if (z2) {
            this.c = new h0.d(aVar.g(), this, this);
        }
    }

    @Override // j0.f, j0.a
    public final void c(String str) {
        super.c(str);
        if (this.a.h() && this.f6k.get() && this.a.j()) {
            this.f6k.set(false);
            m();
        }
    }

    @Override // j0.f, j0.a
    public final void l() {
        b();
    }
}
