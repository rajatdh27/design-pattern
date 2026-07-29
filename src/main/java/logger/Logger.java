package logger;
public class Logger {
    // Stores the only instance of Logger
    private Logger logger;

    // Private Constructor prevents creating a new object directly
    private Logger(){
        System.out.println("Initialising Object");
    }

    public Logger getInstanceOf(){
        if(logger==null){
            logger = new Logger();
        }else{
            System.out.println("Initialising Object");
        }
        return logger;
    }

    public void log(String message){
        System.out.println("Message: "+message);
    }
}
