import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 极简版 Request：封装请求信息，供 MiniCalHandler 读取
 * 只要求：解析请求行（method + uri），可以解析 GET query 参数
 */
public class MiniRequestV1 {

    /**
     * 请求方法：GET/POST
     */
    private String method;

    /**
     * 请求 URI
     */
    private String uri;

    /**
     * query 参数名-参数值 映射（例如 num1=10&num2=20）。
     */
    private final Map<String, String> parameters = new HashMap<>();

    /**
     * 从输入流构造并解析请求
     *
     * @param inputStream socket 输入流
     */
    public MiniRequestV1(InputStream inputStream) {
        // TODO
    }

    /**
     * 获取请求方法。
     *
     * @return method
     */
    public String getMethod() {
        return method;
    }

    /**
     * 获取 URI
     *
     * @return uri
     */
    public String getUri() {
        return uri;
    }

    /**
     * 获取 query 参数值。
     *
     * @param name 参数名
     * @return 参数值；不存在返回 null
     */
    public String getParameter(String name) {
        return parameters.get(name);
    }

}