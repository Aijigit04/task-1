public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];
        animals[0] = new Shark();
        animals[1] = new Turtle();
        animals[2] = new Eagle();
        for (Animal a : animals) {

            System.out.println("Класс: " + a.getClass().getSimpleName());

            if (a instanceof Shark) {
                ((Shark) a).attack();
            } else if (a instanceof Turtle) {
                ((Turtle) a).swim();
            } else if (a instanceof Eagle) {
                ((Eagle) a).fly();
            }
        }

        Shark[] sharks = new Shark[1];
        Turtle[] turtles = new Turtle[1];
        Eagle[] eagles = new Eagle[1];

        int s = 0, t = 0, e = 0;

        for (Animal a : animals) {
            if (a instanceof Shark) {
                sharks[s++] = (Shark) a;
            } else if (a instanceof Turtle) {
                turtles[t++] = (Turtle) a;
            } else if (a instanceof Eagle) {
                eagles[e++] = (Eagle) a;
            }
        }
        System.out.println("Акулалар саны: " + sharks.length);
        System.out.println("Черепахалар саны: " + turtles.length);
        System.out.println("Орлдор саны: " + eagles.length);

    }
}