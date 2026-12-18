package u3;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17618a = new b();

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
            if (strK.length() == 0) {
                return false;
            }
            return Patterns.EMAIL_ADDRESS.matcher(strK).matches();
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
            b bVar = f17618a;
            return bVar.c((TextView) view) || bVar.a((TextView) view) || bVar.d((TextView) view) || bVar.f((TextView) view) || bVar.e((TextView) view) || bVar.b((TextView) view);
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return false;
        }
    }
}
