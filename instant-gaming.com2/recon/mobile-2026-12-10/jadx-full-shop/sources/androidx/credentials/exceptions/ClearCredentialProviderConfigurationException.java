package androidx.credentials.exceptions;

import com.google.android.gms.identitycredentials.ClearCredentialStateException;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ClearCredentialProviderConfigurationException extends ClearCredentialException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2891c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClearCredentialProviderConfigurationException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ClearCredentialProviderConfigurationException(CharSequence charSequence, int i10, f fVar) {
        this((i10 & 1) != 0 ? null : charSequence);
    }

    public ClearCredentialProviderConfigurationException(CharSequence charSequence) {
        super(ClearCredentialStateException.ERROR_TYPE_PROVIDER_CONFIGURATION, charSequence);
    }
}
