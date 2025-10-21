package session;

public class Main {

    public static void main(String[] args) {

//        햄스터
        Hamster hamster = new Hamster("peanut", 1.6, false);
        String peanutName = hamster.getName();
        System.out.println("peanutName = " + peanutName);

        hamster.setName("최땅콩");
        System.out.println("name: " + hamster.getName());
        hamster.play();

//          고양이
//        Cat mayo = new Cat("mayo", 7);
//        System.out.println("mayo = " + mayo);
//
//        Cat nez = new Cat("nez", 6, false);
//
//        String mayoName = mayo.getName();
//        System.out.println("mayoName = " + mayoName);
//        boolean isNeutering = mayo.getIsNeutering();
//        System.out.println("isNeutering = " + isNeutering);
//
//        mayo.setNeutering(true);
//        boolean isNeutering1 = mayo.getIsNeutering();
//        System.out.println("isNeutering1 = " + isNeutering1);

    }
}
