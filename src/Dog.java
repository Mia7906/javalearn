public class Dog  implements Animal{
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;

        this.assertAge(age);
        this.age = age;
    }

    public void updateAge(int age) {
        this.assertAge(age);
        this.age = age;
    }

    private void assertAge(int age) {
        if (age < 0 || age > 25) {
            throw new IllegalArgumentException("НЕПРВИЛЬНЫЙ ВОЗРАСТ");
        }

    }

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String getType() {
        return "Собака";
    }

    public void updateName(String name) {
        this.name = name;
    }

}
