package com.overview;

import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.core.StandardContext;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;
import java.io.IOException;

public class SpringMvcOverviewApplication {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        // Deploy a web app at context path "" (i.e. http://localhost:8080/)
        // using src/main/webapp as its root, just like an unpacked WAR
        StandardContext ctx = (StandardContext)
                tomcat.addWebapp("", new File("src/main/webapp").getAbsolutePath());

        // Make our compiled classes visible as WEB-INF/classes,
        // so Tomcat scans them for @WebServlet (as it would inside a WAR)
        WebResourceRoot resources = new StandardRoot(ctx);
        resources.addPreResources(new DirResourceSet(
                resources, "/WEB-INF/classes", new File("target/classes").getAbsolutePath(), "/"));
        ctx.setResources(resources);

        tomcat.start();                                   // threads start, port 8080 opens
        System.out.println(">>> Tomcat started: http://localhost:8080");
        tomcat.getServer().await();                       // keep main() alive
    }
}
