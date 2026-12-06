package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiPipelineCreationStatusTest extends AbstractOpenStringEnumTest<GitLabCiPipelineCreationStatus> {

    GitLabCiPipelineCreationStatusTest() {
        super(
                GitLabCiPipelineCreationStatus.class,
                GitLabCiPipelineCreationStatus::of,
                GitLabCiPipelineCreationStatus::value,
                "unknown-value",
                GitLabCiPipelineCreationStatus.UNRECOGNIZED);
    }
}
