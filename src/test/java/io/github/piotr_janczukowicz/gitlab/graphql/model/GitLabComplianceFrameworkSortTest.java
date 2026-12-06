package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabComplianceFrameworkSortTest extends AbstractClosedStringEnumTest<GitLabComplianceFrameworkSort> {

    GitLabComplianceFrameworkSortTest() {
        super(
                GitLabComplianceFrameworkSort.class,
                GitLabComplianceFrameworkSort::of,
                GitLabComplianceFrameworkSort::value,
                "unknown-value");
    }
}
