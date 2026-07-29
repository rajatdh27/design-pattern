package logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Logger {
    // Stores the only instance of Logger
    private static Logger logger;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Private Constructor prevents creating a new object directly
    private Logger(){
        System.out.println("Initialising Object");
    }

    public static Logger getInstance(){
        if(logger==null){
            logger = new Logger();
        }else{
            System.out.println("Instance Already Exists");
        }
        return logger;
    }

    public void log(LogLevel level,String message){
        String timestamp = LocalDateTime.now().format(FORMATTER);
        System.out.println("[" + timestamp + "] ["+level+"] "+message);
    }

    public void info(String message){
        log(LogLevel.INFO,message);
    }
    public void debug(String message){
        log(LogLevel.DEBUG,message);
    }
    public void warn(String message){
        log(LogLevel.WARN,message);
    }
    public void error(String message){
        log(LogLevel.ERROR,message);
    }
}
