package ml;

import org.fourthline.cling.model.action.ActionException;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.types.ErrorCode;
import pl.x;
import ul.u;

/* JADX INFO: compiled from: IncomingActionRequestMessage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends org.fourthline.cling.model.message.b implements b {
    public final org.fourthline.cling.model.meta.a h;
    public final String i;

    @Override // ml.a
    public String a() {
        return this.i;
    }

    public org.fourthline.cling.model.meta.a y() {
        return this.h;
    }

    public d(org.fourthline.cling.model.message.b bVar, ql.f fVar) throws ActionException {
        super(bVar);
        x xVar = (x) j().r(UpnpHeader.Type.SOAPACTION, x.class);
        if (xVar != null) {
            u uVar = (u) xVar.b();
            org.fourthline.cling.model.meta.a aVarA = fVar.a(uVar.a());
            this.h = aVarA;
            if (aVarA != null) {
                if (!"QueryStateVariable".equals(uVar.a()) && !fVar.g().c(uVar.c())) {
                    throw new ActionException(ErrorCode.INVALID_ACTION, "Service doesn't support the requested service version");
                }
                this.i = uVar.d();
                return;
            }
            throw new ActionException(ErrorCode.INVALID_ACTION, "Service doesn't implement action: " + uVar.a());
        }
        throw new ActionException(ErrorCode.INVALID_ACTION, "Missing SOAP action header");
    }
}
