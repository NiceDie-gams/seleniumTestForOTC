package api;

public enum OtcEndpoints {
    BASE_URL("https://otc.ru/");

    private final String inner;

    OtcEndpoints(String inner){
        this.inner = inner;
    }

    public String getInner(){
        return this.inner;
    }
}
