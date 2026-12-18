package org.bouncycastle.x509;

import java.security.cert.CertPath;
import org.bouncycastle.i18n.LocalizedException;

/* JADX INFO: loaded from: classes2.dex */
public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath;
    private int index;
}
