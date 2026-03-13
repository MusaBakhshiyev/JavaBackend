package com.example.backendlearning.config.simplejdbcconfig;

import com.example.backendlearning.mapper.rowmapper.UserRowMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;

import javax.sql.DataSource;
import java.sql.Types;

@Configuration
public class SimpleJdbcConfiguration {

    @Bean("getUserById")
    public SimpleJdbcCall getUserById(DataSource dataSource) {
        return new SimpleJdbcCall(dataSource)
                .withFunctionName("GET_USER_BY_ID")
                .declareParameters(new SqlOutParameter("result", Types.REF_CURSOR))
                .returningResultSet("result", new UserRowMapper());
    }

    @Bean("saveUser")
    public SimpleJdbcCall saveUser(DataSource dataSource){
        return new SimpleJdbcCall(dataSource)
                .withProcedureName("SAVE_USER");
    }

}
