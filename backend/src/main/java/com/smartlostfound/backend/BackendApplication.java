try (Connection connection =
         DriverManager.getConnection(url, properties)) {

    System.out.println("TIDB JDBC LOGIN: SUCCESS");

    try (var statement = connection.createStatement();
         var result = statement.executeQuery("SELECT 1")) {

        if (result.next()) {
            System.out.println("TIDB QUERY TEST: SUCCESS");
        }
    }

    System.out.println("TIDB METADATA TEST: "
            + connection.getMetaData().getDatabaseProductName());
}
