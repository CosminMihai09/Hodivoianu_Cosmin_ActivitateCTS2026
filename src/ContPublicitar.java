//import java.util.HashMap;
//import java.util.Map;
//
//public class ContPublicitar {
//
//    private String platforma;
//    private String emailUtilizator;
//    private double buget;
//
//    private ContPublicitar(String platforma, String emailUtilizator, double buget) {
//        this.platforma = platforma;
//        this.emailUtilizator = emailUtilizator;
//        this.buget = buget;
//    }
//
//    @Override
//    public String toString() {
//        return "ContPublicitar{" +
//                "platforma='" + platforma + '\'' +
//                ", emailUtilizator='" + emailUtilizator + '\'' +
//                ", buget=" + buget +
//                '}';
//    }
//
//    private static Map<String, ContPublicitar> instante = new HashMap<>();
//
//    public static ContPublicitar getCont(String platforma, String email, double buget){
//        if (!instante.containsKey(platforma)) {
//            instante.put(platforma, new ContPublicitar(platforma, email, buget));
//        }
//        return instante.get(platforma);
//    }
//}
