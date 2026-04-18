package utils;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
public class LoggerHandler {

    private static final Logger logger=Logger.getLogger(LoggerHandler.class);
    static
    {
        String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String filename="logs/logfile_"+timeStamp+".log";
        try
        {
            PatternLayout pattern=new PatternLayout("[%p] %d %c %M -> %m%n");
            FileAppender fileappender=new FileAppender(pattern,filename,true);
            logger.addAppender(fileappender);
 
        }catch(Exception e)
        {
            logger.error("Unable to initialize file appender", e);
        }  
    }
    public static void info(String msg) {
        logger.info(msg);
    }
    public static void debug(String msg) {
        logger.debug(msg);
    }
    public static void error(String msg) {
        logger.error(msg);
    }
    public static void fatal(String msg) {
        logger.fatal(msg);
    }
    public static void warn(String msg) {
        logger.warn(msg);
    }
    public static void trace(String msg) {
        logger.trace(msg);
    }
 
    public static Logger createLog(String name) {
        throw new UnsupportedOperationException("Unimplemented method 'createLog'");
    }
 
}