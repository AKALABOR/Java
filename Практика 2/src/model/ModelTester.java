package model;

public class ModelTester {
    public static void testAccess() {
        Sensor sensor = new Sensor();
        System.out.println("Перевірка доступу з ModelTester:");
        
        System.out.println("Значення: " + sensor.value);
        System.out.println("Одиниця виміру: " + sensor.unit);
        System.out.println("Активний: " + sensor.isActive);
    }
}
