package jl;

import il.j;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.action.ActionCancelledException;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: compiled from: AbstractActionExecutor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a implements c {
    public static Logger b = Logger.getLogger(a.class.getName());
    public Map<ActionArgument<ql.f>, tl.c> a;

    /* JADX INFO: renamed from: jl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractActionExecutor.java */
    public class C0011a implements il.a {
        public final /* synthetic */ d a;

        public C0011a(d dVar) {
            this.a = dVar;
        }

        public void a(j jVar) throws Exception {
            a.this.b(this.a, jVar.getImplementation());
        }

        public String toString() {
            return "Action invocation: " + this.a.a();
        }
    }

    public a() {
        this.a = new HashMap();
    }

    public abstract void b(d<ql.f> dVar, Object obj) throws Exception;

    public void a(d<ql.f> dVar) {
        b.fine("Invoking on local service: " + dVar);
        ql.f fVar = (ql.f) dVar.a().g();
        try {
            if (fVar.q() == null) {
                throw new IllegalStateException("Service has no implementation factory, can't get service instance");
            }
            fVar.q().a(new C0011a(dVar));
        } catch (InterruptedException e) {
            Logger logger = b;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                b.fine("InterruptedException thrown by service, wrapping in invocation and returning: " + e);
                b.log(level, "Exception root cause: ", om.a.a(e));
            }
            dVar.i(new ActionCancelledException(e));
        } catch (ActionException e2) {
            Logger logger2 = b;
            Level level2 = Level.FINE;
            if (logger2.isLoggable(level2)) {
                b.fine("ActionException thrown by service, wrapping in invocation and returning: " + e2);
                b.log(level2, "Exception root cause: ", om.a.a(e2));
            }
            dVar.i(e2);
        } catch (Throwable th) {
            Throwable thA = om.a.a(th);
            Logger logger3 = b;
            Level level3 = Level.FINE;
            if (logger3.isLoggable(level3)) {
                b.fine("Execution has thrown, wrapping root cause in ActionException and returning: " + th);
                b.log(level3, "Exception root cause: ", thA);
            }
            dVar.i(new ActionException(ErrorCode.ACTION_FAILED, thA.getMessage() != null ? thA.getMessage() : thA.toString(), thA));
        }
    }

    public Map<ActionArgument<ql.f>, tl.c> c() {
        return this.a;
    }

    public a(Map<ActionArgument<ql.f>, tl.c> map) {
        new HashMap();
        this.a = map;
    }

    public Object d(org.fourthline.cling.model.meta.a<ql.f> aVar, Object obj) throws Exception {
        int length = aVar.f().length;
        Object[] objArr = new Object[length];
        b.fine("Attempting to retrieve output argument values using accessor: " + length);
        ActionArgument[] actionArgumentArrF = aVar.f();
        int length2 = actionArgumentArrF.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            ActionArgument actionArgument = actionArgumentArrF[i];
            b.finer("Calling acccessor method for: " + actionArgument);
            tl.c cVar = c().get(actionArgument);
            if (cVar != null) {
                b.fine("Calling accessor to read output argument value: " + cVar);
                objArr[i2] = cVar.b(obj);
                i++;
                i2++;
            } else {
                throw new IllegalStateException("No accessor bound for: " + actionArgument);
            }
        }
        if (length == 1) {
            return objArr[0];
        }
        if (length <= 0) {
            return null;
        }
        return objArr;
    }

    public void e(d<ql.f> dVar, ActionArgument<ql.f> actionArgument, Object obj) throws ActionException {
        ql.f fVar = (ql.f) dVar.a().g();
        if (obj != null) {
            try {
                if (fVar.t(obj)) {
                    b.fine("Result of invocation matches convertible type, setting toString() single output argument value");
                    dVar.m(new b(actionArgument, obj.toString()));
                } else {
                    b.fine("Result of invocation is Object, setting single output argument value");
                    dVar.m(new b(actionArgument, obj));
                }
                return;
            } catch (InvalidValueException e) {
                throw new ActionException(ErrorCode.ARGUMENT_VALUE_INVALID, "Wrong type or invalid value for '" + actionArgument.e() + "': " + e.getMessage(), e);
            }
        }
        b.fine("Result of invocation is null, not setting any output argument value(s)");
    }
}
