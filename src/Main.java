import javax.smartcardio.Card;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
//        Banner b1 = Banner.getBanner("it", "cosmin");
//        Banner b2 = Banner.getBanner("it", "mihai");
//
//        System.out.println(b1);
//        System.out.println(b2);

//        ContPublicitar c1 = ContPublicitar.getCont("Youtube", "cosmin@gmail.com", 100.30);
//        ContPublicitar c2 = ContPublicitar.getCont("Youtube", "mihai@yahoo.com", 30);
//
//        System.out.println(c1);
//        System.out.println(c2);

//
//        MaterialPublicitar m1 = new MaterialPublicitar("tip1", "aaaa");
//        MaterialPublicitar m2 = (MaterialPublicitar) m1.clone();
//
//        System.out.println(m1);
//        System.out.println(m2);



        ServerConfig s1 = ServerConfig.getServer("192.168.1.101", 4200);
        ServerConfig s2 = ServerConfig.getServer("192.168.1.102", 3000);
        ServerConfig s3 = ServerConfig.getServer("192.168.1.101", 3000);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        List<String> destinatii = new ArrayList<>();
        destinatii.add("Bucuresti");
        destinatii.add("Craiova");
        destinatii.add("Giurgiu");
        PachetTurism p1 = new PachetTurism(destinatii, "Pachet1");
        PachetTurism p2 = p1.clone();

        System.out.println(p1);
        System.out.println(p2);


        ProdusMarketing produs1 = CreareProdus.creareProdus("flyer");
        ProdusMarketing produs2 = CreareProdus.creareProdus("sticker");
        ProdusMarketing produs3 = CreareProdus.creareProdus("lalala");

        if (produs1 != null)
            produs1.afisare();
        if (produs2 != null)
            produs2.afisare();
        if(produs3 != null)
            produs3.afisare();


        CardBancar cb1 = CreareCard.creareCard("vip");
        CardBancar cb2 = CreareCard.creareCard("premium");

        cb1.afisare();
        cb2.afisare();
    }
}