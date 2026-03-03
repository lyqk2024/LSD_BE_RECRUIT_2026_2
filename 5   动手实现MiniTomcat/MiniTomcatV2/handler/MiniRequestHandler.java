import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Map;

/**
 * V2 核心分发器：识别静态资源 vs servlet，完成路由与异常码处理
 */
public class MiniRequestHandler implements Runnable {

    /**
     * 客户端连接 socket
     */
    private final Socket socket;

    /**
     * 路由表：path -> servlet。
     */
    private final Map<String, MiniHttpServlet> servletRoutes;

    /**
     * 构造 handler。
     *
     * @param socket 客户端连接
     * @param servletRoutes 路由表
     */
    public MiniRequestHandler(Socket socket, Map<String, MiniHttpServlet> servletRoutes) {
        this.socket = socket;
        this.servletRoutes = servletRoutes;
    }

    /**
     * 线程执行入口：解析请求并分发处理
     */
    @Override
    public void run() {
        // TODO
    }

}