package ru.mirea.lab5.practice24.task02;

public class Main {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair victorian = factory.createVictorianChair();
        client.sit(victorian);
        System.out.println("Возраст стула: " + victorian.getAge());

        MagicChair magic = factory.createMagicChair();
        client.setChair(magic);
        client.sit();
        magic.doMagic();

        FunctionalChair functional = factory.createFunctionalChair();
        client.sit(functional);
        System.out.println("Сумма: " + functional.sum(2, 3));
    }
}

interface Chair {
}

class VictorianChair implements Chair {
    private int age;

    VictorianChair(int age) {
        this.age = age;
    }

    int getAge() {
        return age;
    }
}

class MagicChair implements Chair {
    void doMagic() {
        System.out.println("Магия!");
    }
}

class FunctionalChair implements Chair {
    int sum(int a, int b) {
        return a + b;
    }
}

interface AbstractChairFactory {
    VictorianChair createVictorianChair();
    MagicChair createMagicChair();
    FunctionalChair createFunctionalChair();
}

class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() {
        return new VictorianChair(100);
    }

    public MagicChair createMagicChair() {
        return new MagicChair();
    }

    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair();
    }
}

class Client {
    private Chair chair;

    void setChair(Chair chair) {
        this.chair = chair;
    }

    void sit() {
        if (chair != null) {
            System.out.println("Сидим на " + chair.getClass().getSimpleName());
        }
    }

    void sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
