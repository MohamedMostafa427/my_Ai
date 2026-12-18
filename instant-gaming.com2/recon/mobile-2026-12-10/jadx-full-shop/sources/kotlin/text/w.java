package kotlin.text;

import java.util.NoSuchElementException;
import kotlin.random.Random;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w extends v {
    public static String N0(String str, int i10) {
        kotlin.jvm.internal.j.f(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(r8.g.d(i10, str.length()));
            kotlin.jvm.internal.j.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char O0(CharSequence charSequence) {
        kotlin.jvm.internal.j.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(u.V(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char P0(CharSequence charSequence, Random random) {
        kotlin.jvm.internal.j.f(charSequence, "<this>");
        kotlin.jvm.internal.j.f(random, "random");
        if (charSequence.length() != 0) {
            return charSequence.charAt(random.e(charSequence.length()));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String Q0(String str, int i10) {
        kotlin.jvm.internal.j.f(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, r8.g.d(i10, str.length()));
            kotlin.jvm.internal.j.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
