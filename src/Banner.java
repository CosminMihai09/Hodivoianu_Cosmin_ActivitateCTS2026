//import java.util.HashMap;
//import java.util.Map;
//
//public class Banner {
//    private String client;
//    private String domeniu;
//
//    private Banner(String client, String domeniu) {
//        this.client = client;
//        this.domeniu = domeniu;
//    }
//
//    @Override
//    public String toString() {
//        return "Banner{" +
//                "client='" + client + '\'' +
//                ", domeniu='" + domeniu + '\'' +
//                '}';
//    }
//
//    private static Map<String, Banner> instante = new HashMap<>();
//
//    public static Banner getBanner(String domeniu, String client) {
//        if (!instante.containsKey(domeniu)) {
//            instante.put(domeniu, new Banner(client, domeniu));
//        }
//        return instante.get(domeniu);
//    }
//}
