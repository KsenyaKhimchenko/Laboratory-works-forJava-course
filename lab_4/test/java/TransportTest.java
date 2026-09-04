package lab_4.test.java;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TransportTest {

    // Перевірка: автобус може перевозити різних людей
    @Test
    void busShouldTransportDifferentPeople() {

        Bus bus = new Bus(3);

        Human human = new Human("Іван");
        Firefighter firefighter = new Firefighter("Олег");
        PoliceOfficer policeOfficer = new PoliceOfficer("Марія");

        bus.boardPassenger(human);
        bus.boardPassenger(firefighter);
        bus.boardPassenger(policeOfficer);

        assertEquals(3, bus.getOccupiedSeats());
    }


    // Перевірка: пожежна машина перевозить пожежників
    @Test
    void fireTruckShouldTransportFirefighters() {

        FireTruck fireTruck = new FireTruck(2);

        Firefighter firefighter1 = new Firefighter("Олег");
        Firefighter firefighter2 = new Firefighter("Максим");

        fireTruck.boardPassenger(firefighter1);
        fireTruck.boardPassenger(firefighter2);

        assertEquals(2, fireTruck.getOccupiedSeats());
    }


    // Перевірка: поліцейська машина перевозить поліцейських
    @Test
    void policeCarShouldTransportPoliceOfficers() {

        PoliceCar policeCar = new PoliceCar(2);

        PoliceOfficer officer = new PoliceOfficer("Марія");

        policeCar.boardPassenger(officer);

        assertEquals(1, policeCar.getOccupiedSeats());
    }


    // Перевірка переповнення транспортного засобу
    @Test
    void shouldThrowExceptionWhenVehicleIsFull() {

        Taxi taxi = new Taxi(1);

        Human human1 = new Human("Іван");
        Human human2 = new Human("Анна");

        taxi.boardPassenger(human1);

        assertThrows(
                IllegalStateException.class,
                () -> taxi.boardPassenger(human2)
        );
    }


    // Перевірка висадки пасажира
    @Test
    void shouldRemovePassenger() {

        Bus bus = new Bus(2);

        Human human = new Human("Іван");

        bus.boardPassenger(human);
        bus.leavePassenger(human);

        assertEquals(0, bus.getOccupiedSeats());
    }


    // Перевірка висадки пасажира, якого немає в транспорті
    @Test
    void shouldThrowExceptionWhenPassengerIsNotInside() {

        Bus bus = new Bus(2);

        Human human = new Human("Іван");

        assertThrows(
                IllegalArgumentException.class,
                () -> bus.leavePassenger(human)
        );
    }


    // Перевірка підрахунку всіх людей на дорозі
    @Test
    void roadShouldCountAllHumans() {

        Bus bus = new Bus(3);
        Taxi taxi = new Taxi(2);
        FireTruck fireTruck = new FireTruck(2);

        bus.boardPassenger(
                new Human("Іван")
        );

        bus.boardPassenger(
                new PoliceOfficer("Марія")
        );

        taxi.boardPassenger(
                new Human("Анна")
        );

        fireTruck.boardPassenger(
                new Firefighter("Олег")
        );

        Road road = new Road();

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);

        assertEquals(
                4,
                road.getCountOfHumans()
        );
    }
}