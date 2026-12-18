package androidx.credentials.exceptions;

import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class GetCredentialCancellationException extends GetCredentialException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2901c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetCredentialCancellationException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ GetCredentialCancellationException(CharSequence charSequence, int i10, f fVar) {
        this((i10 & 1) != 0 ? null : charSequence);
    }

    public GetCredentialCancellationException(CharSequence charSequence) {
        super(com.google.android.gms.identitycredentials.GetCredentialException.ERROR_TYPE_USER_CANCELED, charSequence);
    }
}
