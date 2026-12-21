package task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        System.out.println("Сортировка по породе");
        Cat.sortByBread(cats);
        Printer.print(cats);

        System.out.println("Сортировка по имени и возрасту");
        Cat.sortByName(cats);
        Printer.print(cats);

        System.out.println("Удаление по цвету");
        Cat.removeByColor(cats, Cat.Color.GINGER);
        Printer.print(cats);

        System.out.println("Удаление по длине");
        Cat.removeByName(cats);
        Printer.print(cats);

    }

}
