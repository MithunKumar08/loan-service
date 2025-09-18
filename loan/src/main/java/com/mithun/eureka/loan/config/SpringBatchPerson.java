package com.mithun.eureka.loan.config;

import com.mithun.eureka.loan.entity.PersonalEntity;
import org.springframework.batch.item.ItemProcessor;

public class SpringBatchPerson implements ItemProcessor<PersonalEntity, PersonalEntity> {

    @Override
    public PersonalEntity process(PersonalEntity person) throws Exception {

        person.setFirstName(person.getFirstName().toUpperCase());
        person.setLastName(person.getLastName().toUpperCase());

        return person;
    }
}