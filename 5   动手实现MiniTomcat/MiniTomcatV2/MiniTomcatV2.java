import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

/**
 * V2 启动入口：监听 8080、接收连接、交给 MiniRequestHandler；同时负责容器初始化。
 */
public class MiniTomcatV2 {

    /**
     * 默认监听端口。
     */
    private static final int PORT = 8080;

    /**
     * 路由表：path -> servlet
     */
    private final Map<String, MiniHttpServlet> servletRoutes = new HashMap<>();

    /**
     * 程序入口：初始化容器、监听端口、accept 并分发给 handler
     */
    public static void main(String[] args) throws IOException {
        // TODO
    }

    /**
     * 初始化容器（从web.xml中解析获得）
     */
    private void initContainer() {
        // TODO
    }

    /**
     * 获取路由表
     *
     * @return path -> servlet 映射
     */
    public Map<String, MiniHttpServlet> getServletRoutes() {
        return servletRoutes;
    }
}