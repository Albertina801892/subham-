import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class hotel {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/hotel_db";
        String user = "root";
        String password = " siddhu@143 ";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded - hotel.java:19");

            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection Established - hotel.java:22");

            Statement statement = connection.createStatement();
            System.out.println("Statement Created - hotel.java:25");

            while (true) {
                System.out.println("\n===== HOTEL RESERVATION SYSTEM ===== - hotel.java:28");
                System.out.println("1. Allocate Room (Checkin) - hotel.java:29");
                System.out.println("2. Retrieve Reservation - hotel.java:30");
                System.out.println("3. Get Room Status - hotel.java:31");
                System.out.println("4. Checkout - hotel.java:32");
                System.out.println("5. Exit - hotel.java:33");
                System.out.print("Enter choice: - hotel.java:34");

                int choice = sc.nextInt();

                switch (choice) {

                    // 1. Allocate Room
                    case 1:
                        System.out.print("Enter Guest Name: - hotel.java:42");
                        String name = sc.next();

                        System.out.print("Enter Contact No: - hotel.java:45");
                        String contact = sc.next();

                        System.out.print("Enter Room No: - hotel.java:48");
                        int room = sc.nextInt();

                        String insertQuery =
                                "INSERT INTO reservations (guest_name, contact_no, room_no) " +
                                "VALUES ('" + name + "','" + contact + "'," + room + ")";
                        statement.executeUpdate(insertQuery);
                        System.out.println("Room Allocated Successfully! - hotel.java:55");
                        break;

                    // 2. Retrieve Reservation
                    case 2:
                        System.out.print("Enter Reservation ID: - hotel.java:60");
                        int id = sc.nextInt();

                        String selectQuery =
                                "SELECT * FROM reservations WHERE reservation_id=" + id;
                        ResultSet rs = statement.executeQuery(selectQuery);

                        if (rs.next()) {
                            System.out.println("Guest Name : - hotel.java:68" + rs.getString("guest_name"));
                            System.out.println("Contact    : - hotel.java:69" + rs.getString("contact_no"));
                            System.out.println("Room No    : - hotel.java:70" + rs.getInt("room_no"));
                            System.out.println("Checkin   : - hotel.java:71" + rs.getTimestamp("check_in_time"));
                            System.out.println("Checkout  : - hotel.java:72" + rs.getTimestamp("check_out_time"));
                        } else {
                            System.out.println("Reservation not found - hotel.java:74");
                        }
                        break;

                    // 3. Get Room Status
                    case 3:
                        System.out.print("Enter Room No: - hotel.java:80");
                        int roomNo = sc.nextInt();

                        String roomQuery =
                                "SELECT * FROM reservations WHERE room_no=" + roomNo +
                                " AND check_out_time IS NULL";
                        ResultSet rs2 = statement.executeQuery(roomQuery);

                        if (rs2.next()) {
                            System.out.println("Room occupied by: - hotel.java:89" + rs2.getString("guest_name"));
                        } else {
                            System.out.println("Room is available - hotel.java:91");
                        }
                        break;

                    // 4. Checkout
                    case 4:
                        System.out.print("Enter Reservation ID: - hotel.java:97");
                        int rid = sc.nextInt();

                        String checkoutQuery =
                                "UPDATE reservations SET check_out_time=NOW() " +
                                "WHERE reservation_id=" + rid;
                        int rows = statement.executeUpdate(checkoutQuery);

                        if (rows > 0) {
                            System.out.println("Checkout Successful! - hotel.java:106");
                        } else {
                            System.out.println("Invalid Reservation ID - hotel.java:108");
                        }
                        break;

                    // Exit
                    case 5:
                        System.out.println("Thank you! - hotel.java:114");
                        connection.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice - hotel.java:119");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}