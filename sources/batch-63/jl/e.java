package jl;

import il.l;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.ErrorCode;

/* JADX INFO: compiled from: MethodActionExecutor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e extends a {
    public static Logger d = Logger.getLogger(e.class.getName());
    public Method c;

    /* JADX WARN: Code duplicated, block: B:24:0x00cd */
    /* JADX WARN: Code duplicated, block: B:26:0x00d3 */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00d3, please report this as an issue */
    public void b(d<ql.f> dVar, Object obj) throws Exception {
        Object objK;
        boolean z;
        ActionArgument[] actionArgumentArrF;
        Object[] objArrF = f(dVar, this.c);
        if (!dVar.a().i()) {
            d.fine("Calling local service method with no output arguments: " + this.c);
            om.d.k(this.c, obj, objArrF);
            return;
        }
        boolean zEquals = this.c.getReturnType().equals(Void.TYPE);
        d.fine("Calling local service method with output arguments: " + this.c);
        if (!zEquals) {
            if (g(dVar)) {
                d.fine("Action method is not void, calling declared accessor(s) on returned instance to retrieve ouput argument(s)");
                objK = d(dVar.a(), om.d.k(this.c, obj, objArrF));
            } else {
                d.fine("Action method is not void, using returned value as (single) output argument");
                objK = om.d.k(this.c, obj, objArrF);
                z = false;
            }
            actionArgumentArrF = dVar.a().f();
            if (z || !(objK instanceof Object[])) {
                if (actionArgumentArrF.length == 1) {
                    e(dVar, actionArgumentArrF[0], objK);
                    return;
                }
                throw new ActionException(ErrorCode.ACTION_FAILED, "Method return does not match required number of output arguments: " + actionArgumentArrF.length);
            }
            Object[] objArr = (Object[]) objK;
            d.fine("Accessors returned Object[], setting output argument values: " + objArr.length);
            for (int i = 0; i < actionArgumentArrF.length; i++) {
                e(dVar, actionArgumentArrF[i], objArr[i]);
            }
            return;
        }
        d.fine("Action method is void, calling declared accessors(s) on service instance to retrieve ouput argument(s)");
        om.d.k(this.c, obj, objArrF);
        objK = d(dVar.a(), obj);
        z = true;
        actionArgumentArrF = dVar.a().f();
        if (z) {
        }
        if (actionArgumentArrF.length == 1) {
            e(dVar, actionArgumentArrF[0], objK);
            return;
        }
        throw new ActionException(ErrorCode.ACTION_FAILED, "Method return does not match required number of output arguments: " + actionArgumentArrF.length);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0164 */
    public Object[] f(d<ql.f> dVar, Method method) throws ActionException {
        char c;
        ql.f fVar = (ql.f) dVar.a().g();
        ArrayList arrayList = new ArrayList();
        ActionArgument[] actionArgumentArrC = dVar.a().c();
        int length = actionArgumentArrC.length;
        char c2 = 0;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ActionArgument actionArgument = actionArgumentArrC[i];
            Class<?> cls = method.getParameterTypes()[i2];
            l lVarE = dVar.e(actionArgument);
            if (cls.isPrimitive() && (lVarE == null || lVarE.toString().length() == 0)) {
                throw new ActionException(ErrorCode.ARGUMENT_VALUE_INVALID, "Primitive action method argument '" + actionArgument.e() + "' requires input value, can't be null or empty string");
            }
            if (lVarE == null) {
                arrayList.add(i2, null);
                c = c2;
                i2++;
            } else {
                String string = lVarE.toString();
                if (string.length() <= 0 || !fVar.s(cls) || cls.isEnum()) {
                    c = c2;
                    arrayList.add(i2, lVarE.b());
                    i2++;
                } else {
                    try {
                        Class<?>[] clsArr = new Class[1];
                        clsArr[c2] = String.class;
                        Constructor<?> constructor = cls.getConstructor(clsArr);
                        d.finer("Creating new input argument value instance with String.class constructor of type: " + cls);
                        c = 0;
                        Object[] objArr = {string};
                        int i3 = i2 + 1;
                        arrayList.add(i2, constructor.newInstance(objArr));
                        i2 = i3;
                    } catch (Exception e) {
                        d.warning("Error preparing action method call: " + method);
                        d.warning("Can't convert input argument string to desired type of '" + actionArgument.e() + "': " + e);
                        throw new ActionException(ErrorCode.ARGUMENT_VALUE_INVALID, "Can't convert input argument string to desired type of '" + actionArgument.e() + "': " + e);
                    }
                }
            }
            i++;
            c2 = c;
        }
        if (method.getParameterTypes().length > 0 && rl.c.class.isAssignableFrom(method.getParameterTypes()[method.getParameterTypes().length - 1])) {
            if (dVar instanceof g) {
                g gVar = (g) dVar;
                if (gVar.o() != null) {
                    d.finer("Providing remote client info as last action method input argument: " + method);
                    arrayList.add(i2, gVar.o());
                } else {
                    arrayList.add(i2, null);
                }
            } else {
                arrayList.add(i2, null);
            }
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }

    public e(Map<ActionArgument<ql.f>, tl.c> map, Method method) {
        super(map);
        this.c = method;
    }

    public boolean g(d<ql.f> dVar) {
        for (ActionArgument actionArgument : dVar.a().f()) {
            if (c().get(actionArgument) != null) {
                return true;
            }
        }
        return false;
    }
}
