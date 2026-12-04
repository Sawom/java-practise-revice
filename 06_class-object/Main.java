class Profile {
    String userName;
    String email;
    int age;

    // এখানে কোনো কনস্ট্রাক্টর লেখা হয়নি। জাভা নিজে থেকে একটি ডিফল্ট খালি কনস্ট্রাক্টর ব্যবহার করছে।
    void displayProfile(){
        System.out.println("Username: " + userName );
        System.out.println("Email: " + email );
        System.out.println("Age: " + age );
    }
}

public class Main {
    public static void main(String[] args){
        Profile user = new Profile();

        user.userName = "Sawom ";
        user.email = "asawom250@gmail.com";
        user.age = 28;

        user.displayProfile();
    }
}