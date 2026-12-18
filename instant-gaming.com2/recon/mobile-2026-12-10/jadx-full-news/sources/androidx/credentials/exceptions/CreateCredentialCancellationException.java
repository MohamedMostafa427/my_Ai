package androidx.credentials.exceptions;

import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class CreateCredentialCancellationException extends CreateCredentialException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2899c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateCredentialCancellationException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ CreateCredentialCancellationException(CharSequence charSequence, int i10, f fVar) {
        this((i10 & 1) != 0 ? null : charSequence);
    }

    public CreateCredentialCancellationException(CharSequence charSequence) {
        super(com.google.android.gms.identitycredentials.CreateCredentialException.ERROR_TYPE_USER_CANCELED, charSequence);
    }
}
