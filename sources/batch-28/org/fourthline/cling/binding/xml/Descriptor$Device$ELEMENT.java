package org.fourthline.cling.binding.xml;

import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public enum Descriptor$Device$ELEMENT {
    root,
    specVersion,
    major,
    minor,
    URLBase,
    device,
    UDN,
    X_DLNADOC,
    X_DLNACAP,
    ProductCap,
    X_ProductCap,
    deviceType,
    friendlyName,
    manufacturer,
    manufacturerURL,
    modelDescription,
    modelName,
    modelNumber,
    modelURL,
    presentationURL,
    UPC,
    serialNumber,
    iconList,
    icon,
    width,
    height,
    depth,
    url,
    mimetype,
    serviceList,
    service,
    serviceType,
    serviceId,
    SCPDURL,
    controlURL,
    eventSubURL,
    deviceList;

    public static Descriptor$Device$ELEMENT valueOrNullOf(String str) {
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public boolean equals(Node node) {
        return toString().equals(node.getLocalName());
    }
}
