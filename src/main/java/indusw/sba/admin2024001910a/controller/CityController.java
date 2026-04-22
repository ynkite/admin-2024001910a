package indusw.sba.admin2024001910a.controller;

import indusw.sba.admin2024001910a.domain.City;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@Controller
@RequestMapping("/city")

public class CityController {

    @GetMapping("/")
    public String getCities() {
        // service 호출 -> repository(dto, model...) -> db
        // -> repository -> service ->controller 반환
        return "city/cities";
    }

    @Autowired
    DataSource dataSource;
//    @Autowired Connection connection;

    @GetMapping("/{id}")    // get record using id
    public String getCity(@PathVariable("id") int id, Model model) {
        System.out.println("datasource : " + dataSource);
        Connection connection = null;
        City city = null;
        try {
            System.out.println("datasource : " + dataSource.getConnection());
            connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("select * from city where id = " + id);
            if (rs.next()) {
                city = City.builder()
                        .id(rs.getInt(1))
                        .name(rs.getString(2))
                        .population(rs.getInt(5))
                        .build();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        model.addAttribute("city", city);
        return "city/city";
    }
}
