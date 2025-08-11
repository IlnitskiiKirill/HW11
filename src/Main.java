//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задача 1
        System.out.println("Задача №1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName1 = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName1);

        // Задача 2
        System.out.println("Задача №2");
        String fullName2 = "Ivanov Ivan Ivanovich";
        String upperCaseFullName = fullName2.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperCaseFullName);

        // Задача 3
        System.out.println("Задача №3");
        String fullName3 = "Иванов Семён Семёнович";
        String correctedName = fullName3.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedName);
    }
}








