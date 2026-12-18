package androidx.credentials.exceptions.publickeycredential;

import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SignalCredentialSecurityException extends SignalCredentialStateException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2918c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SignalCredentialSecurityException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ SignalCredentialSecurityException(CharSequence charSequence, int i10, f fVar) {
        this((i10 & 1) != 0 ? null : charSequence);
    }

    public SignalCredentialSecurityException(CharSequence charSequence) {
        super("androidx.credentials.SignalCredentialStateException.TYPE_SECURITY", charSequence);
    }
}
