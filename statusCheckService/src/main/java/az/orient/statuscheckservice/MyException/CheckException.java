package az.orient.statuscheckservice.MyException;

public class CheckException extends RuntimeException {

    private Integer code;

    public CheckException(Integer code,String message){
        super(message);
        this.code=code;
    }
    public Integer getCode(){
        return code;
    }
}
