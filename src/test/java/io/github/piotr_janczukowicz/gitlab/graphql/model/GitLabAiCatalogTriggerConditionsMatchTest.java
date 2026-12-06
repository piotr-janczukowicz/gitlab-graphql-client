package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogTriggerConditionsMatchTest
        extends AbstractClosedStringEnumTest<GitLabAiCatalogTriggerConditionsMatch> {

    GitLabAiCatalogTriggerConditionsMatchTest() {
        super(
                GitLabAiCatalogTriggerConditionsMatch.class,
                GitLabAiCatalogTriggerConditionsMatch::of,
                GitLabAiCatalogTriggerConditionsMatch::value,
                "unknown-value");
    }
}
