package domain;

public class PaymenteResult {
    private boolean sucess;
    private String authCode;

    public PaymenteResult(boolean sucess, String authCode){
        if(sucess &&(authCode == null || authCode.isEmpty())){
            throw new IllegalArgumentException("Auth code must be provided for successful payments.");
        }
        this.sucess = sucess;
        this.authCode = authCode;
    }

    public boolean isSucess(){
        return sucess;
    }

    public String getAuthCode(){
        return authCode;
    }

    
}
