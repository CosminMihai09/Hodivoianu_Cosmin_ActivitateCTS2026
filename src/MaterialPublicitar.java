//import java.util.ArrayList;
//import java.util.List;
//
//public class MaterialPublicitar implements Cloneable {
//    private String tip;
//    private String continut;
//    private List<String> etichete;
//
//    public MaterialPublicitar(String tip, String continut, List<String> etichete) {
//        this.tip = tip;
//        this.continut = continut;
//        this.etichete = etichete;
//    }
//
//
//
//    @Override
//    public MaterialPublicitar clone() throws CloneNotSupportedException {
//        MaterialPublicitar clona = (MaterialPublicitar) super.clone();
//        clona.etichete = new ArrayList<>(etichete);
//        return clona;
//    }
//
//    @Override
//    public String toString() {
//        return "MaterialPublicitar{" +
//                "tip='" + tip + '\'' +
//                ", continut='" + continut + '\'' +
//                '}';
//    }
//}
