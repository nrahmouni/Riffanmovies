package com.google.protobuf;

import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {
    private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();

    private MessageType checkMessageInitialized(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw newUninitializedMessageException(messagetype).asInvalidProtocolBufferException().setUnfinishedMessage(messagetype);
    }

    private UninitializedMessageException newUninitializedMessageException(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite ? ((AbstractMessageLite) messagetype).newUninitializedMessageException() : new UninitializedMessageException(messagetype);
    }

    /* JADX INFO: renamed from: parseDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m14parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m28parsePartialDelimitedFrom(inputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m28parsePartialDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return (MessageType) m33parsePartialFrom((InputStream) new AbstractMessageLite.Builder.a(inputStream, CodedInputStream.readRawVarint32(i, inputStream)), extensionRegistryLite);
        } catch (IOException e) {
            throw new InvalidProtocolBufferException(e);
        }
    }

    /* JADX INFO: renamed from: parseDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m13parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m14parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialDelimitedFrom, reason: from bridge method before code generation */
    public MessageType m27parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m28parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m31parsePartialFrom(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
        return (MessageType) parsePartialFrom(codedInputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m30parsePartialFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
            MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
            try {
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return messagetype;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messagetype);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m18parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized((MessageLite) parsePartialFrom(codedInputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m17parseFrom(CodedInputStream codedInputStream) throws InvalidProtocolBufferException {
        return (MessageType) m18parseFrom(codedInputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m16parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m30parsePartialFrom(byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m15parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessageType) m16parseFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m29parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MessageType) m30parsePartialFrom(byteString, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m22parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(byteBuffer);
            MessageLite messageLite = (MessageLite) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
            try {
                codedInputStreamNewInstance.checkLastTagWas(0);
                return (MessageType) checkMessageInitialized(messageLite);
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messageLite);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m36parsePartialFrom(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        try {
            CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, i, i2);
            MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
            try {
                codedInputStreamNewInstance.checkLastTagWas(0);
                return messagetype;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(messagetype);
            }
        } catch (InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m35parsePartialFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return (MessageType) m36parsePartialFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m21parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MessageType) m22parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m37parsePartialFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m36parsePartialFrom(bArr, 0, bArr.length, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m25parseFrom(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m36parsePartialFrom(bArr, i, i2, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m34parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) m36parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m24parseFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return (MessageType) m25parseFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m33parsePartialFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
        MessageType messagetype = (MessageType) parsePartialFrom(codedInputStreamNewInstance, extensionRegistryLite);
        try {
            codedInputStreamNewInstance.checkLastTagWas(0);
            return messagetype;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(messagetype);
        }
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m26parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m25parseFrom(bArr, 0, bArr.length, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m23parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MessageType) m26parseFrom(bArr, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m20parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) checkMessageInitialized(m33parsePartialFrom(inputStream, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: parseFrom, reason: from bridge method before code generation */
    public MessageType m19parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m20parseFrom(inputStream, EMPTY_REGISTRY);
    }

    /* JADX INFO: renamed from: parsePartialFrom, reason: from bridge method before code generation */
    public MessageType m32parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) m33parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }
}
