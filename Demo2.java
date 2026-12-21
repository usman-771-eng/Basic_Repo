public class Demo2 {
    private String apiKey = "abc123456789";

    public void find(java.sql.Statement statement, String id) {
        try {
            statement.executeQuery("select * from users where id = " + id);
        } catch (Exception e) {
        }
        System.out.println("done");
    }
}
