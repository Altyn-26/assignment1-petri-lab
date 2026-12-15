public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        // normal cases
        Microbe m = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = m.divide();
        check("parent keeps half energy", m.getEnergy() == 45);
        check("daughter name and generation", d.getName().equals("Bob-g2") && d.getGeneration() == 2);
        check("metabolism of size 1.5 is 5", new Microbe("a", "b", 50, 1.5).metabolism() == 5);

        // boundary cases
        Microbe full = new Microbe("a", "b", 90, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("energy is capped at 100", full.getEnergy() == 100);
        check("energy 80 can divide", new Microbe("a", "b", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("a", "b", 79, 1.0).canDivide());
        Microbe weak = new Microbe("a", "b", 3, 1.0);
        weak.live();
        check("dies when energy reaches 0", !weak.isAlive() && weak.getEnergy() == 0);

        // invalid cases
        Microbe bad = new Microbe(" ", null, 500, -3);
        check("bad constructor values replaced", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown") && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("NaN size rejected", !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
        check("negative food rejected", !bad.eat(-5) && bad.getEnergy() == 50);
        check("dead microbe cannot eat", !weak.eat(10));
        check("bad capacity becomes 10", new PetriDish("x", 0).getCapacity() == 10);

        // dish
        PetriDish dish = new PetriDish("t", 3);
        dish.add(new Microbe("dies", "b", 1, 1.0));
        dish.add(new Microbe("lives", "b", 50, 1.0));
        dish.tick();
        check("removeDead removes one", dish.removeDead() == 1);
        check("no gaps after removeDead", dish.get(0).getName().equals("lives") && dish.get(1) == null);

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}