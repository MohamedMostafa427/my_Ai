package org.bouncycastle.i18n;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MissingEntryException extends RuntimeException {
    private String debugMsg;
    protected final String key;
    protected final ClassLoader loader;
    protected final Locale locale;
    protected final String resource;
}
