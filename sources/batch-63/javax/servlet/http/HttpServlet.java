package javax.servlet.http;

import gh.p;
import gh.t;
import hh.a;
import hh.c;
import hh.l;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.ResourceBundle;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class HttpServlet extends GenericServlet {
    public static ResourceBundle c = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");

    public final Method[] a(Class<? extends HttpServlet> cls) {
        Method[] methodArr = null;
        while (!cls.equals(HttpServlet.class)) {
            Method[] declaredMethods = cls.getDeclaredMethods();
            if (methodArr == null || methodArr.length <= 0) {
                methodArr = declaredMethods;
            } else {
                Method[] methodArr2 = new Method[declaredMethods.length + methodArr.length];
                System.arraycopy(declaredMethods, 0, methodArr2, 0, declaredMethods.length);
                System.arraycopy(methodArr, 0, methodArr2, declaredMethods.length, methodArr.length);
                methodArr = methodArr2;
            }
            cls = cls.getSuperclass();
        }
        return methodArr != null ? methodArr : new Method[0];
    }

    public long getLastModified(a aVar) {
        return -1L;
    }

    public void service(a aVar, c cVar) throws ServletException, IOException {
        String method = aVar.getMethod();
        if (method.equals("GET")) {
            long lastModified = getLastModified(aVar);
            if (lastModified == -1) {
                doGet(aVar, cVar);
                return;
            } else if (aVar.u("If-Modified-Since") >= lastModified) {
                cVar.k(304);
                return;
            } else {
                b(cVar, lastModified);
                doGet(aVar, cVar);
                return;
            }
        }
        if (method.equals("HEAD")) {
            b(cVar, getLastModified(aVar));
            doHead(aVar, cVar);
            return;
        }
        if (method.equals("POST")) {
            doPost(aVar, cVar);
            return;
        }
        if (method.equals("PUT")) {
            doPut(aVar, cVar);
            return;
        }
        if (method.equals("DELETE")) {
            doDelete(aVar, cVar);
            return;
        }
        if (method.equals("OPTIONS")) {
            doOptions(aVar, cVar);
        } else if (method.equals("TRACE")) {
            doTrace(aVar, cVar);
        } else {
            cVar.m(501, MessageFormat.format(c.getString("http.method_not_implemented"), method));
        }
    }

    public final void b(c cVar, long j2) {
        if (!cVar.i("Last-Modified") && j2 >= 0) {
            cVar.d("Last-Modified", j2);
        }
    }

    public void doHead(a aVar, c cVar) throws ServletException, IOException {
        l lVar = new l(cVar);
        doGet(aVar, lVar);
        lVar.t();
    }

    public void doTrace(a aVar, c cVar) throws ServletException, IOException {
        StringBuilder sb = new StringBuilder("TRACE ");
        sb.append(aVar.v());
        sb.append(" ");
        sb.append(aVar.getProtocol());
        Enumeration enumerationK = aVar.k();
        while (enumerationK.hasMoreElements()) {
            String str = (String) enumerationK.nextElement();
            sb.append("\r\n");
            sb.append(str);
            sb.append(": ");
            sb.append(aVar.m(str));
        }
        sb.append("\r\n");
        int length = sb.length();
        cVar.l("message/http");
        cVar.p(length);
        cVar.e().b(sb.toString());
    }

    public void doDelete(a aVar, c cVar) throws ServletException, IOException {
        String protocol = aVar.getProtocol();
        String string = c.getString("http.method_delete_not_supported");
        if (protocol.endsWith("1.1")) {
            cVar.m(405, string);
        } else {
            cVar.m(400, string);
        }
    }

    public void doGet(a aVar, c cVar) throws ServletException, IOException {
        String protocol = aVar.getProtocol();
        String string = c.getString("http.method_get_not_supported");
        if (protocol.endsWith("1.1")) {
            cVar.m(405, string);
        } else {
            cVar.m(400, string);
        }
    }

    public void doOptions(a aVar, c cVar) throws ServletException, IOException {
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (Method method : a(getClass())) {
            String name = method.getName();
            if (name.equals("doGet")) {
                z = true;
                z2 = true;
            } else if (name.equals("doPost")) {
                z3 = true;
            } else if (name.equals("doPut")) {
                z4 = true;
            } else if (name.equals("doDelete")) {
                z5 = true;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("GET");
        }
        if (z2) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("HEAD");
        }
        if (z3) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("POST");
        }
        if (z4) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("PUT");
        }
        if (z5) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("DELETE");
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("TRACE");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("OPTIONS");
        cVar.j("Allow", sb.toString());
    }

    public void doPost(a aVar, c cVar) throws ServletException, IOException {
        String protocol = aVar.getProtocol();
        String string = c.getString("http.method_post_not_supported");
        if (protocol.endsWith("1.1")) {
            cVar.m(405, string);
        } else {
            cVar.m(400, string);
        }
    }

    public void doPut(a aVar, c cVar) throws ServletException, IOException {
        String protocol = aVar.getProtocol();
        String string = c.getString("http.method_put_not_supported");
        if (protocol.endsWith("1.1")) {
            cVar.m(405, string);
        } else {
            cVar.m(400, string);
        }
    }

    public void service(p pVar, t tVar) throws ServletException, IOException {
        if ((pVar instanceof a) && (tVar instanceof c)) {
            service((a) pVar, (c) tVar);
            return;
        }
        throw new ServletException("non-HTTP request or response");
    }
}
