package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAttributeFilterOperatorTest extends AbstractClosedStringEnumTest<GitLabAttributeFilterOperator> {

    GitLabAttributeFilterOperatorTest() {
        super(
                GitLabAttributeFilterOperator.class,
                GitLabAttributeFilterOperator::of,
                GitLabAttributeFilterOperator::value,
                "unknown-value");
    }
}
