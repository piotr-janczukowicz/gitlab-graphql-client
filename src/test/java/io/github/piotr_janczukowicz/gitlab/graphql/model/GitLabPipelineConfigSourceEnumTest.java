package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPipelineConfigSourceEnumTest extends AbstractOpenStringEnumTest<GitLabPipelineConfigSourceEnum> {

    GitLabPipelineConfigSourceEnumTest() {
        super(
                GitLabPipelineConfigSourceEnum.class,
                GitLabPipelineConfigSourceEnum::of,
                GitLabPipelineConfigSourceEnum::value,
                "unknown-value",
                GitLabPipelineConfigSourceEnum.UNRECOGNIZED);
    }
}
