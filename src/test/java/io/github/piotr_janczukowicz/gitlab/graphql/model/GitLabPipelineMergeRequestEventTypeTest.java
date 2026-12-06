package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPipelineMergeRequestEventTypeTest extends AbstractOpenStringEnumTest<GitLabPipelineMergeRequestEventType> {

    GitLabPipelineMergeRequestEventTypeTest() {
        super(
                GitLabPipelineMergeRequestEventType.class,
                GitLabPipelineMergeRequestEventType::of,
                GitLabPipelineMergeRequestEventType::value,
                "unknown-value",
                GitLabPipelineMergeRequestEventType.UNRECOGNIZED);
    }
}
