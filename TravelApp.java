import java.sql.*;
import java.util.*;

public class TravelApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/traveldb","root","");

        Statement st = con.createStatement();
        ResultSet rs;

        while (true) {

            System.out.print("\n=== Aslam's Travel Management ===\n" +"1. Add passenger\n" +"2. View all passengers\n" +"3. Search passenger by ID\n" +"4. Delete passenger by ID\n" +"5. Exit\n" +"Choose option: ");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {

                case 1:
                    System.out.print("Enter passenger name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();

                    System.out.print("\nCategories\n" +"-----------------\n" +"1. Senior\n" +"2. Female\n" +"3. Child\n" +"4. Student\n" +"5. Other\n" +"Enter the Category (1-5): ");

                    int c = sc.nextInt();

                    String category = "";
                    double fare = 500;

                    switch(c) {
                        case 1:
                            category = "Senior";
                            if (age > 60) fare -= fare * 0.40;
                            else { System.out.println("Age doesn't match Senior!"); continue; }
                            break;
                        case 2:
                            category = "Female"; fare -= fare * 0.20; break;
                        case 3:
                            category = "Child";
                            if (age < 12) fare -= fare * 0.50;
                            else { System.out.println("Age doesn't match Child!"); continue; }
                            break;
                        case 4:
                            category = "Student"; fare -= fare * 0.15; break;
                        case 5:
                            category = "Other"; break;
                        default:
                            System.out.println("Invalid Category!"); continue;
                    }

                    st.executeUpdate("INSERT INTO passengers(name, age, category, fare) VALUES ('"+ name + "', " + age + ", '" + category + "', " + fare + ")",Statement.RETURN_GENERATED_KEYS);

                    rs = st.getGeneratedKeys();
                    int id = 0;
                    if (rs.next()) id = rs.getInt(1);

                    System.out.printf("Passenger added. ID: %d, Name: %s, Age: %d, Category: %s, Fare: Rs. %.2f\n",id, name, age, category, fare);
                    break;


                case 2:
                    rs = st.executeQuery("SELECT * FROM passengers");
                    System.out.println("\n--- Passenger List ---");
                    while (rs.next()) {
                        System.out.printf("ID: %d | Name: %s | Age: %d | Category: %s | Fare: Rs. %.2f\n",rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("category"),rs.getDouble("fare"));
                    }
                    break;


                case 3:
                    System.out.print("Enter passenger ID: ");
                    int sid = sc.nextInt();

                    rs = st.executeQuery("SELECT * FROM passengers WHERE id=" + sid);

                    if (rs.next()) {
                        System.out.printf("ID: %d, Name: %s, Age: %d, Category: %s, Fare: Rs. %.2f\n",rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("category"),rs.getDouble("fare"));
                    } else {
                        System.out.println("Passenger not found.");
                    }
                    break;


                case 4:
                    System.out.print("Enter passenger ID to delete: ");
                    int did = sc.nextInt();

                    int rows = st.executeUpdate("DELETE FROM passengers WHERE id=" + did);

                    if (rows > 0) System.out.println("Passenger deleted successfully.");
                    else System.out.println("Passenger not found.");
                    break;


                case 5:
                    System.out.println("Exit Successful!");
                    con.close();
                    return;


                default:
                    System.out.println("Invalid Option! Try Again.");
            }
        }
    }
}
