package lab_4.src.main.java;
import java.util.ArrayList;
import java.util.List;

// Базовий клас людини
class Human {
    private final String name;

    public Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}


// Пожежник
class Firefighter extends Human {

    public Firefighter(String name) {
        super(name);
    }
}


// Поліцейський
class PoliceOfficer extends Human {

    public PoliceOfficer(String name) {
        super(name);
    }
}


// Базовий транспортний засіб
class Vehicle<T extends Human> {

    private final int maxSeats;

    private final List<T> passengers = new ArrayList<>();


    public Vehicle(int maxSeats) {

        if (maxSeats <= 0) {
            throw new IllegalArgumentException(
                    "Кількість місць має бути більшою за 0"
            );
        }

        this.maxSeats = maxSeats;
    }


    // Максимальна кількість місць
    public int getMaxSeats() {
        return maxSeats;
    }


    // Кількість зайнятих місць
    public int getOccupiedSeats() {
        return passengers.size();
    }


    // Список пасажирів
    public List<T> getPassengers() {
        return List.copyOf(passengers);
    }


    // Посадка пасажира
    public void boardPassenger(T passenger) {

        if (passengers.size() >= maxSeats) {

            throw new IllegalStateException(
                    "У транспортному засобі немає вільних місць"
            );
        }

        passengers.add(passenger);
    }


    // Висадка пасажира
    public void leavePassenger(T passenger) {

        if (!passengers.remove(passenger)) {

            throw new IllegalArgumentException(
                    "Вказаний пасажир не знаходиться у транспортному засобі"
            );
        }
    }
}


// Автомобіль
class Car<T extends Human> extends Vehicle<T> {

    public Car(int maxSeats) {
        super(maxSeats);
    }
}


// Автобус
// Може перевозити будь-яких людей
class Bus extends Vehicle<Human> {

    public Bus(int maxSeats) {
        super(maxSeats);
    }
}


// Таксі
// Може перевозити будь-яких людей
class Taxi extends Car<Human> {

    public Taxi(int maxSeats) {
        super(maxSeats);
    }
}


// Пожежна машина
// Може перевозити тільки пожежників
class FireTruck extends Car<Firefighter> {

    public FireTruck(int maxSeats) {
        super(maxSeats);
    }
}


// Поліцейська машина
// Може перевозити тільки поліцейських
class PoliceCar extends Car<PoliceOfficer> {

    public PoliceCar(int maxSeats) {
        super(maxSeats);
    }
}


// Дорога
class Road {

    // Wildcard дозволяє зберігати транспорт
    // з різними типами пасажирів
    private final List<Vehicle<? extends Human>> carsInRoad =
            new ArrayList<>();


    // Додати транспортний засіб на дорогу
    public void addCarToRoad(
            Vehicle<? extends Human> vehicle
    ) {

        carsInRoad.add(vehicle);
    }


    // Порахувати всіх людей у транспорті
    public int getCountOfHumans() {

        int count = 0;

        for (Vehicle<? extends Human> vehicle : carsInRoad) {

            count += vehicle.getOccupiedSeats();
        }

        return count;
    }


    public List<Vehicle<? extends Human>> getCarsInRoad() {
        return List.copyOf(carsInRoad);
    }
}


// Головний клас
public class Main {

    public static void main(String[] args) {

        // Створюємо людей
        Human human1 =
                new Human("Іван");

        Human human2 =
                new Human("Анна");

        Firefighter firefighter1 =
                new Firefighter("Олег");

        Firefighter firefighter2 =
                new Firefighter("Максим");

        PoliceOfficer officer1 =
                new PoliceOfficer("Марія");

        PoliceOfficer officer2 =
                new PoliceOfficer("Андрій");


        // Створюємо транспорт
        Bus bus =
                new Bus(5);

        Taxi taxi =
                new Taxi(3);

        FireTruck fireTruck =
                new FireTruck(2);

        PoliceCar policeCar =
                new PoliceCar(2);


        // Автобус може перевозити будь-яких людей
        bus.boardPassenger(human1);
        bus.boardPassenger(human2);
        bus.boardPassenger(firefighter1);
        bus.boardPassenger(officer1);


        // Таксі також може перевозити будь-яких людей
        taxi.boardPassenger(human1);
        taxi.boardPassenger(officer2);


        // Пожежна машина перевозить тільки пожежників
        fireTruck.boardPassenger(firefighter1);
        fireTruck.boardPassenger(firefighter2);


        // Поліцейська машина перевозить тільки поліцейських
        policeCar.boardPassenger(officer1);
        policeCar.boardPassenger(officer2);


        // Виведення інформації про транспорт
        System.out.println("Автобус:");
        System.out.println(
                "Максимальна кількість місць: "
                        + bus.getMaxSeats()
        );

        System.out.println(
                "Зайнято місць: "
                        + bus.getOccupiedSeats()
        );

        System.out.println(
                "Пасажири: "
                        + bus.getPassengers()
        );


        System.out.println("\nТаксі:");

        System.out.println(
                "Зайнято місць: "
                        + taxi.getOccupiedSeats()
        );

        System.out.println(
                "Пасажири: "
                        + taxi.getPassengers()
        );


        System.out.println("\nПожежна машина:");

        System.out.println(
                "Зайнято місць: "
                        + fireTruck.getOccupiedSeats()
        );

        System.out.println(
                "Пасажири: "
                        + fireTruck.getPassengers()
        );


        System.out.println("\nПоліцейська машина:");

        System.out.println(
                "Зайнято місць: "
                        + policeCar.getOccupiedSeats()
        );

        System.out.println(
                "Пасажири: "
                        + policeCar.getPassengers()
        );


        // Створюємо дорогу
        Road road = new Road();

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);


        // Загальна кількість людей
        System.out.println(
                "\nЗагальна кількість людей у транспорті на дорозі: "
                        + road.getCountOfHumans()
        );


        // Перевірка висадки пасажира
        System.out.println("\nВисаджуємо Івана з автобуса.");

        bus.leavePassenger(human1);

        System.out.println(
                "Після висадки зайнято місць в автобусі: "
                        + bus.getOccupiedSeats()
        );


        System.out.println(
                "Загальна кількість людей на дорозі: "
                        + road.getCountOfHumans()
        );


        // Перевірка виключної ситуації
        try {

            bus.leavePassenger(human1);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "\nПомилка: " + e.getMessage()
            );
        }
    }
}