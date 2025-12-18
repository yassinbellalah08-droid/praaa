import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActivityDAO {

    // Insert a new activity for a user
    // Expects date in MySQL format: "YYYY-MM-DD"
    public static boolean insertActivity(String activity, String type, String mysqlDate, int user_id) {
        String sql = "INSERT INTO activities(activity, type, date_activity, user_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, activity);
            stmt.setString(2, type);
            stmt.setString(3, mysqlDate);
            stmt.setInt(4, user_id);

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all activities for a specific user
    public static List<Activity> getActivitiesByUser(int user_id) {
        List<Activity> activities = new ArrayList<>();
        String sql = "SELECT * FROM activities WHERE user_id = ?";

        try (Connection conn = database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, user_id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Activity act = new Activity(
                        rs.getInt("id"),
                        rs.getString("activity"),
                        rs.getString("type"),
                        rs.getString("date_activity"),
                        rs.getInt("user_id")
                );
                activities.add(act);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return activities;
    }

    // Get all activities for JTable display (all users)
    public static Object[][] getAllActivities() {
        List<Activity> activities = new ArrayList<>();
        String sql = "SELECT * FROM activities";

        try (Connection conn = database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Activity act = new Activity(
                        rs.getInt("id"),
                        rs.getString("activity"),
                        rs.getString("type"),
                        rs.getString("date_activity"),
                        rs.getInt("user_id")
                );
                activities.add(act);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Convert to Object[][] for JTable
        Object[][] data = new Object[activities.size()][3];
        for (int i = 0; i < activities.size(); i++) {
            Activity a = activities.get(i);
            data[i][0] = a.name;
            data[i][1] = a.type;
            data[i][2] = a.date_activity;
        }
        return data;
    }
}

// Activity class
class Activity {
    int id;
    String name;
    String type;
    String date_activity;
    int user_id;

    public Activity(int id, String name, String type, String date_activity, int user_id) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.date_activity = date_activity;
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return name + " (" + type + ") on " + date_activity;
    }
}
