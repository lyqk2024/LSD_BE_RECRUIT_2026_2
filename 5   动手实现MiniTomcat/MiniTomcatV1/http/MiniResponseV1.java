import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * 极简版 Response：封装输出流与响应写出方法。
 */
public class MiniResponseV1 {

    /**
     * socket 输出流
     */
    private final OutputStream outputStream;

    /**
     * 构造响应对象。
     *
     * @param outputStream socket 输出流
     */
    public MiniResponseV1(OutputStream outputStream) {
        this.outputStream = outputStream;
    }

    /**
     * 写入纯文本响应
     *
     * @param body 响应体
     * @throws IOException IO 异常
     */
    public void writeText(String body) throws IOException {
        // TODO
    }

    /**
     * 快速生成 HTTP 响应头
     *
     * @param statusLine 状态行（例如 "HTTP/1.1 200 OK"）
     * @param contentType Content-Type
     * @param contentLength 内容长度
     * @return 响应头字符串
     */
    private String buildHeaders(String statusLine, String contentType, int contentLength) {
        // TODO
        return "";
    }
}