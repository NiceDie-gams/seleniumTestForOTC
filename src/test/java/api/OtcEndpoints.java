package api;

public enum OtcEndpoints {
    BASE_URL("https://otc.ru/"),
    SEARCH_CITY("Краснодар"),
    SEARCH_PRODUCT("Принтер");

    private final String inner;

    OtcEndpoints(String inner){
        this.inner = inner;
    }

    public String getInner(){
        return this.inner;
    }
}
