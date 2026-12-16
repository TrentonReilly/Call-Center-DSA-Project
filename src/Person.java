/**
 * This class is responsible for holding the traits of a person.
 * This includes a name, age, and gender.
 */

public class Person{
    private String name;
    private int age;
    private char gender;

    /**
     * This constructs the trait of a person. These traits will apply in people such as a worker or caller.
     * @param name
     * @param age
     * @param gender
     */
    public Person(String name, int age, char gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    /**
     * This returns the name of the person.
     * @return name
     */
    public String getName(){
        return name;
    }

    /**
     * Sets the name of a particular person.
     * @param newName
     */
    public void setName(String newName){
        this.name = newName;
    }

    /**
     * Gets the age of the person. (int)
     * @return age
     */
    public int getAge(){
        return age;
    }

    /**
     * Sets the age of a person.
     * Nothing is returned.
     * @param newAge
     */
    public void setAge(int newAge){
        this.age = newAge;
    }

    /**
     * Returns the gender of the person.
     * @return this.gender;
     */
    public char getGender(){
        return this.gender;
    }

    /**
     * This sets the gender of the person.
     * Nothing is returned
     * @param gen
     */
    public void setGender(char gen){
        this.gender = gen;
    }

    /**
     * This prints multiple lines of dashes and slashes that resemble the sillhouette of a person.
     * If there is no person, "Photo not found." is printed.
     */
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