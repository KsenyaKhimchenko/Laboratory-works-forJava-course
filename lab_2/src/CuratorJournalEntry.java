import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CuratorJournalEntry {

    private String lastName;
    private String firstName;
    private LocalDate birthDate;
    private String phone;
    private String street;
    private String house;
    private int apartment;

    public CuratorJournalEntry(
            String lastName,
            String firstName,
            LocalDate birthDate,
            String phone,
            String street,
            String house,
            int apartment
    ) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.street = street;
        this.house = house;
        this.apartment = apartment;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public String getStreet() {
        return street;
    }

    public String getHouse() {
        return house;
    }

    public int getApartment() {
        return apartment;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy");

        return "Прізвище: " + lastName +
                "\nІм'я: " + firstName +
                "\nДата народження: " + birthDate.format(formatter) +
                "\nТелефон: " + phone +
                "\nАдреса: вул. " + street +
                ", буд. " + house +
                ", кв. " + apartment;
    }
}