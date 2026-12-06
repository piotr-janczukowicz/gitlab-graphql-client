package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabComparisonOperatorTest extends AbstractClosedStringEnumTest<GitLabComparisonOperator> {

    GitLabComparisonOperatorTest() {
        super(
                GitLabComparisonOperator.class,
                GitLabComparisonOperator::of,
                GitLabComparisonOperator::value,
                "unknown-value");
    }
}
