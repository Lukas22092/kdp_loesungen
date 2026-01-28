public class Gott{
    public enum Gender
    {
        MALE, FEMALE, DIVERS
    }

    String name;
    Gender gender;
    Gott father;
    Gott mother;

    Gott(String name_, Gender gender_, Gott father_, Gott mother_){
        name = name_;
        gender = gender_;
        father = father_;
        mother = mother_;
    }

    public static void main(String[] args) {

        Gott zeus = new Gott("Zeus", Gender.MALE, null, null);
        Gott Dione = new Gott("Dione", Gender.FEMALE, null, null);
        Gott Aphrotide = new Gott("Aphrotide", Gender.FEMALE, zeus, Dione);
    //Zeus als argument übergibt nur referenz von object-> alias wie poiter -> ändert originalobject
    //bei "komplexen datentypen wird der ursprüngliche Datentyp mitgeändert"
        Gott Hermes = new Gott("Hermes", Gender.MALE, null, null);
        Gott Hermaphrotidos = new Gott("Hermaphrotidos", Gender.DIVERS, Aphrotide, Hermes);

    }
}