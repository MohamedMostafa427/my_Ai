package u3;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17603a = new b();

    private b() {
    }

    private final boolean a(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            String strD = new Regex("\\s").d(d.k(textView), "");
            int length = strD.length();
            if (length >= 12 && length <= 19) {
                int i10 = 0;
                boolean z10 = false;
                for (int i11 = length - 1; -1 < i11; i11--) {
                    char cCharAt = strD.charAt(i11);
                    if (!Character.isDigit(cCharAt)) {
                        return false;
                    }
                    int iD = kotlin.text.a.d(cCharAt);
                    if (z10 && (iD = iD * 2) > 9) {
                        iD = (iD % 10) + 1;
                    }
                    i10 += iD;
                    z10 = !z10;
                }
                if (i10 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean b(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 32) {
                return true;
            }
            String strK = d.k(textView);
            if (strK != null && strK.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(strK).matches();
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean c(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean d(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 96;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean e(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 3;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    private final boolean f(TextView textView) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 112;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final boolean g(View view) {
        if (m4.a.c(b.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            b bVar = f17603a;
            return bVar.c((TextView) view) || bVar.a((TextView) view) || bVar.d((TextView) view) || bVar.f((TextView) view) || bVar.e((TextView) view) || bVar.b((TextView) view);
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return false;
        }
    }
}
