package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogTriggerConditionsOperatorTest
        extends AbstractClosedStringEnumTest<GitLabAiCatalogTriggerConditionsOperator> {

    GitLabAiCatalogTriggerConditionsOperatorTest() {
        super(
                GitLabAiCatalogTriggerConditionsOperator.class,
                GitLabAiCatalogTriggerConditionsOperator::of,
                GitLabAiCatalogTriggerConditionsOperator::value,
                "unknown-value");
    }
}
