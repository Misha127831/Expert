package app;

public class Main {
    public static void main(String[] args) {
        User user = new User(1L, "Михайло");
        Address address = new Address("Україна", "Київ", "Степова", "7", "27");

        user.setAddress(address);

        System.out.println("Адреса користувача: " + user.getAddress());
        System.out.println(user);
    }
}