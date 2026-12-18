package xl;

import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.action.ActionCancelledException;
import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingAction.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f extends vl.g<ml.f, ml.e> {
    public static final Logger f = Logger.getLogger(f.class.getName());
    public final jl.d e;

    public f(bl.b bVar, jl.d dVar, URL url) {
        super(bVar, new ml.f(dVar, url));
        this.e = dVar;
    }

    public void h(ml.e eVar) throws ActionException {
        try {
            f.fine("Received response for outgoing call, reading SOAP response body: " + eVar);
            c().getConfiguration().k().a(eVar, this.e);
        } catch (UnsupportedDataException e) {
            Logger logger = f;
            logger.fine("Error reading SOAP body: " + e);
            logger.log(Level.FINE, "Exception root cause: ", om.a.a(e));
            throw new ActionException(ErrorCode.ACTION_FAILED, "Error reading SOAP response message. " + e.getMessage(), false);
        }
    }

    public void i(ml.e eVar) throws ActionException {
        try {
            f.fine("Received response with Internal Server Error, reading SOAP failure message");
            c().getConfiguration().k().a(eVar, this.e);
        } catch (UnsupportedDataException e) {
            Logger logger = f;
            logger.fine("Error reading SOAP body: " + e);
            logger.log(Level.FINE, "Exception root cause: ", om.a.a(e));
            throw new ActionException(ErrorCode.ACTION_FAILED, "Error reading SOAP response failure message. " + e.getMessage(), false);
        }
    }

    public ml.e l(ml.f fVar) throws RouterException {
        ActionException e;
        ql.a aVarD = this.e.a().g().d();
        Logger logger = f;
        logger.fine("Sending outgoing action call '" + this.e.a().d() + "' to remote service of: " + aVarD);
        ml.e eVar = null;
        try {
            org.fourthline.cling.model.message.c cVarM = m(fVar);
            if (cVarM == null) {
                logger.fine("No connection or no no response received, returning null");
                this.e.i(new ActionException(ErrorCode.ACTION_FAILED, "Connection error or no response received"));
                return null;
            }
            ml.e eVar2 = new ml.e(cVarM);
            try {
                if (!eVar2.u()) {
                    if (eVar2.v()) {
                        i(eVar2);
                    } else {
                        h(eVar2);
                    }
                    return eVar2;
                }
                logger.fine("Response was a non-recoverable failure: " + eVar2);
                throw new ActionException(ErrorCode.ACTION_FAILED, "Non-recoverable remote execution failure: " + ((UpnpResponse) eVar2.k()).c());
            } catch (ActionException e2) {
                e = e2;
                eVar = eVar2;
                f.fine("Remote action invocation failed, returning Internal Server Error message: " + e.getMessage());
                this.e.i(e);
                return (eVar == null || !((UpnpResponse) eVar.k()).f()) ? new ml.e(new UpnpResponse(UpnpResponse.Status.INTERNAL_SERVER_ERROR)) : eVar;
            }
        } catch (ActionException e3) {
            e = e3;
        }
    }

    public org.fourthline.cling.model.message.c m(ml.f fVar) throws ActionException, RouterException {
        try {
            Logger logger = f;
            logger.fine("Writing SOAP request body of: " + fVar);
            c().getConfiguration().k().b(fVar, this.e);
            logger.fine("Sending SOAP body of message as stream to remote device");
            return c().c().c(fVar);
        } catch (UnsupportedDataException e) {
            Logger logger2 = f;
            Level level = Level.FINE;
            if (logger2.isLoggable(level)) {
                logger2.fine("Error writing SOAP body: " + e);
                logger2.log(level, "Exception root cause: ", om.a.a(e));
            }
            throw new ActionException(ErrorCode.ACTION_FAILED, "Error writing request message. " + e.getMessage());
        } catch (RouterException e2) {
            Throwable thA = om.a.a(e2);
            if (!(thA instanceof InterruptedException)) {
                throw e2;
            }
            Logger logger3 = f;
            if (logger3.isLoggable(Level.FINE)) {
                logger3.fine("Sending action request message was interrupted: " + thA);
            }
            throw new ActionCancelledException((InterruptedException) thA);
        }
    }

    /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
    public ml.e d() throws RouterException {
        return l((ml.f) e());
    }
}
