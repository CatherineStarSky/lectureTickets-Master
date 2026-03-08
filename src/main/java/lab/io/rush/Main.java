package lab.io.rush;

import java.io.File;

import org.apache.catalina.startup.Tomcat;

/**
 * 可直接运行的入口类，使用嵌入式 Tomcat 启动 Web 应用。
 * 
 * 推荐运行方式：Maven 中执行 tomcat7:run（避免 IDEA 直接运行 Main 时的类加载器冲突）
 * 或先 mvn package，再运行 Main.main()
 * 
 * 运行前请先执行: mvn package 或 mvn war:exploded
 */
public class Main {

    private static final int PORT = 8080;
    private static final String CONTEXT_PATH = "/moana";

    public static void main(String[] args) throws Exception {
        String baseDir = System.getProperty("user.dir");
        File warDir = new File(baseDir, "target/moana");
        File warFile = new File(baseDir, "target/moana.war");

        File docBase = (warDir.exists() && warDir.isDirectory()) ? warDir
                : warFile.exists() ? warFile : null;
        if (docBase == null) {
            System.err.println("未找到部署目录，请先执行: mvn package");
            System.err.println("当前工作目录: " + baseDir);
            System.exit(1);
            return;
        }

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(PORT);
        tomcat.getConnector();
        tomcat.addWebapp(CONTEXT_PATH, docBase.getAbsolutePath());

        tomcat.start();
        System.out.println("应用已启动，访问: http://localhost:" + PORT + CONTEXT_PATH + "/index.jsp");
        tomcat.getServer().await();
    }
}
