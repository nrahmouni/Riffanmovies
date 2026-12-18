package il;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DefaultServiceManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b<T> implements j<T> {
    public static Logger f = Logger.getLogger(b.class.getName());
    public final ql.f<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f264c;
    public T d;
    public PropertyChangeSupport e;

    /* JADX INFO: compiled from: DefaultServiceManager.java */
    public class a implements PropertyChangeListener {
        public a() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            b.f.finer("Property change event on local service: " + propertyChangeEvent.getPropertyName());
            if (propertyChangeEvent.getPropertyName().equals("_EventedStateVariables")) {
                return;
            }
            String[] strArrA = f.a(propertyChangeEvent.getPropertyName());
            b.f.fine("Changed variable names: " + Arrays.toString(strArrA));
            try {
                Collection<tl.d> collectionG = b.this.g(strArrA);
                if (!collectionG.isEmpty()) {
                    b.this.b().firePropertyChange("_EventedStateVariables", (Object) null, collectionG);
                }
            } catch (Exception e) {
                b.f.log(Level.SEVERE, "Error reading state of service after state variable update event: " + om.a.a(e), (Throwable) e);
            }
        }
    }

    public b(ql.f<T> fVar) {
        this(fVar, null);
    }

    public int h() {
        return 500;
    }

    public Collection<tl.d> l() throws Exception {
        return null;
    }

    public b(ql.f<T> fVar, Class<T> cls) {
        this.f264c = new ReentrantLock(true);
        this.a = fVar;
        this.f263b = cls;
    }

    public PropertyChangeListener d(T t) throws Exception {
        return new a();
    }

    public T f() throws Exception {
        Class<T> cls = this.f263b;
        if (cls == null) {
            throw new IllegalStateException("Subclass has to provide service class or override createServiceInstance()");
        }
        try {
            return cls.getConstructor(ql.f.class).newInstance(i());
        } catch (NoSuchMethodException unused) {
            f.fine("Creating new service implementation instance with no-arg constructor: " + this.f263b.getName());
            return this.f263b.newInstance();
        }
    }

    public ql.f<T> i() {
        return this.a;
    }

    public void j() {
        f.fine("No service implementation instance available, initializing...");
        try {
            T tF = f();
            this.d = tF;
            PropertyChangeSupport propertyChangeSupportE = e(tF);
            this.e = propertyChangeSupportE;
            propertyChangeSupportE.addPropertyChangeListener(d(this.d));
        } catch (Exception e) {
            throw new RuntimeException("Could not initialize implementation: " + e, e);
        }
    }

    public void k() {
        try {
            if (this.f264c.tryLock(h(), TimeUnit.MILLISECONDS)) {
                if (f.isLoggable(Level.FINEST)) {
                    f.finest("Acquired lock");
                }
            } else {
                throw new RuntimeException("Failed to acquire lock in milliseconds: " + h());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to acquire lock:" + e);
        }
    }

    public void m() {
        if (f.isLoggable(Level.FINEST)) {
            f.finest("Releasing lock");
        }
        this.f264c.unlock();
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ") Implementation: " + this.d;
    }

    public void a(il.a<T> aVar) throws Exception {
        k();
        try {
            aVar.a(this);
        } finally {
            m();
        }
    }

    public PropertyChangeSupport b() {
        k();
        try {
            if (this.e == null) {
                j();
            }
            return this.e;
        } finally {
            m();
        }
    }

    public PropertyChangeSupport e(T t) throws Exception {
        Method methodF = om.d.f(t.getClass(), "propertyChangeSupport");
        if (methodF != null && PropertyChangeSupport.class.isAssignableFrom(methodF.getReturnType())) {
            f.fine("Service implementation instance offers PropertyChangeSupport, using that: " + t.getClass().getName());
            return (PropertyChangeSupport) methodF.invoke(t, new Object[0]);
        }
        f.fine("Creating new PropertyChangeSupport for service implementation: " + t.getClass().getName());
        return new PropertyChangeSupport(t);
    }

    public Collection<tl.d> g(String[] strArr) throws Exception {
        k();
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                String strTrim = str.trim();
                ql.m mVarH = i().h(strTrim);
                if (mVarH != null && mVarH.a().c()) {
                    tl.c cVarO = i().o(mVarH);
                    if (cVarO == null) {
                        f.warning("Ignoring evented state variable without accessor: " + strTrim);
                    } else {
                        arrayList.add(cVarO.c(mVarH, getImplementation()));
                    }
                } else {
                    f.fine("Ignoring unknown or non-evented state variable: " + strTrim);
                }
            }
            return arrayList;
        } finally {
            m();
        }
    }

    public Collection<tl.d> getCurrentState() throws Exception {
        k();
        try {
            Collection<tl.d> collectionL = l();
            if (collectionL != null) {
                f.fine("Obtained initial state variable values for event, skipping individual state variable accessors");
                m();
                return collectionL;
            }
            ArrayList arrayList = new ArrayList();
            for (ql.m mVar : i().i()) {
                if (mVar.a().c()) {
                    tl.c cVarO = i().o(mVar);
                    if (cVarO != null) {
                        arrayList.add(cVarO.c(mVar, getImplementation()));
                    } else {
                        throw new IllegalStateException("No accessor for evented state variable");
                    }
                }
            }
            m();
            return arrayList;
        } catch (Throwable th) {
            m();
            throw th;
        }
    }

    public T getImplementation() {
        k();
        try {
            if (this.d == null) {
                j();
            }
            return this.d;
        } finally {
            m();
        }
    }
}
