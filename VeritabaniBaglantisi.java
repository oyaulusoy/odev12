package veriTabani;

import java.sql.*;

public class VeritabaniBaglantisi {
    public static void main (String[] args){
        String url = "jdbc:postgresql://localhost:5432/testdb";
        String kullaniciAdi= "postgres";
        String sifre="Mabel123";
        try {
            Connection connection = DriverManager.getConnection(url, kullaniciAdi, sifre);
            if(connection != null){
                System.out.println("veritabanı bağlantısı başarılı");
                //istenilen veritabanı işlemleri yazılabilir...
                PreparedStatement preparedStatement = null;
                ResultSet resultSet = null;
                try {
                    preparedStatement = (PreparedStatement) connection.createStatement();
                    String sql = "SELECT id, isim, email FROM kullanicilar WHERE id=1";
                    resultSet = preparedStatement.executeQuery(sql);
                    while(resultSet.next()){
                        int id = resultSet.getInt("id");
                        String ad = resultSet.getString("isim");
                        String email = resultSet.getString("email");
                        System.out.println("id= " + id + "ad= " + ad + "e-mail: " + email);
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }
                finally {
                    try{
                        if (resultSet != null) resultSet.close();
                        if(preparedStatement != null) preparedStatement.close();
                        if(connection != null) connection.close();

                    } catch (RuntimeException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

        }
        catch(SQLException e){
        System.out.println("bağlantı hatası oldu" + e.getMessage());}

    }
}
