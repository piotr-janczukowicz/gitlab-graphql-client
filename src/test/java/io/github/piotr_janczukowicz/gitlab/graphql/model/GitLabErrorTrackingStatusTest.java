package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabErrorTrackingStatusTest extends AbstractOpenStringEnumTest<GitLabErrorTrackingStatus> {

    GitLabErrorTrackingStatusTest() {
        super(
                GitLabErrorTrackingStatus.class,
                GitLabErrorTrackingStatus::of,
                GitLabErrorTrackingStatus::value,
                "unknown-value",
                GitLabErrorTrackingStatus.UNRECOGNIZED);
    }
}
