package i9;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import kotlin.jvm.internal.k;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f13802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f13803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f13805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f13807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f13808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f13809k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f13810l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f13811m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f13812n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f13813o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ClassDiscriminatorMode f13814p;

    public c(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String prettyPrintIndent, boolean z16, boolean z17, String classDiscriminator, boolean z18, boolean z19, f fVar, boolean z20, boolean z21, boolean z22, ClassDiscriminatorMode classDiscriminatorMode) {
        k.f(prettyPrintIndent, "prettyPrintIndent");
        k.f(classDiscriminator, "classDiscriminator");
        k.f(classDiscriminatorMode, "classDiscriminatorMode");
        this.f13799a = z10;
        this.f13800b = z11;
        this.f13801c = z12;
        this.f13802d = z13;
        this.f13803e = z14;
        this.f13804f = z15;
        this.f13805g = prettyPrintIndent;
        this.f13806h = z16;
        this.f13807i = z17;
        this.f13808j = classDiscriminator;
        this.f13809k = z18;
        this.f13810l = z19;
        this.f13811m = z20;
        this.f13812n = z21;
        this.f13813o = z22;
        this.f13814p = classDiscriminatorMode;
    }

    public final boolean a() {
        return this.f13813o;
    }

    public final boolean b() {
        return this.f13809k;
    }

    public final boolean c() {
        return this.f13802d;
    }

    public final boolean d() {
        return this.f13812n;
    }

    public final String e() {
        return this.f13808j;
    }

    public final ClassDiscriminatorMode f() {
        return this.f13814p;
    }

    public final boolean g() {
        return this.f13806h;
    }

    public final boolean h() {
        return this.f13811m;
    }

    public final boolean i() {
        return this.f13799a;
    }

    public final boolean j() {
        return this.f13804f;
    }

    public final boolean k() {
        return this.f13800b;
    }

    public final f l() {
        return null;
    }

    public final boolean m() {
        return this.f13803e;
    }

    public final String n() {
        return this.f13805g;
    }

    public final boolean o() {
        return this.f13810l;
    }

    public final boolean p() {
        return this.f13807i;
    }

    public final boolean q() {
        return this.f13801c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f13799a + ", ignoreUnknownKeys=" + this.f13800b + ", isLenient=" + this.f13801c + ", allowStructuredMapKeys=" + this.f13802d + ", prettyPrint=" + this.f13803e + ", explicitNulls=" + this.f13804f + ", prettyPrintIndent='" + this.f13805g + "', coerceInputValues=" + this.f13806h + ", useArrayPolymorphism=" + this.f13807i + ", classDiscriminator='" + this.f13808j + "', allowSpecialFloatingPointValues=" + this.f13809k + ", useAlternativeNames=" + this.f13810l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f13811m + ", allowTrailingComma=" + this.f13812n + ", allowComments=" + this.f13813o + ", classDiscriminatorMode=" + this.f13814p + ')';
    }

    public /* synthetic */ c(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, f fVar, boolean z20, boolean z21, boolean z22, ClassDiscriminatorMode classDiscriminatorMode, int i10, kotlin.jvm.internal.f fVar2) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? false : z17, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "type" : str2, (i10 & 1024) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & BlockstoreClient.MAX_SIZE) != 0 ? null : fVar, (i10 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? false : z20, (i10 & 16384) != 0 ? false : z21, (i10 & 32768) != 0 ? false : z22, (i10 & 65536) != 0 ? ClassDiscriminatorMode.POLYMORPHIC : classDiscriminatorMode);
    }
}
