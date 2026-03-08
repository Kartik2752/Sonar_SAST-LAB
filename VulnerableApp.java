public class VulnerableApp {

    public static void main(String[] args) {

        String password = "admin123"; // Hardcoded password vulnerability

        if(password.equals("admin123")){
            System.out.println("Login success");
        }

    }

}