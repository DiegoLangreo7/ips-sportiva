package ips.util;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.appender.FileAppender;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.core.layout.PatternLayout;

public class LoggerUtil {
    public static final String DEFAULT_USER = "unlogin";
    private static LoggerUtil instance;
    private static String usuario = DEFAULT_USER;
    private static Logger logger;

    private LoggerUtil() {}

    public static LoggerUtil getInstance() {
        if (instance == null) {
            synchronized (LoggerUtil.class) {
                if (instance == null) {
                    instance = new LoggerUtil();
                }
            }
        }
        return instance;
    }

    private static Logger createLogger(String userName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH_mm_ss"));
        String logFileName = "src/main/resources/logs/" + userName + timestamp + ".log";

        LoggerContext context = (LoggerContext) LogManager.getContext(false);
        Configuration config = context.getConfiguration();
        LoggerConfig loggerConfig = config.getLoggerConfig(LogManager.ROOT_LOGGER_NAME);

        loggerConfig.getAppenders().forEach((name, appender) -> {
            loggerConfig.removeAppender(name);
            appender.stop();
        });

        PatternLayout layout = PatternLayout.newBuilder()
                .withPattern("[%d{yyyy-MM-dd HH:mm:ss}] [%t] [%p] - %m%n")
                .build();

        FileAppender appender = FileAppender.newBuilder()
                .setName(userName + "Appender")
                .withFileName(Paths.get(logFileName).toString())
                .withAppend(true)
                .setLayout(layout)
                .build();

        appender.start();

        loggerConfig.addAppender(appender, null, null);
        context.updateLoggers();

        return LogManager.getLogger(LoggerUtil.class);
    }

    public synchronized void log(String message) {
    	if(logger==null) return;
        String logMessage = "[" + usuario + "] " + message;
        logger.info(logMessage);
    }

    public void logLectura(String tabla, String info) {
        log("Acceso de tipo lectura a la tabla " + tabla + ". " + info);
    }

    public void logEscritura(String tabla, String info) {
        log("Acceso de tipo escritura a la tabla " + tabla + ". " + info);
    }

    public static synchronized void setUsuario(String nombreUsuario) {
        if (nombreUsuario != null && !nombreUsuario.isBlank()) {
            usuario = nombreUsuario;
        } else {
            usuario = DEFAULT_USER;
        }
        logger = createLogger(usuario);
    }
}
