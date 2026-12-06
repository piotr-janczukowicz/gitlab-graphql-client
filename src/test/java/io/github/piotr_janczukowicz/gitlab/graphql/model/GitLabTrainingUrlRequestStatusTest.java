package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabTrainingUrlRequestStatusTest extends AbstractOpenStringEnumTest<GitLabTrainingUrlRequestStatus> {

    GitLabTrainingUrlRequestStatusTest() {
        super(
                GitLabTrainingUrlRequestStatus.class,
                GitLabTrainingUrlRequestStatus::of,
                GitLabTrainingUrlRequestStatus::value,
                "unknown-value",
                GitLabTrainingUrlRequestStatus.UNRECOGNIZED);
    }
}
