public class tryCatch {
    public void validate(int age){
        if(age<18){
            throw new ArithmeticException("Not valid age to vote");
        }else{
            System.out.println("Eligible to vote");
        }
    }
    public static void main(String[] args){
        try{
            tryCatch obj = new tryCatch();
            obj.validate(16);
        }catch(ArithmeticException e){
            System.out.println("Exception caught: " + e.getMessage());
        }finally{
            System.out.println("Execution completed");
        }
    }
}
