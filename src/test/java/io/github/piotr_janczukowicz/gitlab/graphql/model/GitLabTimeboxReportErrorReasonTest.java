package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabTimeboxReportErrorReasonTest extends AbstractOpenStringEnumTest<GitLabTimeboxReportErrorReason> {

    GitLabTimeboxReportErrorReasonTest() {
        super(
                GitLabTimeboxReportErrorReason.class,
                GitLabTimeboxReportErrorReason::of,
                GitLabTimeboxReportErrorReason::value,
                "unknown-value",
                GitLabTimeboxReportErrorReason.UNRECOGNIZED);
    }
}
