class State {
    String name1 = "Tamil Nadu";
    int countOfCity = 38;
}

class City extends State {
    String name2 = "Thiruvarur";
    int countOfArea = 40;
}

class Area extends City {
    String name3 = "Vilamal";
    int countOfColony = 10;
}

class Main{
    public static void main(String[] args) {
        Area a = new Area();

        System.out.println("State name: " + a.name1);
        System.out.println("Number of cities: " + a.countOfCity);
        System.out.println("City name: " + a.name2);
        System.out.println("Number of areas: " + a.countOfArea);
        System.out.println("Area name: " + a.name3);
        System.out.println("Number of colonies: " + a.countOfColony);
    }
}
