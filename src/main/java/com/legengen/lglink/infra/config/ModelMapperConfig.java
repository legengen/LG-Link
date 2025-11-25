package com.legengen.lglink.infra.config;

import com.legengen.lglink.api.model.UserAuthentication;
import com.legengen.lglink.api.model.UserRegister;
import com.legengen.lglink.domain.model.User;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        var modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());

        modelMapper.addMappings(new PropertyMap<UserAuthentication, User>() {
            @Override
            protected void configure() {
                map().setEmail(source.getEmail());
                map().setPassword(source.getPassword());
            }
        });

        modelMapper.addMappings(new PropertyMap<UserRegister, User>() {
            @Override
            protected void configure() {
                map().setEmail(source.getEmail());
                map().setPassword(source.getPassword());
            }
        });
        return modelMapper;
    }
}
