package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAlertManagementAlertSortTest extends AbstractClosedStringEnumTest<GitLabAlertManagementAlertSort> {

    GitLabAlertManagementAlertSortTest() {
        super(
                GitLabAlertManagementAlertSort.class,
                GitLabAlertManagementAlertSort::of,
                GitLabAlertManagementAlertSort::value,
                "unknown-value");
    }
}
