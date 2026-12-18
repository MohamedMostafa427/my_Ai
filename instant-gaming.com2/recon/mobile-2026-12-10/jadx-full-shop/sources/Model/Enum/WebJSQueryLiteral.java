package Model.Enum;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
