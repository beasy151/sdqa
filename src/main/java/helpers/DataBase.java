package helpers;

import helpers.directory.card.CardCategory;
import helpers.directory.card.PaymentCardSystem;
import helpers.directory.common.Currency;
import helpers.directory.common.Segments;
import helpers.directory.currency.ExchangeDirection;
import helpers.directory.currency.ExchangeType;
import helpers.directory.common.Status;
import helpers.directory.jewel.JewelType;
import helpers.directory.loan.LoanCategory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataBase {
    private static final String JDBC_URL = "jdbc:postgresql://sc-erm.scx:5431/sd"; //jdbc:postgresql://192.168.253.37:5431/sd
    private static final String JDBC_USER = "sd";
    private static final String JDBC_PASSWORD = "sd";

    public static int getRowCountForId(int id) {
        int rowCount = 0;

        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
            // SQL-запрос с параметром
            String sql = "SELECT COUNT(*) FROM services WHERE serviceid = ?";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Устанавливаем значение параметра
                preparedStatement.setInt(1, id);

                // Выполняем запрос и получаем результат
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        rowCount = resultSet.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Обработка ошибок
        }
        return rowCount;
    }

    public static String getServiceId() {
        String serviceId = null;

        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
            // SQL-запрос
            String sql = "SELECT x.serviceid FROM public.services x\n" +
                         "WHERE x.data ->> 'type' = 'CurrencyExchange' AND bankid = 'BAPBBY2X'\n" +
                         "ORDER BY serviceid DESC LIMIT 1;";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Выполняем запрос и получаем результат
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        serviceId = resultSet.getString("serviceid");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Обработка ошибок
        }
        return serviceId;
    }

    public static int countRates (ExchangeType type, ExchangeDirection direction, Status status, String name, Currency currency,Segments segments) {
        int rowCount = 0;
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)){
            StringBuilder mainSql = new StringBuilder("SELECT COUNT(*) FROM public.services x\n" +
                    "WHERE (x.data ->> 'type' = 'CurrencyExchange' AND bankid = 'BAPBBY2X')");

            List<Object> params = new ArrayList<>();

            if (type != null) {
                mainSql.append(" AND x.data->'currencyExchange'->'term' @> ?::jsonb");
                params.add("[{\"exchangeType\": \"" + type.code() + "\"}]");
            }

            if (direction != null) {
                mainSql.append(" AND x.data->'currencyExchange'->'term' @> ?::jsonb");
                params.add("[{\"direction\": \"" + direction.code() + "\"}]");
            }

            if (status != null) {
                mainSql.append(" AND x.data ->> 'currentServiceStatus' =  ?");
                params.add(status.code());
            }

            if (name != null) {
                mainSql.append(" AND (x.data ->> 'name' =  ?)");
                params.add(name);
            }

            if (currency != null) {
                mainSql.append(" AND (x.data->'currencyExchange'->'term' @> ?::jsonb " +
                        " OR x.data->'currencyExchange'->'term' @> ?::jsonb)");
                params.add("[{\"sourceCurrency\": \"" + currency.code() + "\"}]");
                params.add("[{\"targetCurrency\": \"" + currency.code() + "\"}]");
            }

            if (segments != null) {
                mainSql.append(" AND x.data ->> 'segment' =  ?");
                params.add(segments.code());
            }

            try (PreparedStatement preparedStatement = connection.prepareStatement(mainSql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    preparedStatement.setObject(i + 1, params.get(i));
                }

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        rowCount = resultSet.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowCount;
    }

    public static int countJewels (JewelType type, Status status, String name) {
        int rowCount = 0;
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)){
            StringBuilder mainSql = new StringBuilder("SELECT COUNT(*) FROM public.services x\n" +
                    "WHERE (x.data ->> 'type' = 'Jewel' AND bankid = 'BAPBBY2X')");

            List<Object> params = new ArrayList<>();

            if (type != null) {
                mainSql.append(" AND x.data -> 'properties' ->> 'jewelType' = ?");
                params.add(type.description());
            }

            if (status != null) {
                mainSql.append(" AND x.data ->> 'currentStatus' =  ?");
                params.add(status.code()); //???
            }

            if (name != null) {
                mainSql.append(" AND (x.data ->> 'name' =  ?)");
                params.add(name);
            }

            try (PreparedStatement preparedStatement = connection.prepareStatement(mainSql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    preparedStatement.setObject(i + 1, params.get(i));
                }

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        rowCount = resultSet.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowCount;
    }


    public static int countCards(PaymentCardSystem system, CardCategory category, String currency, Status status, String name) {
        int rowCount = 0;
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)){
            StringBuilder mainSql = new StringBuilder("SELECT COUNT(*) FROM public.services x\n" +
                    "WHERE (x.data ->> 'type' = 'Card' AND bankid = 'BAPBBY2X')");

            List<Object> params = new ArrayList<>();

            if (system != null) {
                mainSql.append(" AND x.data -> 'properties' -> 'paymentCardSystem' @> ?::jsonb");
                params.add(" [\"" + system.description() + "\"] ");  //  "[{\"direction\": \"" + direction.getExchangeDirectionName() + "\"}]"
            }

            if (status != null) {
                mainSql.append(" AND x.data ->> 'currentStatus' =  ?");
                params.add(status.code());
            }

            if (category != null) {
                mainSql.append(" AND x.data -> 'properties' ->> 'cardCategory' = ?");
                params.add(category.code());
            }

            if (currency != null) {
                mainSql.append(" AND x.data -> 'properties' -> 'currencies' @> ?::jsonb");
                params.add(" [\"" + currency + "\"] ");  //  "[{\"direction\": \"" + direction.getExchangeDirectionName() + "\"}]"
            }

            if (name != null) {
                mainSql.append(" AND (x.data ->> 'name' =  ?)");
                params.add(name);
            }

            try (PreparedStatement preparedStatement = connection.prepareStatement(mainSql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    preparedStatement.setObject(i + 1, params.get(i));
                }

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        rowCount = resultSet.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowCount;
    }

    public static int countLoans(Segments segment, String name, LoanCategory category, Currency currency, Status status) {
        int rowCount = 0;
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)){
            StringBuilder mainSql = new StringBuilder("SELECT COUNT(*) FROM public.services x\n" +
                    "WHERE (x.data ->> 'type' = 'Loan' AND bankid = 'BAPBBY2X')");

            List<Object> params = new ArrayList<>();

            if(segment != null) {
                mainSql.append(" AND x.data ->> 'segment' =  ?");
                params.add(segment.name());
            }
            if (name != null) {
                mainSql.append(" AND (x.data ->> 'name' =  ?)");
                params.add(name);
            }
            if(category != null) {
                mainSql.append(" AND x.data -> 'properties' ->> 'loanCategory' = ?");
                params.add(category.description());
            }
            if (currency != null) {
                mainSql.append(" AND x.data -> 'properties' -> 'currencies' @> ?::jsonb");
                params.add(" [\"" + currency.code() + "\"] ");
            }
            if (status != null) {
                mainSql.append(" AND x.data ->> 'currentStatus' =  ?");
                params.add(status.code());
            }

            try (PreparedStatement preparedStatement = connection.prepareStatement(mainSql.toString())) {
                for (int i = 0; i < params.size(); i++) {
                    preparedStatement.setObject(i + 1, params.get(i));
                }

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        rowCount = resultSet.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowCount;
    }



    public static void delete(int id) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL,JDBC_USER,JDBC_PASSWORD)) {
            //SQL
            String sql = "DELETE FROM services WHERE serviceid = ?";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setInt(1,id);
                int affectedRows = preparedStatement.executeUpdate();

                if (affectedRows > 0) {
                    System.out.println("Запись успешно удалена.");
                } else {
                    System.out.println("Запись с id " + id + " не найдена.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к базе данных:");
            System.err.println("URL: " + JDBC_URL);
            System.err.println("User: " + JDBC_USER);
            e.printStackTrace();
            throw new RuntimeException("Не удалось подключиться к базе данных", e);
            //e.printStackTrace();
        }
    }

    /*public static List<ExchangeRateVO> getExchangeRateInfoList(int id) {
        List<ExchangeRateVO> exchangeRateVOList = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(JDBC_URL,JDBC_USER,JDBC_PASSWORD)) {
            String sql = "SELECT\n" +
                    "  t.serviceid,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'exchangeType')::text AS exchangeType,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'direction')::text AS direction,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'scaleCurrency')::text AS scaleCurrency,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'exchangeRate')::text AS exchangeRate,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'targetCurrency')::text AS targetCurrency,\n" +
                    "  (t.\"data\"->'currencyExchange'->'term'->0->>'sourceCurrency')::text AS sourceCurrency\n" +
                    "FROM\n" +
                    "  services t\n" +
                    "WHERE\n" +
                    "  t.serviceid = ?;";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setInt(1,id);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while (resultSet.next()) {
                        ExchangeRateVO exchangeRateVO = ExchangeRateVO.builder()
                                .type(ExchangeType.getExchangeTypeByName(resultSet.getString("exchangeType")))
                                .direction(ExchangeDirection.getExchangeDirectionByName(resultSet.getString("direction")))
                                .source(Currency.getByName(resultSet.getString("sourceCurrency")))
                                .target(Currency.getByName(resultSet.getString("targetCurrency")))
                                .scale(resultSet.getInt("scaleCurrency"))
                                .rate(resultSet.getDouble("exchangeRate"))
                                .build();

                        exchangeRateVOList.add(exchangeRateVO);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return exchangeRateVOList;
    }*/

}

