void main() {

    Scanner scanner = new Scanner(System.in);

    float calc = 0;
    float nombre;
    String calcType;
    float nombre2;

    IO.print("Entrer un nombre: ");
    nombre = scanner.nextFloat();

    scanner.nextLine();

    IO.print("Entrer le type (+) (-) (*) (/) : ");
    calcType = scanner.nextLine();

    IO.print("Entrer un second nombre: ");
    nombre2 = scanner.nextFloat();

    switch (calcType) {
        case "+":
            calc = nombre + nombre2;
            break;
        case "-":
            calc = nombre - nombre2;
            break;
        case "*":
            calc = nombre * nombre2;
            break;
        case "/":
            calc = nombre / nombre2;
            break;
        default:
            IO.println("Opération invalide");
            return;
    }

    IO.println("Résultat: " + calc);

    scanner.close();
}
