package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDastSiteValidationStrategyEnumTest
        extends AbstractClosedStringEnumTest<GitLabDastSiteValidationStrategyEnum> {

    GitLabDastSiteValidationStrategyEnumTest() {
        super(
                GitLabDastSiteValidationStrategyEnum.class,
                GitLabDastSiteValidationStrategyEnum::of,
                GitLabDastSiteValidationStrategyEnum::value,
                "unknown-value");
    }
}
