package Model.Enum;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public enum WebJSQueryLiteral {
    BODY_CONTENT_QUERY { // from class: Model.Enum.WebJSQueryLiteral.1
        @Override // java.lang.Enum
        public String toString() {
            return "document.querySelector('body').innerHTML";
        }
    },
    EXECUTE_2FA_UI_JS { // from class: Model.Enum.WebJSQueryLiteral.2
        @Override // java.lang.Enum
        public String toString() {
            return "displayTwoFactorField(); setLoginFieldsRequiredProperty(false); true;";
        }
    }
}
