package c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static String a(String str) {
        int iLastIndexOf;
        return (str.isEmpty() || (iLastIndexOf = str.lastIndexOf(".")) <= 0 || iLastIndexOf >= str.length() + (-1)) ? "pdf" : str.substring(iLastIndexOf + 1).toLowerCase();
    }
}
