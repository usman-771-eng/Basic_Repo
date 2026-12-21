public class Demo {
    private String password = "admin12345";

    public void find(java.sql.Statement statement, String id) {
        try {
            statement.executeQuery("select * from users where id = " + id);
        } catch (Exception e) {
        }
        System.out.println("done");
    }
}
