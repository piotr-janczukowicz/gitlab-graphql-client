package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiPipelineSourcesTest extends AbstractClosedStringEnumTest<GitLabCiPipelineSources> {

    GitLabCiPipelineSourcesTest() {
        super(
                GitLabCiPipelineSources.class,
                GitLabCiPipelineSources::of,
                GitLabCiPipelineSources::value,
                "unknown-value");
    }
}
