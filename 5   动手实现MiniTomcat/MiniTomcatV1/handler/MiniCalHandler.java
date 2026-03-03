import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/**
 * 处理单个连接：读取请求 → 解析成 MiniRequest → 计算结果 → 生成 MiniResponse → 写回响应 → 关闭连接。
 * 说明：V1 只做“计算服务”的最小闭环，不做路由分发。
 */
public class MiniCalHandler implements Runnable {

    /**
     * 与客户端通信的 socket。
     */
    private final Socket socket;

    /**
     * 构造 handler
     */
    public MiniCalHandler(Socket socket) {
        this.socket = socket;
    }

    /**
     * 线程执行入口：完成一次计算请求处理
     */
    @Override
    public void run() {
        // TODO
    }

}