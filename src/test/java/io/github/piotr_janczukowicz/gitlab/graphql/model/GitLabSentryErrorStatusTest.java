package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSentryErrorStatusTest extends AbstractOpenStringEnumTest<GitLabSentryErrorStatus> {

    GitLabSentryErrorStatusTest() {
        super(
                GitLabSentryErrorStatus.class,
                GitLabSentryErrorStatus::of,
                GitLabSentryErrorStatus::value,
                "unknown-value",
                GitLabSentryErrorStatus.UNRECOGNIZED);
    }
}
