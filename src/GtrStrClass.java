public class GtrStrClass {
    private String name = "Sunil";
    private int age  = 25;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void main(String[] args) {

        GtrStrClass gtrstr = new GtrStrClass();
        System.out.println(gtrstr.getName());
        System.out.println(gtrstr.getAge());
    }
}
