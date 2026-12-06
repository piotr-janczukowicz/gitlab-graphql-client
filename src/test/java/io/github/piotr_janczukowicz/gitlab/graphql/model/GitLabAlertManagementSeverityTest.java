package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAlertManagementSeverityTest extends AbstractOpenStringEnumTest<GitLabAlertManagementSeverity> {

    GitLabAlertManagementSeverityTest() {
        super(
                GitLabAlertManagementSeverity.class,
                GitLabAlertManagementSeverity::of,
                GitLabAlertManagementSeverity::value,
                "unknown-value",
                GitLabAlertManagementSeverity.UNRECOGNIZED);
    }
}
