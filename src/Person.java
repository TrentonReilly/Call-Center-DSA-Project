public class Person{
    private String name;
    private int age;
    private char gender;

    public Person(String name, int age, char gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name = newName;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int newAge){
        this.age = newAge;
    }

    public char getGender(){
        return this.gender;
    }
    public void setGender(char gen){
        this.gender = gen;
    }


    public void displayFace(){
        if(gender == 'M'){
            System.out.println("+--------------------+");
            System.out.println("|       ______       |");
            System.out.println("|     .'//////'.     |");
            System.out.println("|    /__________\\    |");
            System.out.println("|    |  -    -  |    |");
            System.out.println("|   (|  o    o  |)   |");
            System.out.println("|    |     >    |    |");
            System.out.println("|    |   \\__/   |    |");
            System.out.println("|     \\        /     |");
            System.out.println("|      '.____.'      |");
            System.out.println("|    ___|    |___    |");
            System.out.println("|   /   \\    /   \\   |");
            System.out.println("|  /      \\/      \\  |");
            System.out.println("+--------------------+");
        }
        else if(gender == 'F'){
            System.out.println("+--------------------+");
            System.out.println("|      .-\"\"\"\"-.      |");
            System.out.println("|    .'  ____  '.    |");
            System.out.println("|   /  .'    '.  \\   |");
            System.out.println("|  |  /  -  -  \\  |  |");
            System.out.println("|  |  |  o  o  |  |  |");
            System.out.println("|  |  |   >    |  |  |");
            System.out.println("|  |  |  \\__/  |  |  |");
            System.out.println("|  |   \\      /   |  |");
            System.out.println("|  |    '-..-'    |  |");
            System.out.println("| /     _|  |_     \\ |");
            System.out.println("|/   .-'      '-.   \\|");
            System.out.println("|  /              \\  |");
            System.out.println("+--------------------+");
        }
        else{
            System.out.println("Photo not found.");
        }
    }
}