package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabComplianceViolationSortTest extends AbstractClosedStringEnumTest<GitLabComplianceViolationSort> {

    GitLabComplianceViolationSortTest() {
        super(
                GitLabComplianceViolationSort.class,
                GitLabComplianceViolationSort::of,
                GitLabComplianceViolationSort::value,
                "unknown-value");
    }
}
