package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiJobFailureReasonTest extends AbstractClosedStringEnumTest<GitLabCiJobFailureReason> {

    GitLabCiJobFailureReasonTest() {
        super(
                GitLabCiJobFailureReason.class,
                GitLabCiJobFailureReason::of,
                GitLabCiJobFailureReason::value,
                "unknown-value");
    }
}
