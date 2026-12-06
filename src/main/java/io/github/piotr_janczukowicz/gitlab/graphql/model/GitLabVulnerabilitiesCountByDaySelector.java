package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;

public interface GitLabVulnerabilitiesCountByDaySelector {

    int critical();

    LocalDate date();

    int high();

    int info();

    int low();

    int medium();

    int total();

    int unknown();
}
